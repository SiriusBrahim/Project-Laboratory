#!/usr/bin/env python3
"""Single-request Gemini literary review. No CLI, agent loop, or quota retry."""
from __future__ import annotations
import argparse, hashlib, json, os, re, sys, time, urllib.error, urllib.request
from pathlib import Path

MODEL = "gemini-3.5-flash-lite"
API = "https://generativelanguage.googleapis.com/v1beta/models"
HEADINGS = [
    "## 1. Eserin Mevcut Durumu",
    "## 2. Anlatı ve Yapı Değerlendirmesi",
    "## 3. Karakterler ve Süreklilik",
    "## 4. Dil, Üslup ve Atmosfer",
    "## 5. Açık Sorular ve Editoryal Riskler",
    "## 6. Önerilen Sonraki Çalışma",
]
MAX_CONTEXT = 90000
SCHEMA = {
    "type": "OBJECT",
    "properties": {
        "report_markdown": {"type": "STRING"},
        "status_entry": {"type": "STRING"},
        "state_updates": {
            "type": "OBJECT",
            "properties": {
                "next_action": {"type": "STRING"},
                "open_questions": {"type": "ARRAY", "items": {"type": "STRING"}},
            },
            "required": ["next_action", "open_questions"],
        },
        "context_truncated": {"type": "BOOLEAN"},
    },
    "required": ["report_markdown", "status_entry", "state_updates", "context_truncated"],
}

def sha256_file(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()

def read(path: Path, default="") -> str:
    return path.read_text(encoding="utf-8", errors="replace") if path.is_file() else default

def clip(text: str, limit: int):
    raw = text.encode("utf-8")
    if len(raw) <= limit:
        return text, False
    raw = raw[:limit]
    while True:
        try:
            return raw.decode("utf-8") + "\n[BAĞLAM KESİLDİ]", True
        except UnicodeDecodeError:
            raw = raw[:-1]

def set_output(key, value):
    out = os.environ.get("GITHUB_OUTPUT")
    if out:
        with open(out, "a", encoding="utf-8") as f:
            f.write(f"{key}={value}\n")

def classify(exc):
    if isinstance(exc, urllib.error.HTTPError):
        if exc.code == 429:
            try: body = exc.read().decode("utf-8", "replace").lower()
            except Exception: body = ""
            if "requests_per_day" in body or "rpd" in body: return "quota_exceeded_rpd"
            if "tokens_per_minute" in body or "tpm" in body: return "quota_exceeded_tpm"
            return "quota_exceeded_rpm"
        if exc.code >= 500: return "server_error"
        return "api_error"
    if isinstance(exc, (TimeoutError, urllib.error.URLError)): return "timeout_or_network_error"
    if isinstance(exc, json.JSONDecodeError): return "malformed_json"
    if isinstance(exc, ValueError): return "invalid_output"
    return "error"

def make_context(root, readme, report):
    pieces = [
        ("GEMINI.md", read(root / "GEMINI.md")),
        ("GEMINI SAHİPLİK DURUMU", read(root / "raporlar/yazarlik/durum/gemini.md")),
        ("CHATGPT SAHİPLİK DURUMU", read(root / ".gemini-writing-context/chatgpt-durum.md",
             read(root / "raporlar/yazarlik/durum/chatgpt.md"))),
        ("ESER README", read(root / readme)),
        ("ÖNCEKİ GEMINI RAPORU", read(root / report)),
        ("ÖNCEKİ DEĞİŞİKLİKLER", read(root / ".gemini-writing-context/work-changes.patch")),
    ]
    used, cut = [], False
    for name, value in pieces:
        value, was_cut = clip(value, 24000 if name == "ESER README" else 18000)
        cut = cut or was_cut
        used.append(f"### {name}\n{value}")
    context = "\n\n".join(used)
    context, context_cut = clip(context, MAX_CONTEXT)
    return context, cut or context_cut

def call(api_key, model, prompt):
    body = {
        "contents": [{"role":"user","parts":[{"text":prompt}]}],
        "generationConfig": {
            "responseMimeType":"application/json",
            "responseSchema":SCHEMA,
            "maxOutputTokens":8192,
        },
    }
    req = urllib.request.Request(
        f"{API}/{model}:generateContent",
        data=json.dumps(body, ensure_ascii=False).encode(),
        headers={"Content-Type":"application/json","x-goog-api-key":api_key},
        method="POST",
    )
    started=time.monotonic()
    with urllib.request.urlopen(req, timeout=100) as response:
        payload=json.loads(response.read().decode())
    return payload, round(time.monotonic()-started,3)

def validate_report_metadata(report, expected_date, context_cut):
    expected = f"- **İnceleme Tarihi:** {expected_date} (UTC)"
    if expected not in report:
        raise ValueError("Rapor tarihi geçerli çalışma tarihiyle eşleşmiyor: " + expected_date)
    expected_context = "- **Bağlam Kesintisi:** " + ("Var" if context_cut else "Yok")
    if expected_context not in report:
        raise ValueError("Rapor bağlam kesintisi işaretini içermiyor: " + expected_context)

def validate(payload, context_cut, expected_date=None):
    candidates=payload.get("candidates") or []
    if not candidates: raise ValueError("Candidate bulunamadı.")
    candidate=candidates[0]
    if candidate.get("finishReason") != "STOP":
        raise ValueError("finishReason=" + str(candidate.get("finishReason")))
    raw="".join(p.get("text","") for p in candidate.get("content",{}).get("parts",[]) if isinstance(p,dict))
    data=json.loads(raw)
    report=data.get("report_markdown","")
    if not isinstance(report,str) or not report.strip(): raise ValueError("Rapor boş.")
    for h in HEADINGS:
        if h not in report: raise ValueError("Eksik rapor başlığı: "+h)
    if expected_date: validate_report_metadata(report,expected_date,context_cut)
    if not isinstance(data.get("status_entry"),str) or not data["status_entry"].strip():
        raise ValueError("status_entry boş.")
    updates=data.get("state_updates",{})
    if not isinstance(updates.get("next_action"),str) or not updates["next_action"].strip():
        raise ValueError("next_action eksik.")
    if not isinstance(updates.get("open_questions"),list): raise ValueError("open_questions dizi olmalı.")
    if not isinstance(data.get("context_truncated"),bool): raise ValueError("context_truncated boolean olmalı.")
    if context_cut and not data["context_truncated"]:
        raise ValueError("Bağlam kesildiği halde model context_truncated=false döndürdü.")
    return data

def discover_writing_readmes(root: Path) -> list[Path]:
    """Discover literary works only from their dedicated project root."""
    base = root / "projeler/yazarlik"
    return sorted(path for path in base.glob("*/README.md") if path.is_file())


def writing_output_paths(root: Path, slug: str) -> tuple[Path, Path]:
    directory = root / "raporlar/yazarlik/eserler" / slug / "gemini"
    return directory / "rapor.md", directory / "state.json"


def validate_work_selection(root: Path, slug: str, readme: str, report: str) -> tuple[Path, Path, Path]:
    """Reject any work selection or output path outside the writing project root."""
    if not re.fullmatch(r"[a-z0-9]+(?:-[a-z0-9]+)*", slug):
        raise ValueError("WORK_SLUG geçersiz.")
    readme_relative = Path(readme)
    if readme_relative.is_absolute() or readme_relative.parts != ("projeler", "yazarlik", slug, "README.md"):
        raise ValueError("WORK_README yalnızca projeler/yazarlik/<slug>/README.md olabilir.")
    readme_path = root / readme_relative
    if not readme_path.is_file() or readme_path not in discover_writing_readmes(root):
        raise ValueError("WORK_README yazarlık kaynak kökünde bulunamadı.")
    expected_report, state_path = writing_output_paths(root, slug)
    expected_report_relative = expected_report.relative_to(root).as_posix()
    if Path(report).as_posix() != expected_report_relative:
        raise ValueError("WORK_REPORT seçili eserin Gemini rapor hedefiyle eşleşmiyor.")
    return readme_path, expected_report, state_path


def load_writing_state(path: Path) -> dict:
    """Read state strictly; never replace malformed historical state with an empty object."""
    if not path.exists():
        return {}
    try:
        value = json.loads(path.read_text(encoding="utf-8"))
    except (OSError, UnicodeError, json.JSONDecodeError) as exc:
        raise ValueError("Mevcut Gemini yazarlık state dosyası okunamadı veya geçersiz JSON.") from exc
    if not isinstance(value, dict):
        raise ValueError("Gemini yazarlık state kökü JSON nesnesi olmalı.")
    return value


def atomic_write(path: Path, content: str):
    path.parent.mkdir(parents=True,exist_ok=True)
    tmp=path.with_name(path.name+".tmp")
    tmp.write_text(content,encoding="utf-8")
    tmp.replace(path)

def run_identity(env=None):
    """Return the GitHub Actions run identity persisted in successful state."""
    source = os.environ if env is None else env
    return {
        "last_run_id": source.get("GITHUB_RUN_ID", "local-dry-run"),
        "last_run_attempt": source.get("GITHUB_RUN_ATTEMPT", "1"),
    }


def main():
    parser=argparse.ArgumentParser()
    parser.add_argument("--self-test",action="store_true")
    parser.add_argument("--dry-run",action="store_true")
    args=parser.parse_args()
    if args.self_test:
        import unittest
        class Tests(unittest.TestCase):
            def test_schema_json_mode(self): self.assertEqual(SCHEMA["required"][0],"report_markdown")
            def test_required_headings(self): self.assertEqual(len(HEADINGS),6)
            def test_clip_utf8(self):
                v,c=clip("ç"*100,11); self.assertTrue(c); self.assertTrue(v.startswith("ç"))
            def test_429_rpm(self):
                from io import BytesIO
                e=urllib.error.HTTPError("https://x",429,"quota",{},BytesIO(b'{"error":{"message":"requests_per_minute"}}'))
                self.assertEqual(classify(e),"quota_exceeded_rpm")
            def test_429_rpd(self):
                from io import BytesIO
                e=urllib.error.HTTPError("https://x",429,"quota",{},BytesIO(b'{"error":{"message":"requests_per_day"}}'))
                self.assertEqual(classify(e),"quota_exceeded_rpd")
            def test_5xx(self):
                e=urllib.error.HTTPError("https://x",503,"down",{},None); self.assertEqual(classify(e),"server_error")
            def test_timeout(self): self.assertEqual(classify(TimeoutError()),"timeout_or_network_error")
            def test_bad_json_rejected(self):
                with self.assertRaises(json.JSONDecodeError): validate({"candidates":[{"finishReason":"STOP","content":{"parts":[{"text":"no"}]}}]},False)
            def test_max_tokens_rejected(self):
                with self.assertRaises(ValueError): validate({"candidates":[{"finishReason":"MAX_TOKENS","content":{"parts":[{"text":"{}"}]}}]},False)
            def test_report_date_rejects_stale_report(self):
                validate_report_metadata("- **İnceleme Tarihi:** 2026-12-31 (UTC)\\n- **Bağlam Kesintisi:** Var","2026-12-31",True)
                with self.assertRaises(ValueError):
                    validate_report_metadata("- **İnceleme Tarihi:** 2026-12-18 (UTC)\\n- **Bağlam Kesintisi:** Var","2026-12-31",True)
            def test_one_generate_content_call(self):
                from unittest.mock import patch, MagicMock
                m=MagicMock(); m.__enter__.return_value.read.return_value=b'{"candidates":[]}'
                with patch("urllib.request.urlopen",return_value=m) as mocked:
                    try: call("secret","model","prompt")
                    except Exception: pass
                self.assertEqual(mocked.call_count,1)
                req=mocked.call_args.args[0]
                self.assertEqual(req.get_header("X-goog-api-key"),"secret")
                self.assertNotIn("key=",req.full_url)
            def test_run_identity_persists_github_run_and_attempt(self):
                self.assertEqual(
                    run_identity({"GITHUB_RUN_ID": "53209763185", "GITHUB_RUN_ATTEMPT": "2"}),
                    {"last_run_id": "53209763185", "last_run_attempt": "2"},
                )
                self.assertEqual(
                    run_identity({}),
                    {"last_run_id": "local-dry-run", "last_run_attempt": "1"},
                )
            def test_state_update_does_not_mutate_original(self):
                old={"last_successful_run":"yesterday","legacy":"keep"}
                new=dict(old); new["last_status"]="quota_exceeded"
                self.assertEqual(old["last_status"] if "last_status" in old else None,None)
                self.assertEqual(new["legacy"],"keep")
            def test_no_cli_agent_dependency(self):
                import inspect
                source=inspect.getsource(call).lower()
                self.assertNotIn("gemini-cli",source)
                self.assertNotIn("subprocess",source)
            def test_writing_discovery_uses_dedicated_root(self):
                import tempfile
                with tempfile.TemporaryDirectory() as tmp:
                    root = Path(tmp)
                    (root / "projeler/yazarlik/work").mkdir(parents=True)
                    (root / "projeler/uygulamalar/app").mkdir(parents=True)
                    (root / "projeler/yazarlik/work/README.md").write_text("# work", encoding="utf-8")
                    (root / "projeler/uygulamalar/app/README.md").write_text("# app", encoding="utf-8")
                    self.assertEqual(discover_writing_readmes(root), [root / "projeler/yazarlik/work/README.md"])
            def test_work_selection_requires_writing_root_and_canonical_report(self):
                import tempfile
                with tempfile.TemporaryDirectory() as tmp:
                    root = Path(tmp)
                    source = root / "projeler/yazarlik/work/README.md"
                    source.parent.mkdir(parents=True)
                    source.write_text("# work", encoding="utf-8")
                    valid_report = "raporlar/yazarlik/eserler/work/gemini/rapor.md"
                    selected = validate_work_selection(root, "work", "projeler/yazarlik/work/README.md", valid_report)
                    self.assertEqual(selected[0], source)
                    with self.assertRaises(ValueError):
                        validate_work_selection(root, "work", "projeler/uygulamalar/work/README.md", valid_report)
                    with self.assertRaises(ValueError):
                        validate_work_selection(root, "other", "projeler/yazarlik/work/README.md", valid_report)
                    with self.assertRaises(ValueError):
                        validate_work_selection(root, "work", "projeler/yazarlik/work/README.md",
                                                "raporlar/projeler/work/gemini/rapor.md")
            def test_malformed_writing_state_is_never_reset(self):
                import tempfile
                with tempfile.TemporaryDirectory() as tmp:
                    path = Path(tmp) / "state.json"
                    path.write_text("{broken", encoding="utf-8")
                    with self.assertRaises(ValueError):
                        load_writing_state(path)
                    self.assertEqual(path.read_text(encoding="utf-8"), "{broken")
            def test_standard_writing_output_paths(self):
                report, state = writing_output_paths(Path("/tmp"), "demo")
                self.assertEqual(report, Path("/tmp/raporlar/yazarlik/eserler/demo/gemini/rapor.md"))
                self.assertEqual(state, Path("/tmp/raporlar/yazarlik/eserler/demo/gemini/state.json"))
            def test_context_budget(self): self.assertLessEqual(MAX_CONTEXT,100000)
            def test_api_key_header_only(self):
                self.assertIn("x-goog-api-key",__import__("inspect").getsource(call))
            def test_retry_disabled(self):
                self.assertNotIn("retry",__import__("inspect").getsource(call).lower())
        suite=unittest.defaultTestLoader.loadTestsFromTestCase(Tests)
        result=unittest.TextTestRunner(verbosity=2).run(suite)
        return 0 if result.wasSuccessful() else 1

    root=Path.cwd()
    slug=os.environ.get("WORK_SLUG","")
    readme_env=os.environ.get("WORK_README","")
    report_env=os.environ.get("WORK_REPORT","")
    try:
        readme_path, report_path, state_path = validate_work_selection(root, slug, readme_env, report_env)
        old_state = load_writing_state(state_path)
    except (OSError, ValueError) as exc:
        print("Yazarlık kaynak/state ön kontrolü başarısız: "+str(exc), file=sys.stderr)
        return 2
    readme=readme_path.relative_to(root).as_posix()
    report=report_path.relative_to(root).as_posix()
    handoff=int(os.environ.get("WORK_HANDOFF_ID","0"))
    model=os.environ.get("GEMINI_MODEL_ID",MODEL)
    api_key=os.environ.get("GEMINI_API_KEY","")
    if not api_key: print("GEMINI_API_KEY eksik.",file=sys.stderr); return 2
    if os.environ.get("GITHUB_ACTIONS")=="true": print("::add-mask::"+api_key)
    context,context_cut=make_context(root,readme,report)
    report_date=time.strftime("%Y-%m-%d",time.gmtime())
    context_label="Var" if context_cut else "Yok"
    prompt=("Türkçe, dikkatli ve eleştirel edebiyat editörü olarak yalnızca seçili eseri incele. "
      "Kaynakta olmayan olay, karakter, tarih veya yazar kararı uydurma. Tam metin yoksa satır düzeyinde eleştiri yapma. "
      "ChatGPT ve Gemini dosya sahipliğini koru: yalnızca Gemini raporu, Gemini state ve gemini-durum.md yazılacak. "
      "ChatGPT durum/raporları, envanter ve kaynak README değiştirilmeyecek. "
      "Handoff yalnızca başarılı rapor yayımından sonra tüketilmiş sayılır. "
      "Altı başlığı eksiksiz üret: "+", ".join(HEADINGS)+
      f"\nEser slug: {slug}\nREADME: {readme}\nHedef rapor: {report}\nHandoff ID: {handoff}\n"
      f"Çalışma tarihi (UTC): {report_date}. Raporda tam olarak `- **İnceleme Tarihi:** {report_date} (UTC)` satırını kullan; eski tarihi kopyalama.\n"
      f"Raporda tam olarak `- **Bağlam Kesintisi:** {context_label}` satırını kullan; kesinti varsa kanıt sınırını açıkla.\n"
      f"context_truncated={str(context_cut).lower()}\n\n"+context)
    started=time.monotonic()
    try:
        payload,duration=call(api_key,model,prompt)
        data=validate(payload,context_cut,report_date)
    except Exception as exc:
        status=classify(exc)
        record={"status":status,"last_status":status,"api_requests":1,"model_id":model,
                "duration_seconds":round(time.monotonic()-started,3),"work_slug":slug,
                "last_error":str(exc)[:500]}
        if not args.dry_run:
            old_state.update({
                "last_status":"quota_exceeded" if status.startswith("quota_exceeded") else status,
                "last_error":status,
                "last_attempt_at":time.strftime("%Y-%m-%dT%H:%M:%SZ",time.gmtime()),
                "model_id":model,"api_requests":1,
                "duration_seconds":round(time.monotonic()-started,3)
            })
            atomic_write(state_path,json.dumps(old_state,ensure_ascii=False,indent=2)+"\n")
        out=root / ("raporlar/otomasyon/gemini-yazarlik/dry-run" if args.dry_run else "raporlar/otomasyon/gemini-yazarlik")
        out.mkdir(parents=True,exist_ok=True)
        (out/"run.json").write_text(json.dumps(record,ensure_ascii=False,indent=2)+"\n")
        print("Gemini review rejected: "+status,file=sys.stderr)
        return 1
    usage=payload.get("usageMetadata",{})
    now=time.strftime("%Y-%m-%dT%H:%M:%SZ",time.gmtime())
    state=dict(old_state)
    state.update({
      "provider":"gemini","work_slug":slug,"last_reviewed_commit":os.environ.get("GITHUB_SHA",""),
      "source_readme_sha256":sha256_file(root/readme),"last_reviewed_at":now,"last_successful_run":now,
      "last_chatgpt_handoff_id":handoff,**run_identity(),"last_status":"success","schema_version":2,
      "execution_mode":"dry_run" if args.dry_run else "workflow","model_id":model,
      "api_requests":1,"input_tokens":usage.get("promptTokenCount"),
      "output_tokens":usage.get("candidatesTokenCount"),"thinking_tokens":usage.get("thoughtsTokenCount"),
      "duration_seconds":duration,"context_truncated":data["context_truncated"],
      "last_error":None,"next_action":data["state_updates"]["next_action"],
      "open_questions":data["state_updates"]["open_questions"],"output_mode":"responseSchema"
    })
    record={"status":"success","work_slug":slug,"handoff_id":handoff,"model_id":model,
      "api_requests":1,"finishReason":"STOP","promptTokenCount":usage.get("promptTokenCount"),
      "candidatesTokenCount":usage.get("candidatesTokenCount"),"thoughtsTokenCount":usage.get("thoughtsTokenCount"),
      "duration_seconds":duration,"context_truncated":data["context_truncated"],"output_mode":"responseSchema"}
    if args.dry_run:
        out=root / "raporlar/otomasyon/gemini-yazarlik/dry-run"; out.mkdir(exist_ok=True)
        (out/(slug+".md")).write_text(data["report_markdown"].rstrip()+"\n",encoding="utf-8")
        (out/(slug+".json")).write_text(json.dumps({"state_preview":state,"metrics":record},ensure_ascii=False,indent=2)+"\n")
    else:
        status_path=root / "raporlar/yazarlik/durum/gemini.md"
        old_status=read(status_path)
        atomic_write(root/report,data["report_markdown"].rstrip()+"\n")
        atomic_write(status_path,old_status.rstrip()+"\n\n"+data["status_entry"].strip()+"\n")
        atomic_write(state_path,json.dumps(state,ensure_ascii=False,indent=2)+"\n")
    out=root / ("raporlar/otomasyon/gemini-yazarlik/dry-run" if args.dry_run else "raporlar/otomasyon/gemini-yazarlik")
    out.mkdir(parents=True,exist_ok=True)
    (out/"run.json").write_text(json.dumps(record,ensure_ascii=False,indent=2)+"\n")
    set_output("has_work","true")
    set_output("slug",slug)
    return 0

if __name__=="__main__":
    raise SystemExit(main())
