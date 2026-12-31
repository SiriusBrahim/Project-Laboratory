#!/usr/bin/env python3
"""Validate the canonical reports tree and reject legacy output locations."""
from __future__ import annotations

import json
import sys
import tempfile
import unittest
from pathlib import Path

REQUIRED_FILES = (
    "raporlar/README.md",
    "raporlar/yazarlik/envanter.json",
    "raporlar/yazarlik/durum/gemini.md",
    "raporlar/yazarlik/durum/chatgpt.md",
    "raporlar/otomasyon/gemini-proje/README.md",
    "raporlar/otomasyon/gemini-yazarlik/README.md",
    "raporlar/otomasyon/health-check/README.md",
)
REQUIRED_DIRS = (
    "projeler/uygulamalar",
    "projeler/yazarlik",
    "raporlar/projeler",
    "raporlar/yazarlik/eserler",
    "raporlar/denetimler/portfoy",
)
LEGACY_PATHS = (
    "raporlar/gemini",
    "raporlar/chatgpt",
    "raporlar/ortak-hafiza",
    "raporlar/yazarlik/gemini-durum.md",
    "raporlar/yazarlik/chatgpt-durum.md",
    "raporlar/yazarlik/eser-envanteri.json",
)


def inspect_layout(root: Path) -> tuple[list[str], dict]:
    errors = []
    for rel in REQUIRED_FILES:
        if not (root / rel).is_file():
            errors.append("Missing required file: " + rel)
    for rel in REQUIRED_DIRS:
        if not (root / rel).is_dir():
            errors.append("Missing required directory: " + rel)
    for rel in LEGACY_PATHS:
        if (root / rel).exists():
            errors.append("Legacy report path still exists: " + rel)

    project_root = root / "projeler"
    if project_root.is_dir() and any(project_root.glob("*/README.md")):
        errors.append("Project README files must be nested under projeler/uygulamalar or projeler/yazarlik")
    application_root = root / "projeler/uygulamalar"
    writing_source_root = root / "projeler/yazarlik"
    app_slugs = {p.parent.name for p in application_root.glob("*/README.md") if p.is_file()}
    writing_slugs = {p.parent.name for p in writing_source_root.glob("*/README.md") if p.is_file()}
    overlap = app_slugs & writing_slugs
    if overlap:
        errors.append("Project slug appears in both source roots: " + ", ".join(sorted(overlap)))

    project_reports = 0
    project_states = 0
    project_root = root / "raporlar/projeler"
    if project_root.is_dir():
        for folder in sorted(project_root.glob("*/gemini")):
            report = folder / "rapor.md"
            state = folder / "state.json"
            if not report.is_file():
                errors.append("Project Gemini report missing: " + str(report.relative_to(root)))
            else:
                project_reports += 1
            if not state.is_file():
                errors.append("Project Gemini state missing: " + str(state.relative_to(root)))
            else:
                project_states += 1

    writing_reports = 0
    writing_states = 0
    writing_root = root / "raporlar/yazarlik/eserler"
    if writing_root.is_dir():
        for folder in sorted(writing_root.glob("*/gemini")):
            report = folder / "rapor.md"
            state = folder / "state.json"
            if not report.is_file():
                errors.append("Writing Gemini report missing: " + str(report.relative_to(root)))
            else:
                writing_reports += 1
            if not state.is_file():
                errors.append("Writing Gemini state missing: " + str(state.relative_to(root)))
            else:
                writing_states += 1

    inventory_path = root / "raporlar/yazarlik/envanter.json"
    if inventory_path.is_file():
        try:
            inventory = json.loads(inventory_path.read_text(encoding="utf-8"))
            if not isinstance(inventory, dict) or not isinstance(inventory.get("works"), list):
                errors.append("Writing inventory must contain a works array")
            else:
                inventory_items = [item for item in inventory["works"] if isinstance(item, dict)]
                inventory_slugs = [str(item.get("slug", "")).strip() for item in inventory_items]
                if any(not slug for slug in inventory_slugs):
                    errors.append("Writing inventory contains an item without a slug")
                if len(inventory_slugs) != len(set(inventory_slugs)):
                    errors.append("Writing inventory contains duplicate slugs")
                for item in inventory_items:
                    slug = str(item.get("slug", "")).strip()
                    readme = str(item.get("readme") or item.get("path") or "").strip()
                    expected_readme = f"projeler/yazarlik/{slug}/README.md"
                    if slug and readme != expected_readme:
                        errors.append("Writing catalog path is not canonical for slug: " + slug)
                    if slug and slug not in writing_slugs:
                        errors.append("Writing catalog entry has no matching writing folder: " + slug)
        except (OSError, UnicodeError, json.JSONDecodeError) as exc:
            errors.append("Writing inventory is invalid JSON: " + type(exc).__name__)

    return errors, {
        "project_reports": project_reports,
        "project_states": project_states,
        "writing_reports": writing_reports,
        "writing_states": writing_states,
    }


def main() -> int:
    errors, stats = inspect_layout(Path.cwd())
    print("Report layout:", json.dumps(stats, ensure_ascii=False, sort_keys=True))
    for error in errors:
        print("ERROR:", error, file=sys.stderr)
    if errors:
        return 1
    print("Report layout validation passed.")
    return 0


class Tests(unittest.TestCase):
    def create_minimal_layout(self, root: Path):
        for rel in REQUIRED_FILES:
            path = root / rel
            path.parent.mkdir(parents=True, exist_ok=True)
            path.write_text('{"works": []}' if rel.endswith("envanter.json") else "ok", encoding="utf-8")
        for rel in REQUIRED_DIRS:
            (root / rel).mkdir(parents=True, exist_ok=True)

    def test_canonical_layout_passes(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            self.create_minimal_layout(root)
            (root / "projeler/uygulamalar/demo").mkdir(parents=True)
            (root / "projeler/uygulamalar/demo/README.md").write_text("# app", encoding="utf-8")
            (root / "projeler/yazarlik/work").mkdir(parents=True)
            (root / "projeler/yazarlik/work/README.md").write_text("# work", encoding="utf-8")
            (root / "raporlar/yazarlik/envanter.json").write_text(
                json.dumps({"works": [{"slug": "work", "readme": "projeler/yazarlik/work/README.md"}]}),
                encoding="utf-8",
            )
            errors, stats = inspect_layout(root)
            self.assertEqual(errors, [])
            self.assertEqual(stats["project_reports"], 0)

    def test_direct_project_root_is_rejected(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            self.create_minimal_layout(root)
            (root / "projeler/legacy").mkdir(parents=True)
            (root / "projeler/legacy/README.md").write_text("# legacy", encoding="utf-8")
            errors, _ = inspect_layout(root)
            self.assertTrue(any("must be nested" in item for item in errors))

    def test_duplicate_slug_across_roots_is_rejected(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            self.create_minimal_layout(root)
            for rel in ("projeler/uygulamalar/demo/README.md", "projeler/yazarlik/demo/README.md"):
                path = root / rel
                path.parent.mkdir(parents=True, exist_ok=True)
                path.write_text("# demo", encoding="utf-8")
            errors, _ = inspect_layout(root)
            self.assertTrue(any("appears in both source roots" in item for item in errors))

    def test_unlisted_writing_folder_remains_valid_source(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            self.create_minimal_layout(root)
            source = root / "projeler/yazarlik/new-work/README.md"
            source.parent.mkdir(parents=True)
            source.write_text("# New work", encoding="utf-8")
            (root / "raporlar/yazarlik/envanter.json").write_text(
                json.dumps({"works": []}), encoding="utf-8"
            )
            errors, _ = inspect_layout(root)
            self.assertEqual(errors, [])

    def test_application_folder_is_not_promoted_by_writing_catalog(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            self.create_minimal_layout(root)
            source = root / "projeler/uygulamalar/writing-tool/README.md"
            source.parent.mkdir(parents=True)
            source.write_text("# Writing application", encoding="utf-8")
            (root / "raporlar/yazarlik/envanter.json").write_text(
                json.dumps({"works": []}), encoding="utf-8"
            )
            errors, _ = inspect_layout(root)
            self.assertEqual(errors, [])

    def test_legacy_roots_are_rejected(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            self.create_minimal_layout(root)
            (root / "raporlar/gemini").mkdir(parents=True)
            errors, _ = inspect_layout(root)
            self.assertTrue(any("raporlar/gemini" in item for item in errors))

    def test_report_and_state_must_be_paired(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            self.create_minimal_layout(root)
            report_dir = root / "raporlar/projeler/demo/gemini"
            report_dir.mkdir(parents=True)
            (report_dir / "rapor.md").write_text("# report", encoding="utf-8")
            errors, _ = inspect_layout(root)
            self.assertTrue(any("Project Gemini state missing" in item for item in errors))

    def test_project_and_writing_pairs_are_counted(self):
        with tempfile.TemporaryDirectory() as tmp:
            root = Path(tmp)
            self.create_minimal_layout(root)
            for base, slug in (("raporlar/projeler", "demo"), ("raporlar/yazarlik/eserler", "work")):
                folder = root / base / slug / "gemini"
                folder.mkdir(parents=True)
                (folder / "rapor.md").write_text("# report", encoding="utf-8")
                (folder / "state.json").write_text("{}", encoding="utf-8")
            errors, stats = inspect_layout(root)
            self.assertEqual(errors, [])
            self.assertEqual(stats["project_reports"], 1)
            self.assertEqual(stats["writing_states"], 1)


if __name__ == "__main__":
    if "--self-test" in sys.argv:
        result = unittest.TextTestRunner(verbosity=2).run(
            unittest.defaultTestLoader.loadTestsFromTestCase(Tests)
        )
        raise SystemExit(0 if result.wasSuccessful() else 1)
    raise SystemExit(main())
