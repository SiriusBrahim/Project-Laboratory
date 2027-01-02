import json
import tempfile
import unittest
from pathlib import Path

from proje_girdi_hazirlayici import (
    MAX_FILE_BYTES,
    MAX_TOTAL_BYTES,
    PackageError,
    build_input_package,
    write_package,
)


class InputPackageTests(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.root = Path(self.temp.name) / "sample"
        self.root.mkdir()

    def tearDown(self):
        self.temp.cleanup()

    def put(self, relative, content):
        path = self.root / relative
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_text(content, encoding="utf-8")
        return path

    def test_priority_docs_precede_source_and_paths_are_sorted(self):
        self.put("src/z.py", "z = 1\\n")
        self.put("src/a.py", "a = 1\\n")
        self.put("NEXT_STEPS.md", "next\\n")
        self.put("README.md", "readme\\n")
        package = build_input_package(self.root, "sample")
        self.assertEqual(
            [item["path"] for item in package["files"]],
            ["NEXT_STEPS.md", "README.md", "src/a.py", "src/z.py"],
        )

    def test_excludes_env_secret_and_build_directories(self):
        self.put(".env", "TOKEN=do-not-send\\n")
        self.put(
            "src/config.py",
            "API_KEY = 'AIza123456789012345678901234567890123456'\\n",
        )
        self.put("build/generated.py", "safe = True\\n")
        self.put("README.md", "safe documentation\\n")
        package = build_input_package(self.root, "sample")
        self.assertEqual([item["path"] for item in package["files"]], ["README.md"])
        reasons = {
            item["path"]: item["reason"]
            for item in package["metadata"]["excluded_files"]
        }
        self.assertEqual(reasons[".env"], "environment_file")
        self.assertEqual(reasons["src/config.py"], "possible_secret_detected")

    def test_detects_secret_in_quoted_json_key(self):
        self.put(
            "config/settings.json",
            '{"api_key": "realistic-secret-value-123456"}',
        )
        self.put("README.md", "safe")
        package = build_input_package(self.root, "sample")
        self.assertEqual([item["path"] for item in package["files"]], ["README.md"])
        self.assertEqual(
            package["metadata"]["excluded_files"][0]["reason"],
            "possible_secret_detected",
        )

    def test_oversized_file_is_skipped_without_truncation(self):
        self.put("README.md", "x" * (MAX_FILE_BYTES + 1))
        self.put("notes.md", "small")
        package = build_input_package(self.root, "sample")
        self.assertEqual([item["path"] for item in package["files"]], ["notes.md"])
        self.assertEqual(
            package["metadata"]["excluded_files"][0]["reason"],
            "file_size_limit",
        )
        self.assertEqual(package["metadata"]["scope"], "partial")

    def test_total_limit_marks_scope_partial(self):
        for index in range(7):
            self.put(f"docs/{index}.md", str(index) * (30 * 1024))
        package = build_input_package(self.root, "sample")
        self.assertEqual(package["metadata"]["scope"], "partial")
        self.assertEqual(package["metadata"]["input_total_bytes"], 6 * 30 * 1024)

    def test_total_limit_skips_all_following_files(self):
        for index in range(6):
            self.put(f"docs/{index:02}.md", "a" * (30 * 1024))
        self.put("docs/06.md", "b" * (25 * 1024))
        self.put("docs/07.md", "c" * (10 * 1024))
        package = build_input_package(self.root, "sample")
        self.assertEqual(package["metadata"]["input_file_count"], 6)
        self.assertEqual(package["metadata"]["input_total_bytes"], 180 * 1024)
        excluded = package["metadata"]["excluded_files"]
        self.assertEqual([item["path"] for item in excluded], ["docs/06.md", "docs/07.md"])
        self.assertTrue(all(item["reason"] == "total_size_limit" for item in excluded))

    def test_file_count_limit_marks_scope_partial(self):
        for index in range(61):
            self.put(f"docs/{index:02}.md", f"file {index}")
        package = build_input_package(self.root, "sample")
        self.assertEqual(package["metadata"]["input_file_count"], 60)
        self.assertEqual(package["metadata"]["scope"], "partial")

    def test_no_eligible_files_fails(self):
        self.put(".env", "x")
        with self.assertRaises(PackageError):
            build_input_package(self.root, "sample")

    def test_package_written_as_valid_json(self):
        self.put("README.md", "hello")
        package = build_input_package(self.root, "sample", "Sample Project")
        output = Path(self.temp.name) / "out" / "package.json"
        write_package(package, output)
        loaded = json.loads(output.read_text(encoding="utf-8"))
        self.assertEqual(loaded["project"]["name"], "Sample Project")
        self.assertEqual(loaded["files"][0]["content"], "hello")


if __name__ == "__main__":
    unittest.main()
