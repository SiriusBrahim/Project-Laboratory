#!/usr/bin/env python3
"""Read-only checks for Gemini state and workflow run artifacts."""
from __future__ import annotations
import argparse, json, os, sys, tempfile, unittest
from pathlib import Path

MODEL = "gemini-3.5-flash-lite"
STATE_ROOTS = (Path("raporlar/projeler"), Path("raporlar/yazarlik/eserler"))
SKIPS = {"skipped", "no_change", "no_meaningful_change"}

def check_state(label, data):
    errors, warnings = [], []
    if not isinstance(data, dict):
        return [label + ": JSON root must be an object"], warnings
    raw = data.get("last_status")
    status = raw.strip().lower() if isinstance(raw, str) else ""
    has_count, has_model = "api_requests" in data, "model_id" in data
    if not status:
        warnings.append(label + ": legacy state has no last_status")
    elif status == "quota_exceeded" or status.startswith("quota_exceeded_"):
        errors.append(label + ": quota failure: " + str(data.get("last_error") or status))
    elif status not in {"success"} | SKIPS:
        errors.append(label + ": failed/unknown last_status=" + repr(raw))
    if not has_count and not has_model:
        warnings.append(label + ": legacy state has no api_requests/model_id metrics")
        return errors, warnings
    if has_count != has_model:
        errors.append(label + ": api_requests and model_id must be paired")
    count = data.get("api_requests")
    if has_count and (isinstance(count, bool) or not isinstance(count, int) or count not in (0, 1)):
        errors.append(label + ": api_requests must be integer 0 or 1")
    if has_model and data.get("model_id") != MODEL:
        errors.append(label + ": unexpected model_id=" + repr(data.get("model_id")))
    if status == "success" and has_count and count != 1:
        errors.append(label + ": success requires api_requests=1")
    if status in SKIPS and has_count and count != 0:
        errors.append(label + ": skip requires api_requests=0")
    if has_count and has_model and data.get("output_mode") not in (None, "responseSchema"):
        warnings.append(label + ": output_mode is not responseSchema")
    if data.get("context_truncated") is True:
        warnings.append(label + ": context was truncated")
    return errors, warnings

def check_run(label, data):
    errors, warnings = [], []
    if not isinstance(data, dict):
        return [label + ": run.json must contain an object"], warnings
    status = str(data.get("status", "")).strip().lower()
    has_count, has_model = "api_requests" in data, "model_id" in data
    count = data.get("api_requests")
    # Historical workflow artifacts predate the single-request record contract.
    # Preserve them as auditable legacy evidence; never invent retroactive metrics.
    if not has_count and not has_model:
        if status == "success" or status in SKIPS:
            warnings.append(label + ": legacy run artifact has no api_requests/model_id metrics")
            errors.append(label + ": latest run artifact is legacy; one-request contract cannot be verified")
            return errors, warnings
        errors.append(label + ": failed/unknown legacy run status=" + (status or "missing"))
        return errors, warnings
    if has_count != has_model:
        errors.append(label + ": api_requests and model_id must be present together")
    if data.get("model_id") != MODEL:
        errors.append(label + ": run model_id missing or unexpected")
    if isinstance(count, bool) or not isinstance(count, int) or count not in (0, 1):
        errors.append(label + ": api_requests must be integer 0 or 1")
    if status == "success":
        if count != 1:
            errors.append(label + ": successful run requires exactly one API request")
        if not isinstance(data.get("context_truncated"), bool):
            errors.append(label + ": success requires boolean context_truncated")
        if data.get("output_mode") != "responseSchema":
            errors.append(label + ": success requires responseSchema output")
    elif status in SKIPS:
        if count != 0:
            errors.append(label + ": skip requires zero API requests")
        if not (data.get("skipped_reason") or data.get("excluded_by")):
            errors.append(label + ": silent skip has no reason")
    else:
        errors.append(label + ": failed/unknown run status=" + (status or "missing"))
    wf = data.get("workflow_status")
    if wf and wf not in {"success", "no_change"}:
        errors.append(label + ": workflow_status=" + repr(wf))
    return errors, warnings

def scan_states(root):
    total, errors, warnings, found = 0, [], [], False
    for rel in STATE_ROOTS:
        folder = root / rel
        if not folder.is_dir():
            continue
        for path in sorted(folder.glob("*/gemini/state.json")):
            found = True
            try:
                data = json.loads(path.read_text(encoding="utf-8"))
            except (OSError, UnicodeError, json.JSONDecodeError) as exc:
                errors.append(str(path.relative_to(root)) + ": invalid JSON (" + type(exc).__name__ + ")")
                continue
            total += 1
            e, w = check_state(path.relative_to(root).as_posix(), data)
            errors.extend(e); warnings.extend(w)
    if not found or not total:
        errors.append("No readable Gemini state JSON files found")
    return total, errors, warnings

def scan_artifacts(root):
    total, errors, warnings = 0, [], []
    for name in ("project", "writing"):
        folder = root / name
        files = sorted(folder.rglob("run.json")) if folder.is_dir() else []
        if len(files) != 1:
            errors.append(name + ": expected exactly one run.json, found " + str(len(files)))
            continue
        try:
            record = json.loads(files[0].read_text(encoding="utf-8"))
        except (OSError, UnicodeError, json.JSONDecodeError) as exc:
            errors.append(name + ": unreadable run.json (" + type(exc).__name__ + ")")
            continue
        total += 1
        item_errors, item_warnings = check_run(name, record)
        errors.extend(item_errors)
        warnings.extend(item_warnings)
    return total, errors, warnings

def main():
    parser=argparse.ArgumentParser()
    parser.add_argument("--root",type=Path,default=Path.cwd())
    parser.add_argument("--self-test",action="store_true")
    parser.add_argument("--artifacts-root",type=Path)
    args=parser.parse_args()
    if args.self_test:
        result=unittest.TextTestRunner(verbosity=2).run(unittest.defaultTestLoader.loadTestsFromTestCase(Tests))
        return 0 if result.wasSuccessful() else 1
    count, errors, warnings=scan_states(args.root.resolve())
    artifact_count=0
    if args.artifacts_root:
        artifact_count, artifact_errors, artifact_warnings=scan_artifacts(args.artifacts_root.resolve())
        errors.extend(artifact_errors)
        warnings.extend(artifact_warnings)
    print("Gemini state JSON checked:",count,"; run artifacts checked:",artifact_count)
    for item in warnings: print("WARNING:",item)
    for item in errors: print("ERROR:",item,file=sys.stderr)
    target=os.environ.get("GITHUB_STEP_SUMMARY")
    if target:
        with open(target,"a",encoding="utf-8") as f:
            f.write("## Gemini state validation\n\n")
            f.write("- State JSON: "+str(count)+"\n- Run artifacts: "+str(artifact_count)+"\n- Expected model: "+MODEL+"\n")
            for item in warnings: f.write("- Warning: "+item+"\n")
            for item in errors: f.write("- Error: "+item+"\n")
            if not errors: f.write("\n**Result: validation passed.**\n")
    return 1 if errors else 0

class Tests(unittest.TestCase):
    def test_success_requires_one_request_and_expected_model(self):
        self.assertEqual(check_state("x", {"last_status":"success","api_requests":1,"model_id":MODEL})[0], [])
        self.assertTrue(check_state("x", {"last_status":"success","api_requests":2,"model_id":MODEL})[0])
        self.assertTrue(check_state("x", {"last_status":"success","api_requests":1,"model_id":"wrong"})[0])
    def test_legacy_is_preserved_as_warning(self):
        e, w = check_state("x", {"last_status":"success"})
        self.assertEqual(e, []); self.assertTrue(w)
    def test_bad_status_and_quota_fail(self):
        self.assertTrue(check_state("x", {"last_status":"quota_exceeded_rpm"})[0])
        self.assertTrue(check_state("x", {"last_status":"invalid_output"})[0])
    def test_paired_metrics_and_integer(self):
        self.assertTrue(check_state("x", {"last_status":"success","api_requests":1})[0])
        self.assertTrue(check_state("x", {"last_status":"success","api_requests":True,"model_id":MODEL})[0])
    def test_skip_requires_zero_and_reason(self):
        self.assertEqual(check_run("x", {"status":"no_change","api_requests":0,"model_id":MODEL,"skipped_reason":"none"})[0], [])
        self.assertTrue(check_run("x", {"status":"skipped","api_requests":0,"model_id":MODEL})[0])
    def test_run_success_schema_and_context(self):
        record={"status":"success","api_requests":1,"model_id":MODEL,"context_truncated":False,"output_mode":"responseSchema"}
        self.assertEqual(check_run("x", record)[0], [])
        self.assertTrue(check_run("x", {"status":"success","api_requests":1,"model_id":MODEL})[0])
    def test_legacy_run_artifacts_block_latest_verification(self):
        errors, warnings = check_run("old-run", {"status":"success","project_slug":"old-project"})
        self.assertTrue(any("one-request contract cannot be verified" in item for item in errors))
        self.assertTrue(warnings)
    def test_legacy_latest_artifact_scan_fails_without_rewriting_history(self):
        with tempfile.TemporaryDirectory() as tmp:
            for name in ("project", "writing"):
                d = Path(tmp) / name
                d.mkdir()
                (d / "run.json").write_text(json.dumps({"status":"success","created_at":"2026-12-29T14:40:29Z"}))
            count, errors, warnings = scan_artifacts(Path(tmp))
            self.assertEqual(count, 2)
            self.assertEqual(len(errors), 2)
            self.assertEqual(len(warnings), 2)
            for name in ("project", "writing"):
                data = json.loads((Path(tmp) / name / "run.json").read_text())
                self.assertNotIn("api_requests", data)
    def test_state_files_follow_project_and_writing_layout(self):
        with tempfile.TemporaryDirectory() as tmp:
            paths = [Path(tmp) / "raporlar/projeler/demo/gemini/state.json",
                     Path(tmp) / "raporlar/yazarlik/eserler/work/gemini/state.json"]
            for path in paths:
                path.parent.mkdir(parents=True)
                path.write_text(json.dumps({"last_status":"success","api_requests":1,"model_id":MODEL}))
            self.assertEqual(scan_states(Path(tmp))[0], 2)
    def test_state_tree_corruption_and_empty_fail(self):
        with tempfile.TemporaryDirectory() as tmp:
            d=Path(tmp)/STATE_ROOTS[0]/"demo/gemini"; d.mkdir(parents=True); (d/"state.json").write_text("{")
            self.assertTrue(scan_states(Path(tmp))[1])
        with tempfile.TemporaryDirectory() as tmp:
            self.assertTrue(scan_states(Path(tmp))[1])
    def test_both_workflow_artifacts_are_required(self):
        with tempfile.TemporaryDirectory() as tmp:
            self.assertEqual(len(scan_artifacts(Path(tmp))[1]), 2)
            for name in ("project","writing"):
                d=Path(tmp)/name; d.mkdir()
                record={"status":"success","api_requests":1,"model_id":MODEL,"context_truncated":False,"output_mode":"responseSchema"}
                (d/"run.json").write_text(json.dumps(record))
            self.assertEqual(scan_artifacts(Path(tmp)), (2, [], []))

if __name__=="__main__":
    raise SystemExit(main())
