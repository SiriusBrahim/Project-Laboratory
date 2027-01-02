import json
import tempfile
import unittest
from pathlib import Path

from proje_secici import SelectionError, select_and_increment


class ProjectSelectorTests(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.root = Path(self.temp.name)
        self.projects = self.root / "projeler" / "uygulamalar"
        self.projects.mkdir(parents=True)
        self.counter = self.projects / "PROJE_SECIM_SAYACLARI.json"

    def tearDown(self):
        self.temp.cleanup()

    def write_data(self, projects):
        self.counter.write_text(
            json.dumps({"schema_version": 1, "projects": projects}, ensure_ascii=False),
            encoding="utf-8",
        )

    def project(self, project_id, count):
        return {
            "id": project_id,
            "name": project_id,
            "selection_count": count,
            "last_selected_at": None,
        }

    def test_selects_first_project_when_minimum_is_tied(self):
        self.write_data([self.project("first", 0), self.project("second", 0)])
        (self.projects / "first").mkdir()
        (self.projects / "second").mkdir()

        result = select_and_increment(self.root)
        data = json.loads(self.counter.read_text(encoding="utf-8"))

        self.assertEqual(result["project_id"], "first")
        self.assertEqual(data["projects"][0]["selection_count"], 1)
        self.assertEqual(data["projects"][1]["selection_count"], 0)
        self.assertIsNotNone(data["projects"][0]["last_selected_at"])

    def test_selects_lowest_count_even_when_later_in_file(self):
        self.write_data([
            self.project("first", 3),
            self.project("second", 1),
            self.project("third", 2),
        ])
        for project_id in ("first", "second", "third"):
            (self.projects / project_id).mkdir()

        result = select_and_increment(self.root)
        self.assertEqual(result["project_id"], "second")

    def test_missing_directory_does_not_change_counter_file(self):
        self.write_data([self.project("missing", 0), self.project("present", 1)])
        before = self.counter.read_bytes()

        with self.assertRaises(SelectionError):
            select_and_increment(self.root)

        self.assertEqual(self.counter.read_bytes(), before)

    def test_rejects_duplicate_ids_without_changing_file(self):
        self.write_data([self.project("same", 0), self.project("same", 0)])
        before = self.counter.read_bytes()

        with self.assertRaises(SelectionError):
            select_and_increment(self.root)

        self.assertEqual(self.counter.read_bytes(), before)

    def test_empty_project_list_fails(self):
        self.write_data([])
        with self.assertRaises(SelectionError):
            select_and_increment(self.root)


if __name__ == "__main__":
    unittest.main()
