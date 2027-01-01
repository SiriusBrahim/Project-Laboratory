#!/usr/bin/env python3
"""Read-only checks for the persistent Gemini automation branches.

Checks file ownership of branch-unique commits, expected active report/state
locations, preserved historical outputs, obsolete output paths/references, and
source-code sync with main. It never modifies a branch or a working tree.
"""
from __future__ import annotations

import argparse
import os
import re
import subprocess
import sys
import tempfile
import unittest
from pathlib import Path

MAIN_REF = "origin/main"
PROJECT_REF = "origin/automation/gemini-project-review"
WRITING_REF = "origin/automation/gemini-writing-review"

PROJECT_OWNED = re.compile(r"^raporlar/projeler/[^/]+/gemini/(rapor\.md|state\.json)$")
WRITING_ACTIVE = re.compile(r"^raporlar/yazarlik/eserler/[^/]+/gemini/(rapor\.md|state\.json)$")
WRITING_HISTORY = re.compile(
    r"^raporlar/yazarlik/gecmis/(eserler/[^/]+/gemini/(rapor\.md|state\.json)|gemini-durum-legacy\.md)$"
)
WRITING_STATUS = "raporlar/yazarlik/durum/gemini.md"

SOURCE_PREFIXES = ("scripts/", ".github/workflows/", "config/")
SOURCE_FILES = ("GEMINI.md",)

CHATGPT_OWNED = (
    re.compile(r"^raporlar/yazarlik/durum/chatgpt\.md$"),
    re.compile(r"^raporlar/yazarlik/gecmis/chatgpt/"),
    re.compile(r"^raporlar/yazarlik/eserler/[^/]+/chatgpt/"),
    re.compile(r"^raporlar/projeler/[^/]+/chatgpt/"),
    re.compile(r"^raporlar/projeler/[^/]+/ortak-hafiza/"),
)

LEGACY_ROOTS = (
    "raporlar/gemini",
    "raporlar/chatgpt",
    "raporlar/ortak-hafiza",
    "raporlar/yazarlik/gemini-durum.md",
    "raporlar/yazarlik/chatgpt-durum.md",
    "raporlar/yazarlik/eser-envanteri.json",
)

FORBIDDEN_REFERENCES = (
    "raporlar/gemini/",
    "projeler/aktif",
    "raporlar/yazarlik/gemini-durum.md",
    "raporlar/ortak-hafiza",
    "create-pull-request",
)
REFERENCE_FILES = (
    ".github/workflows/gemini-project-review.yml",
    ".github/workflows/gemini-writing-review.yml",
    ".github/workflows/automation-health-check.yml",
    "scripts/gemini_project_review.py",
    "scripts/gemini_writing_review.py",
)


def is_source(path: str) -> bool:
    return path.startswith(SOURCE_PREFIXES) or path in SOURCE_FILES


def is_chatgpt_owned(path: str) -> bool:
    return any(pattern.search(path) for pattern in CHATGPT_OWNED)


def is_project_owned(path: str) -> bool:
    return bool(PROJECT_OWNED.match(path))


def is_writing_owned(path: str) -> bool:
    return (
        path == WRITING_STATUS
        or bool(WRITING_ACTIVE.match(path))
        or bool(WRITING_HISTORY.match(path))
    )


def parse_name_status(output: str) -> list[tuple[str, str, str]]:
    changes = []
    for line in output.splitlines():
        if not line.strip():
            continue
        parts = line.split("\t")
        if len(parts) >= 3 and parts[0][:1] in ("R", "C"):
            changes.append((parts[0], parts[1], parts[2]))
        elif len(parts) >= 2:
            changes.append((parts[0], parts[1], parts[1]))
    return changes


def classify_changes(kind: str, changes: list[tuple[str, str, str]]) -> list[str]:
    errors = []
    for _status, old, new in changes:
        for path in {old, new}:
            if not path:
                continue
            if is_chatgpt_owned(path):
                errors.append(kind + ": ChatGPT-owned path changed: " + path)
                continue
            if is_source(path):
                continue
            if kind == "project":
                if is_project_owned(path):
                    continue
                if is_writing_owned(path):
                    errors.append(kind + ": writing-owned path changed: " + path)
                else:
                    errors.append(kind + ": unexpected non-owned path changed: " + path)
            elif kind == "writing":
                if is_writing_owned(path):
                    continue
                if is_project_owned(path):
                    errors.append(kind + ": project-owned path changed: " + path)
                else:
                    errors.append(kind + ": unexpected non-owned path changed: " + path)
            else:
                errors.append("unknown automation kind: " + kind)
    return errors


def check_active_outputs(root: Path, kind: str) -> list[str]:
    errors = []
    if kind == "project":
        output_root = root / "raporlar/projeler"
        source_root = root / "projeler/uygulamalar"
    else:
        output_root = root / "raporlar/yazarlik/eserler"
        source_root = root / "projeler/yazarlik"
    if not output_root.is_dir():
        return [kind + ": output root missing: " + output_root.name]
    for folder in sorted(output_root.glob("*/gemini")):
        slug = folder.parent.name
        relative = folder.relative_to(root).as_posix()
        if not (source_root / slug / "README.md").is_file():
            errors.append(kind + ": active output without source README: " + relative)
        report = folder / "rapor.md"
        state = folder / "state.json"
        if not report.is_file() or not state.is_file():
            errors.append(kind + ": incomplete report/state pair: " + relative)
    if kind == "writing" and not (root / WRITING_STATUS).is_file():
        errors.append("writing: missing Gemini status file: " + WRITING_STATUS)
    return errors


def check_legacy_paths(root: Path, kind: str) -> list[str]:
    errors = []
    for relative in LEGACY_ROOTS:
        if (root / relative).exists():
            errors.append(kind + ": legacy output path exists: " + relative)
    return errors


def check_references(main_root: Path) -> list[str]:
    errors = []
    for relative in REFERENCE_FILES:
        path = main_root / relative
        if not path.is_file():
            errors.append("reference check target missing: " + relative)
            continue
        text = path.read_text(encoding="utf-8", errors="replace")
        for pattern in FORBIDDEN_REFERENCES:
            if pattern in text:
                errors.append("obsolete reference '" + pattern + "' in " + relative)
    return errors


def git_output(repo: Path, *args: str) -> str:
    result = subprocess.run(
        ["git", *args], cwd=repo, text=True, capture_output=True, check=False
    )
    if result.returncode:
        raise RuntimeError(
            "git command failed: " + " ".join(args[:3]) + ": " + result.stderr.strip()
        )
    return result.stdout


def source_drift(repo: Path, main_ref: str, branch_ref: str) -> list[str]:
    output = git_output(
        repo,
        "diff",
        "--name-only",
        main_ref,
        branch_ref,
        "--",
        "scripts",
        ".github/workflows",
        "config",
        "GEMINI.md",
    )
    return [line.strip() for line in output.splitlines() if line.strip()]


def run_checks(args: argparse.Namespace) -> tuple[list[str], list[str]]:
    errors: list[str] = []
    warnings: list[str] = []
    repo = args.repo.resolve()
    main_root = args.main_root.resolve()
    project_root = args.project_root.resolve()
    writing_root = args.writing_root.resolve()

    refs = {
        "main": args.main_ref,
        "project": args.project_ref,
        "writing": args.writing_ref,
    }
    for label, ref in refs.items():
        result = subprocess.run(
            ["git", "rev-parse", "--verify", "--quiet", ref + "^{commit}"],
            cwd=repo,
            capture_output=True,
            check=False,
        )
        if result.returncode:
            errors.append(label + ": branch ref not accessible: " + ref)
    if errors:
        return errors, warnings

    for kind, ref in (("project", args.project_ref), ("writing", args.writing_ref)):
        try:
            merge_base = git_output(repo, "merge-base", args.main_ref, ref).strip()
            changes = parse_name_status(
                git_output(repo, "diff", "--name-status", "-M", merge_base, ref)
            )
            errors.extend(classify_changes(kind, changes))
            drift = source_drift(repo, args.main_ref, ref)
            if drift:
                warnings.append(
                    kind
                    + ": source code differs from main (fourth sync automation pending): "
                    + ", ".join(drift)
                )
        except RuntimeError as exc:
            errors.append(kind + ": " + str(exc))

    errors.extend(check_active_outputs(project_root, "project"))
    errors.extend(check_active_outputs(writing_root, "writing"))
    errors.extend(check_legacy_paths(project_root, "project"))
    errors.extend(check_legacy_paths(writing_root, "writing"))
    errors.extend(check_references(main_root))
    return errors, warnings


def report(errors: list[str], warnings: list[str]) -> None:
    print("Automation branch validation errors:", len(errors))
    print("Automation branch validation warnings:", len(warnings))
    for item in warnings:
        print("WARNING:", item)
    for item in errors:
        print("ERROR:", item, file=sys.stderr)
    target = os.environ.get("GITHUB_STEP_SUMMARY")
    if target:
        with open(target, "a", encoding="utf-8") as handle:
            handle.write("## Automation branch validation\n\n")
            handle.write("- Errors: " + str(len(errors)) + "\n")
            handle.write("- Warnings: " + str(len(warnings)) + "\n")
            for item in warnings:
                handle.write("- Warning: " + item + "\n")
            for item in errors:
                handle.write("- Error: " + item + "\n")
            if not errors:
                handle.write("\n**Result: branch validation passed.**\n")


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--self-test", action="store_true")
    parser.add_argument("--repo", type=Path, default=Path.cwd())
    parser.add_argument("--main-root", type=Path, default=Path.cwd())
    parser.add_argument("--project-root", type=Path, required=False)
    parser.add_argument("--writing-root", type=Path, required=False)
    parser.add_argument("--main-ref", default=MAIN_REF)
    parser.add_argument("--project-ref", default=PROJECT_REF)
    parser.add_argument("--writing-ref", default=WRITING_REF)
    args = parser.parse_args()
    if args.self_test:
        suite = unittest.defaultTestLoader.loadTestsFromTestCase(Tests)
        result = unittest.TextTestRunner(verbosity=2).run(suite)
        return 0 if result.wasSuccessful() else 1
    if args.project_root is None or args.writing_root is None:
        parser.error("--project-root and --writing-root are required")
    errors, warnings = run_checks(args)
    report(errors, warnings)
    return 1 if errors else 0


class Tests(unittest.TestCase):
    def test_classify_allows_owned_outputs_and_history(self):
        changes = [
            ("M", "raporlar/projeler/demo/gemini/rapor.md", "raporlar/projeler/demo/gemini/rapor.md"),
            ("M", "raporlar/projeler/demo/gemini/state.json", "raporlar/projeler/demo/gemini/state.json"),
        ]
        self.assertEqual(classify_changes("project", changes), [])
        writing_changes = [
            ("R100", "raporlar/yazarlik/eserler/old/gemini/rapor.md", "raporlar/yazarlik/gecmis/eserler/old/gemini/rapor.md"),
            ("M", "raporlar/yazarlik/durum/gemini.md", "raporlar/yazarlik/durum/gemini.md"),
        ]
        self.assertEqual(classify_changes("writing", writing_changes), [])

    def test_classify_rejects_chatgpt_and_other_automation_outputs(self):
        errors = classify_changes(
            "project",
            [("M", "raporlar/projeler/demo/chatgpt/denetim.md", "raporlar/projeler/demo/chatgpt/denetim.md")],
        )
        self.assertTrue(any("ChatGPT-owned" in item for item in errors))
        errors = classify_changes(
            "writing",
            [("M", "raporlar/yazarlik/durum/chatgpt.md", "raporlar/yazarlik/durum/chatgpt.md")],
        )
        self.assertTrue(any("ChatGPT-owned" in item for item in errors))
        errors = classify_changes(
            "project",
            [("M", "raporlar/yazarlik/eserler/work/gemini/rapor.md", "raporlar/yazarlik/eserler/work/gemini/rapor.md")],
        )
        self.assertTrue(any("writing-owned" in item for item in errors))
        errors = classify_changes(
            "writing",
            [("M", "raporlar/projeler/demo/gemini/rapor.md", "raporlar/projeler/demo/gemini/rapor.md")],
        )
        self.assertTrue(any("project-owned" in item for item in errors))

    def test_source_code_changes_are_allowed(self):
        changes = [("M", "scripts/gemini_project_review.py", "scripts/gemini_project_review.py")]
        self.assertEqual(classify_changes("project", changes), [])

    def test_active_output_without_source_readme_fails(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            folder = root / "raporlar/yazarlik/eserler/old-work/gemini"
            folder.mkdir(parents=True)
            (folder / "rapor.md").write_text("# report", encoding="utf-8")
            (folder / "state.json").write_text("{}", encoding="utf-8")
            (root / "raporlar/yazarlik/durum").mkdir(parents=True)
            (root / "raporlar/yazarlik/durum/gemini.md").write_text("# status", encoding="utf-8")
            errors = check_active_outputs(root, "writing")
            self.assertTrue(any("without source README" in item for item in errors))

    def test_active_output_with_source_readme_and_pair_passes(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            (root / "projeler/uygulamalar/demo").mkdir(parents=True)
            (root / "projeler/uygulamalar/demo/README.md").write_text("# demo", encoding="utf-8")
            folder = root / "raporlar/projeler/demo/gemini"
            folder.mkdir(parents=True)
            (folder / "rapor.md").write_text("# report", encoding="utf-8")
            (folder / "state.json").write_text("{}", encoding="utf-8")
            self.assertEqual(check_active_outputs(root, "project"), [])

    def test_legacy_paths_and_references_are_reported(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            (root / "raporlar/gemini").mkdir(parents=True)
            errors = check_legacy_paths(root, "project")
            self.assertTrue(any("legacy output path" in item for item in errors))
            (root / ".github/workflows").mkdir(parents=True)
            for relative in REFERENCE_FILES:
                path = root / relative
                path.parent.mkdir(parents=True, exist_ok=True)
                path.write_text("uses create-pull-request and raporlar/gemini/", encoding="utf-8")
            errors = check_references(root)
            self.assertTrue(any("create-pull-request" in item for item in errors))
            self.assertTrue(any("raporlar/gemini/" in item for item in errors))


if __name__ == "__main__":
    raise SystemExit(main())
