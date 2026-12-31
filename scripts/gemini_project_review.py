#!/usr/bin/env python3
"""Quota-conscious, single-request Gemini project review runner.

Normal mode writes a validated report/state pair for the GitHub PR.
--dry-run performs one real API request but writes only to raporlar/otomasyon/gemini-proje/dry-run/.
--self-test runs deterministic tests and never contacts Gemini.
"""
from __future__ import annotations

import argparse
import hashlib
import json
import os
import re
import subprocess
import sys
import time
import urllib.error
import urllib.request
from pathlib import Path
from typing import Any

MODEL_DEFAULT = "gemini-3.5-flash-lite"
API_BASE = "https://generativelanguage.googleapis.com/v1beta/models"
MAX_CONTEXT_BYTES = 100_000
MAX_README_BYTES = 24_000
MAX_REPORT_BYTES = 32_000
MAX_GEMINI_MD_BYTES = 16_000
MAX_DIFF_BYTES = 24_000
MAX_OUTPUT_TOKENS = 8192
REQUEST_TIMEOUT_SECONDS = 90
REQUIRED_HEADINGS = [
    "## 1. Teknik Mimari",
    "## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar",
    "## 3. Özellik Listesi ve Geliştirme Yol Haritası",
    "## 4. Rakip Uygulamalar ve Benzer Projeler",
    "## 5. Eksik Noktalar ve Potansiyel Sorunlar",
    "## 6. Geliştirmeye Hazır mı? (Hazırlık Skoru)",
]
REPORT_INSTRUCTIONS = """Türkçe, kanıta dayalı ve ayrıntılı bir ürün/taslak proje incelemesi üret.
Yalnızca aşağıda verilen seçili README, önceki Gemini raporu, sınırlı Git diff'i ve GEMINI.md kurallarını kullan.
Kod/test incelemesi yaptığını iddia etme. Belgelenmiş gerçekleri, varsayımları ve önerileri ayır.
Başka projeleri veya klasörleri inceleme. Güncel web araştırması yapılmadıysa rakiplerin güncel
özellik/fiyat/pazar durumunu doğrulanmış gibi sunma. Kapsam kesilmişse bunu raporda açıkla.
Rapor Markdown içeriği şu altı başlığı aynı adlarla ve eksiksiz içermeli:
""" + "\n".join(REQUIRED_HEADINGS) + """
1) Teknik mimari ve bileşen sorumlulukları, veri akışı, entegrasyonlar ve riskler.
2) Kullanılabilecek teknolojiler; amaç, alternatif, lisans/maliyet-kota etkisi ve entegrasyon riski.
3) MVP/sonraki/ileri faz yol haritası; teslimatlar, kabul kriterleri, bağımlılıklar ve test yaklaşımı.
4) Benzer ürün/referanslar; doğrulanmamış rekabet iddiası kurma.
5) Teknik, veri, lisans, gizlilik, güvenlik, maliyet, UX ve operasyon riskleri; olasılık/etki/azaltma.
6) Tek karar (Hazır/Kısmen Hazır/Ön Araştırma Gerekli), 0-100 skor, gerekçe ve en küçük sonraki adım.
Rapor başında tarih, proje slug'ı, kaynak README yolu, önceki baz commit ve incelenen bağlamı belirt.
Önceki rapor varsa çözülen/devam eden maddeleri kısa ve doğru biçimde devral.
Yalnızca JSON şemasına uygun çıktı ver; report_markdown alanında tam Markdown raporu yer alsın.
"""

SCHEMA = {
    "type": "OBJECT",
    "properties": {
        "report_markdown": {"type": "STRING"},
        "state_updates": {
            "type": "OBJECT",
            "properties": {
                "readiness_score": {"type": "INTEGER"},
                "decision": {"type": "STRING"},
                "next_action": {"type": "STRING"},
            },
            "required": ["readiness_score", "decision", "next_action"],
        },
        "open_questions": {"type": "ARRAY", "items": {"type": "STRING"}},
        "context_truncated": {"type": "BOOLEAN"},
    },
    "required": ["report_markdown", "state_updates", "open_questions", "context_truncated"],
}

def read_json(path: Path, default: Any) -> Any:
    if not path.exists():
        return default
    return json.loads(path.read_text(encoding="utf-8"))

def sha256_text(text: str) -> str:
    return hashlib.sha256(text.encode("utf-8")).hexdigest()

def git_text(root: Path, *args: str, check: bool = True) -> str:
    result = subprocess.run(["git", *args], cwd=root, text=True, capture_output=True, check=False)
    if check and result.returncode:
        raise RuntimeError("Git komutu başarısız: " + " ".join(args[:2]))
    return result.stdout.strip()

def truncate_utf8(value: str, limit: int) -> tuple[str, bool]:
    raw = value.encode("utf-8")
    if len(raw) <= limit:
        return value, False
    clipped = raw[:limit]
    while True:
        try:
            return clipped.decode("utf-8") + "\n[BAĞLAM KESİLDİ]", True
        except UnicodeDecodeError:
            clipped = clipped[:-1]

def is_excluded(slug: str, path: str, scope: dict) -> tuple[bool, str]:
    # Classification is enforced by the application-only discovery root.
    if slug in set(scope.get("excluded_slugs", [])):
        return True, "scope_filter"
    if any(slug.lower().startswith(str(prefix).lower()) for prefix in scope.get("excluded_slug_prefixes", [])):
        return True, "scope_filter"
    if any(path.startswith(prefix) for prefix in scope.get("excluded_path_prefixes", [])):
        return True, "scope_filter"
    return False, ""

def has_excluded_marker(readme: str, scope: dict) -> bool:
    lower = readme.casefold()
    return any(str(marker).casefold() in lower for marker in scope.get("excluded_readme_markers", []))

def should_review(changed: bool, has_report: bool, force_review: bool,
                  last_reviewed_at: str | None = None) -> bool:
    # last_reviewed_at is retained for backward-compatible state reading only.
    # Age is deliberately not a review trigger: unchanged projects never consume quota.
    return force_review or changed or not has_report

def project_output_paths(root: Path, slug: str) -> tuple[Path, Path]:
    directory = root / "raporlar/projeler" / slug / "gemini"
    return directory / "rapor.md", directory / "state.json"


def project_handoff_path(root: Path, slug: str) -> Path:
    return root / "raporlar/projeler" / slug / "ortak-hafiza" / "durum.json"


def project_changed(root: Path, slug: str, state: dict, readme_sha: str,
                    project_dir: str | None = None) -> bool:
    # A fresh ChatGPT handoff is an independent review trigger, even when source files are unchanged.
    handoff_path = project_handoff_path(root, slug)
    handoff = read_json(handoff_path, {})
    current_handoff = str(handoff.get("PROJECT_HANDOFF_ID", "")).strip()
    consumed_handoff = str(state.get("consumed_project_handoff_id", "")).strip()
    if current_handoff and current_handoff != consumed_handoff:
        return True
    baseline = str(state.get("last_reviewed_commit", "")).strip()
    old_sha = str(state.get("source_readme_sha256", "")).strip()
    if not baseline or not old_sha:
        return True
    if old_sha != readme_sha:
        return True
    exists = subprocess.run(["git", "cat-file", "-e", baseline + "^{commit}"], cwd=root,
                            capture_output=True, check=False).returncode == 0
    if not exists:
        return True
    changed = subprocess.run(
        ["git", "diff", "--quiet", baseline, "HEAD", "--",
         project_dir or ("projeler/uygulamalar/" + slug)],
        cwd=root, capture_output=True, check=False,
    ).returncode
    return changed != 0

SELECTION_SKIP_REASON = "no_meaningful_change"

APPLICATION_PROJECT_ROOT = "projeler/uygulamalar"


def discover_project_readmes(root: Path, scope: dict) -> list[Path]:
    """Discover direct application project READMEs and reject any broader root."""
    configured_roots = scope.get("project_roots") or [APPLICATION_PROJECT_ROOT]
    if configured_roots != [APPLICATION_PROJECT_ROOT]:
        raise ValueError("Gemini Project Review yalnızca projeler/uygulamalar kökünü tarayabilir.")
    base = root / APPLICATION_PROJECT_ROOT
    if not base.is_dir():
        return []
    return sorted(path for path in base.glob("*/README.md") if path.is_file())


def select_project(root: Path, force_review: bool) -> dict | None:
    global SELECTION_SKIP_REASON
    excluded_reasons = []
    scope = read_json(root / "config/project-review-kapsam.json", {})
    candidates = discover_project_readmes(root, scope)
    eligible = []
    for readme_path in candidates:
        slug = readme_path.parent.name
        relative = readme_path.relative_to(root).as_posix()
        excluded, reason = is_excluded(slug, relative, scope)
        if excluded:
            excluded_reasons.append(reason)
            continue
        readme_full = readme_path.read_text(encoding="utf-8", errors="replace")
        if has_excluded_marker(readme_full, scope):
            excluded_reasons.append("scope_filter")
            continue
        readme, readme_cut = truncate_utf8(readme_full, MAX_README_BYTES)
        report_path, state_path = project_output_paths(root, slug)
        state = read_json(state_path, {})
        digest = sha256_text(readme_path.read_text(encoding="utf-8", errors="replace"))
        project_dir = readme_path.parent.relative_to(root).as_posix()
        changed = project_changed(root, slug, state, digest, project_dir)
        if not should_review(changed, report_path.is_file(), force_review):
            continue
        priority = 0 if changed and state.get("last_reviewed_commit") else 1
        eligible.append((priority, str(state.get("last_reviewed_at", "")), {
            "slug": slug, "readme": relative, "project_dir": project_dir,
            "readme_text": readme,
            "readme_sha256": digest, "readme_truncated": readme_cut, "state": state,
            "state_path": state_path, "report_path": report_path,
        }))
    if not eligible:
        SELECTION_SKIP_REASON = ("scope_filter" if "scope_filter" in excluded_reasons
                                 else "scope_filter" if excluded_reasons
                                 else "no_meaningful_change")
        return None
    SELECTION_SKIP_REASON = ""
    eligible.sort(key=lambda item: (item[0], item[1]))
    return eligible[0][2]

def make_context(root: Path, project: dict) -> tuple[str, list[str], bool, str]:
    gemini_path = root / "GEMINI.md"
    gemini_md, cut_gemini = truncate_utf8(
        gemini_path.read_text(encoding="utf-8", errors="replace") if gemini_path.exists() else "",
        MAX_GEMINI_MD_BYTES,
    )
    previous = ""
    cut_previous = False
    if project["report_path"].is_file():
        previous, cut_previous = truncate_utf8(
            project["report_path"].read_text(encoding="utf-8", errors="replace"), MAX_REPORT_BYTES
        )
    else:
        cut_previous = False
    baseline = str(project["state"].get("last_reviewed_commit", "")).strip()
    if baseline and subprocess.run(["git", "cat-file", "-e", baseline + "^{commit}"],
                                   cwd=root, capture_output=True).returncode == 0:
        proc = subprocess.run(
            ["git", "diff", "--no-ext-diff", baseline, "HEAD", "--",
             project.get("project_dir", "projeler/uygulamalar/" + project["slug"]),
             ":!**/node_modules/**", ":!**/build/**", ":!**/dist/**",
             ":!**/.gradle/**", ":!**/vendor/**", ":!**/generated/**",
             ":!**/*snapshot*", ":!**/*.lock", ":!**/*.min.js", ":!**/*.min.css",
             ":!**/*.png", ":!**/*.jpg", ":!**/*.jpeg", ":!**/*.webp", ":!**/*.gif",
             ":!**/*.ico", ":!**/*.pdf", ":!**/*.zip", ":!**/*.jar", ":!**/*.class",
             ":!**/*.apk", ":!**/*.aab", ":!**/*.mp3", ":!**/*.mp4", ":!**/*.wav",
             ":!**/*.ttf", ":!**/*.otf", ":!**/*.woff", ":!**/*.woff2"],
            cwd=root, text=True, encoding="utf-8", errors="replace", capture_output=True, check=False,
        )
        diff = proc.stdout
    else:
        diff = "İlk baz çizgisi incelemesi; önceki commit farkı mevcut değil."
    diff, cut_diff = truncate_utf8(diff, MAX_DIFF_BYTES)
    readme = project["readme_text"]
    handoff_path = project_handoff_path(root, project["slug"])
    handoff_text = handoff_path.read_text(encoding="utf-8", errors="replace") if handoff_path.is_file() else "ChatGPT proje devri henüz yok."
    handoff_text, cut_handoff = truncate_utf8(handoff_text, 8000)
    pieces = [
        ("GEMINI.md KURALLARI", gemini_md),
        ("SEÇİLİ PROJE README", readme),
        ("CHATGPT PROJECT HANDOFF", handoff_text),
        ("ÖNCEKİ GEMINI RAPORU", previous or "Önceki rapor yok."),
        ("SEÇİLİ PROJE GIT DIFF", diff),
    ]
    context = "\n\n".join("### " + title + "\n" + value for title, value in pieces)
    was_cut = cut_gemini or cut_previous or cut_diff or cut_handoff or project.get("readme_truncated", False)
    if len(context.encode("utf-8")) > MAX_CONTEXT_BYTES:
        # Keep GEMINI.md and the selected README intact; trim the prior report first.
        overflow = len(context.encode("utf-8")) - MAX_CONTEXT_BYTES
        previous, extra_cut = truncate_utf8(previous, max(0, len(previous.encode("utf-8")) - overflow))
        pieces[3] = ("ÖNCEKİ GEMINI RAPORU", previous or "Önceki rapor yok.")
        context = "\n\n".join("### " + title + "\n" + value for title, value in pieces)
        was_cut = True
    if len(context.encode("utf-8")) > MAX_CONTEXT_BYTES:
        overflow = len(context.encode("utf-8")) - MAX_CONTEXT_BYTES
        diff, _ = truncate_utf8(diff, max(0, len(diff.encode("utf-8")) - overflow))
        pieces[4] = ("SEÇİLİ PROJE GIT DIFF", diff)
        context = "\n\n".join("### " + title + "\n" + value for title, value in pieces)
        was_cut = True
    if len(context.encode("utf-8")) > MAX_CONTEXT_BYTES:
        raise ValueError("Deterministik bağlam bütçesi 100 KB sınırına indirilemedi.")
    used = ["GEMINI.md", project["readme"]]
    if handoff_path.is_file():
        used.append(handoff_path.relative_to(root).as_posix())
    if project["report_path"].is_file():
        used.append(project["report_path"].relative_to(root).as_posix())
    if baseline:
        used.append("git diff: " + baseline + "..HEAD")
    return context, used, was_cut, baseline

def classify_error(error: Exception) -> str:
    if isinstance(error, json.JSONDecodeError):
        return "malformed_json"
    if isinstance(error, ValueError):
        return "invalid_output"
    if isinstance(error, urllib.error.HTTPError):
        if error.code == 429:
            body = ""
            try:
                body = error.read().decode("utf-8", "replace").lower()
            except Exception:
                pass
            if "requests_per_day" in body or "requestsperday" in body or "rpd" in body:
                return "quota_exceeded_rpd"
            if "tokens_per_minute" in body or "tokensperminute" in body or "tpm" in body:
                return "quota_exceeded_tpm"
            if "requests_per_minute" in body or "requestsperminute" in body or "rpm" in body:
                return "quota_exceeded_rpm"
            return "unknown_quota_error"
        if error.code >= 500:
            return "server_error"
        return "api_error"
    if isinstance(error, TimeoutError) or isinstance(error, urllib.error.URLError):
        return "timeout_or_network_error"
    return "error"

def call_gemini(api_key: str, model: str, prompt: str) -> tuple[dict, float]:
    url = f"{API_BASE}/{model}:generateContent"
    body = {
        "contents": [{"role": "user", "parts": [{"text": prompt}]}],
        "generationConfig": {
            "responseMimeType": "application/json",
            "responseSchema": SCHEMA,
            "maxOutputTokens": MAX_OUTPUT_TOKENS,
        },
    }
    request = urllib.request.Request(
        url, data=json.dumps(body, ensure_ascii=False).encode("utf-8"),
        headers={"Content-Type": "application/json", "x-goog-api-key": api_key},
        method="POST",
    )
    started = time.monotonic()
    # Deliberately exactly one generateContent HTTP attempt; no SDK, agent loop or retry.
    with urllib.request.urlopen(request, timeout=REQUEST_TIMEOUT_SECONDS) as response:
        payload = json.loads(response.read().decode("utf-8"))
    return payload, time.monotonic() - started

def validate_report_metadata(report: str, expected_date: str, context_cut: bool) -> None:
    expected = f"- **İnceleme Tarihi:** {expected_date} (UTC)"
    if expected not in report:
        raise ValueError("Rapor tarihi geçerli çalışma tarihiyle eşleşmiyor: " + expected_date)
    expected_context = "- **Bağlam Kesintisi:** " + ("Var" if context_cut else "Yok")
    if expected_context not in report:
        raise ValueError("Rapor bağlam kesintisi işaretini içermiyor: " + expected_context)

def validate_payload(payload: dict, expected_date: str | None = None, context_cut: bool = False) -> tuple[dict, str]:
    candidates = payload.get("candidates") or []
    if not candidates:
        raise ValueError("Gemini yanıtında candidate yok.")
    candidate = candidates[0]
    finish = candidate.get("finishReason", "")
    if finish != "STOP":
        raise ValueError("Yanıt tamamlanmadı; finishReason=" + str(finish))
    parts = candidate.get("content", {}).get("parts", [])
    raw = "".join(str(part.get("text", "")) for part in parts if isinstance(part, dict))
    result = json.loads(raw)
    report = result.get("report_markdown", "")
    state = result.get("state_updates", {})
    if not isinstance(report, str) or not report.strip():
        raise ValueError("report_markdown boş veya geçersiz.")
    for heading in REQUIRED_HEADINGS:
        if heading not in report:
            raise ValueError("Zorunlu rapor başlığı eksik: " + heading)
    if expected_date:
        validate_report_metadata(report, expected_date, context_cut)
    score = state.get("readiness_score")
    if not isinstance(score, int) or not 0 <= score <= 100:
        raise ValueError("readiness_score 0-100 aralığında tam sayı olmalı.")
    for key in ("decision", "next_action"):
        if not isinstance(state.get(key), str) or not state[key].strip():
            raise ValueError("state_updates." + key + " boş.")
    if not isinstance(result.get("open_questions"), list):
        raise ValueError("open_questions dizi olmalı.")
    if not isinstance(result.get("context_truncated"), bool):
        raise ValueError("context_truncated boolean olmalı.")
    return result, finish

def merge_success_state(old_state: dict, updates: dict) -> dict:
    # Preserve every legacy key; only add or replace explicitly supplied fields.
    merged = dict(old_state)
    merged.update(updates)
    return merged

def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--force-review", action="store_true")
    parser.add_argument("--dry-run", action="store_true")
    parser.add_argument("--self-test", action="store_true")
    args = parser.parse_args()
    if args.self_test:
        return run_self_tests()
    root = Path.cwd()
    model = os.environ.get("GEMINI_MODEL_ID", MODEL_DEFAULT)
    project = select_project(root, args.force_review)
    if project is None:
        reason = SELECTION_SKIP_REASON
        record = {"status": "skipped", "api_requests": 0, "model_id": model}
        if reason == "scope_filter":
            record["excluded_by"] = reason
        else:
            record["skipped_reason"] = "no_meaningful_change"
        write_run_record(root, record, args.dry_run)
        set_output("has_project", "false")
        return 0
    api_key = os.environ.get("GEMINI_API_KEY", "")
    if not api_key:
        print("GEMINI_API_KEY tanımlı değil.", file=sys.stderr)
        return 2
    if os.environ.get("GITHUB_ACTIONS") == "true":
        print("::add-mask::" + api_key)
    context, files_used, context_cut, baseline = make_context(root, project)
    report_date = time.strftime("%Y-%m-%d", time.gmtime())
    context_label = "Var" if context_cut else "Yok"
    prompt = REPORT_INSTRUCTIONS + "\n\nPROJE SLUG: " + project["slug"] + \
        "\nREADME YOLU: " + project["readme"] + "\nÖNCEKİ BAZ COMMIT: " + \
        (baseline or "yok") + "\nÇALIŞMA TARİHİ (UTC): " + report_date + \
        "\nRaporda tam olarak `- **İnceleme Tarihi:** " + report_date + " (UTC)` satırını kullan; önceki raporun tarihini kopyalama." + \
        "\nRaporda tam olarak `- **Bağlam Kesintisi:** " + context_label + "` satırını kullan; kesinti varsa kanıt sınırını açıkça belirt." + \
        "\ncontext_truncated=" + str(context_cut).lower() + "\n\n" + context
    started = time.monotonic()
    try:
        payload, api_duration = call_gemini(api_key, model, prompt)
        result, finish = validate_payload(payload, report_date, context_cut)
    except Exception as exc:
        status = classify_error(exc)
        record = {"status": status, "error_type": type(exc).__name__,
                  "api_requests": 1, "model_id": model,
                  "duration_seconds": round(time.monotonic() - started, 3)}
        if not args.dry_run:
            state_path = project["state_path"]
            old_state = dict(project["state"])
            old_state.update({
                "last_status": "quota_exceeded" if status.startswith("quota_exceeded") else status,
                "last_error": status,
                "last_attempt_at": time.strftime("%Y-%m-%dT%H:%M:%SZ", time.gmtime()),
                "schema_version": 2,
                "execution_mode": "workflow",
                "model_id": model,
                "api_requests": 1,
                "duration_seconds": round(time.monotonic() - started, 3),
            })
            tmp_state = state_path.with_suffix(".json.tmp")
            state_path.parent.mkdir(parents=True, exist_ok=True)
            tmp_state.write_text(json.dumps(old_state, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
            tmp_state.replace(state_path)
        write_run_record(root, record, args.dry_run)
        print("Gemini incelemesi başarısız: " + status, file=sys.stderr)
        return 1
    usage = payload.get("usageMetadata", {})
    report = result["report_markdown"]
    effective_truncated = context_cut or result["context_truncated"]
    if context_cut and not result["context_truncated"]:
        print("Model context_truncated=false döndürdü ancak gerçek bağlam kesildi; rapor reddedildi.", file=sys.stderr)
        write_run_record(root, {"status": "rejected", "api_requests": 1, "model_id": model}, args.dry_run)
        return 1
    now = time.strftime("%Y-%m-%dT%H:%M:%SZ", time.gmtime())
    state = merge_success_state(project["state"], {
        "provider": project["state"].get("provider", "gemini"),
        "project_slug": project["slug"],
        "last_reviewed_commit": git_text(root, "rev-parse", "HEAD"),
        "source_readme_sha256": project["readme_sha256"],
        "consumed_project_handoff_id": str(read_json(project_handoff_path(root, project["slug"]), {}).get("PROJECT_HANDOFF_ID", "")),
        "last_reviewed_at": now,
        "last_successful_run": now,
        "last_run_id": os.environ.get("GITHUB_RUN_ID", "local-dry-run"),
        "last_run_attempt": os.environ.get("GITHUB_RUN_ATTEMPT", "1"),
        "last_status": "success",
        "schema_version": 2,
        "execution_mode": "dry_run" if args.dry_run else "workflow",
        "model_id": model,
        "output_mode": "responseSchema",
        "api_requests": 1,
        "input_tokens": usage.get("promptTokenCount"),
        "output_tokens": usage.get("candidatesTokenCount"),
        "thinking_tokens": usage.get("thoughtsTokenCount"),
        "duration_seconds": round(api_duration, 3),
        "context_truncated": effective_truncated,
        "last_error": None,
        "readiness_score": result["state_updates"]["readiness_score"],
        "decision": result["state_updates"]["decision"],
        "next_action": result["state_updates"]["next_action"],
        "open_questions": result["open_questions"],
    })
    record = {
        "status": "success", "project_slug": project["slug"],
        "project_handoff_id": str(read_json(project_handoff_path(root, project["slug"]), {}).get("PROJECT_HANDOFF_ID", "")),
        "model_id": model,
        "api_requests": 1, "finishReason": finish,
        "promptTokenCount": usage.get("promptTokenCount"),
        "candidatesTokenCount": usage.get("candidatesTokenCount"),
        "thoughtsTokenCount": usage.get("thoughtsTokenCount"),
        "duration_seconds": round(api_duration, 3),
        "context_truncated": effective_truncated, "output_mode": "responseSchema",
        "files_used": files_used,
    }
    if args.dry_run:
        out = root / "raporlar/otomasyon/gemini-proje/dry-run"
        out.mkdir(parents=True, exist_ok=True)
        (out / (project["slug"] + ".md")).write_text(report, encoding="utf-8")
        (out / (project["slug"] + ".json")).write_text(
            json.dumps({"state_preview": state, "metrics": record}, ensure_ascii=False, indent=2) + "\n",
            encoding="utf-8")
    else:
        project["report_path"].parent.mkdir(parents=True, exist_ok=True)
        project["state_path"].parent.mkdir(parents=True, exist_ok=True)
        report_tmp = project["report_path"].with_suffix(".md.tmp")
        state_tmp = project["state_path"].with_suffix(".json.tmp")
        report_tmp.write_text(report.rstrip() + "\n", encoding="utf-8")
        state_tmp.write_text(json.dumps(state, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
        # Both outputs are fully staged before either destination is replaced.
        report_tmp.replace(project["report_path"])
        state_tmp.replace(project["state_path"])
    write_run_record(root, record, args.dry_run)
    set_output("has_project", "true")
    set_output("slug", project["slug"])
    set_output("report", project["report_path"].relative_to(root).as_posix())
    return 0

def set_output(key: str, value: str) -> None:
    output = os.environ.get("GITHUB_OUTPUT")
    if output:
        with open(output, "a", encoding="utf-8") as handle:
            handle.write(f"{key}={value}\n")

def write_run_record(root: Path, record: dict, dry_run: bool) -> None:
    directory = root / "raporlar/otomasyon/gemini-proje/dry-run" if dry_run else root / "raporlar/otomasyon/gemini-proje"
    directory.mkdir(parents=True, exist_ok=True)
    (directory / "run.json").write_text(json.dumps(record, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")

def run_self_tests() -> int:
    import unittest
    from unittest.mock import patch, MagicMock
    class QuotaReviewTests(unittest.TestCase):
        def test_no_change_skips_even_after_seven_days(self):
            self.assertFalse(should_review(False, True, False, "2020-01-01T00:00:00Z"))
        def test_force_review_bypasses_no_change_skip(self):
            self.assertTrue(should_review(False, True, True, "2020-01-01T00:00:00Z"))
        def test_new_project_handoff_triggers_review(self):
            import tempfile
            with tempfile.TemporaryDirectory() as tmp:
                root = Path(tmp)
                handoff = root / "raporlar/projeler/demo/ortak-hafiza/durum.json"
                handoff.parent.mkdir(parents=True)
                handoff.write_text(json.dumps({"PROJECT_HANDOFF_ID":"2026-12-31T11:00:00Z-demo"}))
                state = {"consumed_project_handoff_id":"old","last_reviewed_commit":"same","source_readme_sha256":"same"}
                self.assertTrue(project_changed(root,"demo",state,"same"))
        def test_discovery_scans_only_direct_projects_and_skips_archive(self):
            import tempfile
            with tempfile.TemporaryDirectory() as tmp:
                root = Path(tmp)
                expected = []
                for slug in ("demo-active", "demo-draft"):
                    readme = root / "projeler" / "uygulamalar" / slug / "README.md"
                    readme.parent.mkdir(parents=True)
                    readme.write_text("# Demo", encoding="utf-8")
                    expected.append(readme)
                    archived = readme.parent / "archive_v2" / "README.md"
                    archived.parent.mkdir()
                    archived.write_text("# Archived", encoding="utf-8")
                excluded = root / "arsiv/kapsam-disi/hidden/README.md"
                excluded.parent.mkdir(parents=True)
                excluded.write_text("# Excluded", encoding="utf-8")
                found = discover_project_readmes(root, {"project_roots": ["projeler/uygulamalar"]})
                self.assertEqual(found, sorted(expected))
        def test_standard_project_output_paths(self):
            import tempfile
            with tempfile.TemporaryDirectory() as tmp:
                report, state = project_output_paths(Path(tmp), "demo")
                self.assertEqual(report, Path(tmp) / "raporlar/projeler/demo/gemini/rapor.md")
                self.assertEqual(state, Path(tmp) / "raporlar/projeler/demo/gemini/state.json")
        def test_project_without_state_is_selectable_from_unified_root(self):
            import tempfile
            with tempfile.TemporaryDirectory() as tmp:
                root = Path(tmp)
                readme = root / "projeler/uygulamalar/new-project/README.md"
                readme.parent.mkdir(parents=True)
                readme.write_text("# New project", encoding="utf-8")
                selected = select_project(root, False)
                self.assertIsNotNone(selected)
                self.assertEqual(selected["readme"], "projeler/uygulamalar/new-project/README.md")
        def test_writing_root_is_not_an_application_discovery_root(self):
            import tempfile
            with tempfile.TemporaryDirectory() as tmp:
                root = Path(tmp)
                app = root / "projeler/uygulamalar/demo/README.md"
                work = root / "projeler/yazarlik/work/README.md"
                app.parent.mkdir(parents=True)
                work.parent.mkdir(parents=True)
                app.write_text("# app", encoding="utf-8")
                work.write_text("# work", encoding="utf-8")
                found = discover_project_readmes(root, {"project_roots": ["projeler/uygulamalar"]})
                self.assertEqual(found, [app])
        def test_project_discovery_rejects_non_application_roots(self):
            import tempfile
            with tempfile.TemporaryDirectory() as tmp:
                root = Path(tmp)
                (root / "projeler/yazarlik/work").mkdir(parents=True)
                (root / "projeler/yazarlik/work/README.md").write_text("# work", encoding="utf-8")
                with self.assertRaises(ValueError):
                    discover_project_readmes(root, {"project_roots": ["projeler/yazarlik"]})
                with self.assertRaises(ValueError):
                    discover_project_readmes(root, {"project_roots": ["projeler/uygulamalar", "projeler/yazarlik"]})
        def test_music_slug_excluded(self):
            self.assertTrue(is_excluded("suno-deneme", "projeler/uygulamalar/suno-deneme/README.md",
                {"excluded_slug_prefixes":["suno-"]})[0])
        def test_music_readme_marker(self):
            self.assertTrue(has_excluded_marker("Suno ile üretilen şarkı denemesi",
                {"excluded_readme_markers":["suno ile üretilen şarkı"]}))
        def test_truncation_is_utf8_safe(self):
            value, cut = truncate_utf8("ç" * 100, 11)
            self.assertTrue(cut)
            self.assertTrue(value.startswith("ç"))
        def test_schema_has_response_schema(self):
            self.assertIn("type", SCHEMA)
            self.assertIn("report_markdown", SCHEMA["properties"])
        def test_generate_content_is_called_once(self):
            fake_response = MagicMock()
            fake_response.__enter__.return_value.read.return_value = b'{"candidates":[]}'
            with patch("urllib.request.urlopen", return_value=fake_response) as mocked:
                try:
                    call_gemini("test-key", "test-model", "prompt")
                except Exception:
                    pass
            self.assertEqual(mocked.call_count, 1)
            request = mocked.call_args.args[0]
            self.assertEqual(request.get_header("X-goog-api-key"), "test-key")
            self.assertNotIn("key=", request.full_url)
        def test_rpm_tpm_rpd_429_classification(self):
            from io import BytesIO
            for metric, expected in [
                ("requests_per_minute", "quota_exceeded_rpm"),
                ("tokens_per_minute", "quota_exceeded_tpm"),
                ("requests_per_day", "quota_exceeded_rpd"),
            ]:
                err = urllib.error.HTTPError("https://example.invalid", 429, "quota",
                    {}, BytesIO(json.dumps({"error":{"message":metric}}).encode()))
                self.assertEqual(classify_error(err), expected)
        def test_server_error_classification(self):
            err = urllib.error.HTTPError("https://example.invalid", 503, "unavailable", {}, None)
            self.assertEqual(classify_error(err), "server_error")
        def test_timeout_classification(self):
            self.assertEqual(classify_error(TimeoutError("timeout")), "timeout_or_network_error")
        def test_old_state_fields_are_preserved(self):
            old = {"provider":"gemini","project_slug":"old","legacy_custom_field":"keep"}
            merged = merge_success_state(old, {"last_status":"success","schema_version":2})
            self.assertEqual(merged["legacy_custom_field"], "keep")
            self.assertEqual(merged["project_slug"], "old")
        def test_max_tokens_is_rejected(self):
            payload = {"candidates":[{"finishReason":"MAX_TOKENS","content":{"parts":[{"text":"{}"}]}}]}
            with self.assertRaises(ValueError):
                validate_payload(payload)
        def test_malformed_json_is_rejected(self):
            payload = {"candidates":[{"finishReason":"STOP","content":{"parts":[{"text":"not json"}]}}]}
            with self.assertRaises(json.JSONDecodeError):
                validate_payload(payload)
        def test_context_truncation_flag(self):
            value, cut = truncate_utf8("x" * 100, 20)
            self.assertTrue(cut)
            self.assertIn("BAĞLAM KESİLDİ", value)
        def test_report_date_rejects_stale_report(self):
            validate_report_metadata("- **İnceleme Tarihi:** 2026-12-31 (UTC)\\n- **Bağlam Kesintisi:** Var", "2026-12-31", True)
            with self.assertRaises(ValueError):
                validate_report_metadata("- **İnceleme Tarihi:** 2026-12-18 (UTC)\\n- **Bağlam Kesintisi:** Var", "2026-12-31", True)
    suite = unittest.defaultTestLoader.loadTestsFromTestCase(QuotaReviewTests)
    result = unittest.TextTestRunner(verbosity=2).run(suite)
    return 0 if result.wasSuccessful() else 1

if __name__ == "__main__":
    raise SystemExit(main())
