#!/usr/bin/env python3
"""Select the least-selected application project and increment its counter."""

from __future__ import annotations

import argparse
import json
import os
import tempfile
from datetime import datetime, timezone
from pathlib import Path
from typing import Any

COUNTER_RELATIVE_PATH = Path("projeler/uygulamalar/PROJE_SECIM_SAYACLARI.json")
PROJECTS_RELATIVE_PATH = Path("projeler/uygulamalar")


class SelectionError(Exception):
    """Raised when project selection cannot be completed safely."""


def load_counter_data(counter_path: Path) -> dict[str, Any]:
    try:
        data = json.loads(counter_path.read_text(encoding="utf-8"))
    except FileNotFoundError as exc:
        raise SelectionError(f"Counter file not found: {counter_path}") from exc
    except json.JSONDecodeError as exc:
        raise SelectionError(f"Counter file contains invalid JSON: {exc}") from exc

    if not isinstance(data, dict) or not isinstance(data.get("projects"), list):
        raise SelectionError("Counter file must contain a 'projects' array.")

    seen: set[str] = set()
    for index, project in enumerate(data["projects"]):
        if not isinstance(project, dict):
            raise SelectionError(f"Project record at index {index} is not an object.")
        project_id = project.get("id")
        count = project.get("selection_count")
        if not isinstance(project_id, str) or not project_id:
            raise SelectionError(f"Project record at index {index} has an invalid id.")
        if project_id in seen:
            raise SelectionError(f"Duplicate project id: {project_id}")
        seen.add(project_id)
        if isinstance(count, bool) or not isinstance(count, int) or count < 0:
            raise SelectionError(f"Invalid selection_count for project: {project_id}")

    if not data["projects"]:
        raise SelectionError("No projects are available for selection.")
    return data


def select_and_increment(repo_root: Path) -> dict[str, Any]:
    repo_root = repo_root.resolve()
    counter_path = repo_root / COUNTER_RELATIVE_PATH
    projects_root = repo_root / PROJECTS_RELATIVE_PATH
    data = load_counter_data(counter_path)

    # min() returns the first matching item, preserving JSON file order on ties.
    selected = min(data["projects"], key=lambda item: item["selection_count"])
    selected_id = selected["id"]
    selected_directory = projects_root / selected_id

    if not selected_directory.is_dir():
        raise SelectionError(
            f"Selected project directory not found: "
            f"{PROJECTS_RELATIVE_PATH.as_posix()}/{selected_id}"
        )

    selected["selection_count"] += 1
    selected_at = datetime.now(timezone.utc).replace(microsecond=0).isoformat()
    selected["last_selected_at"] = selected_at

    fd, temporary_name = tempfile.mkstemp(
        prefix=f".{counter_path.name}.", suffix=".tmp", dir=counter_path.parent
    )
    try:
        with os.fdopen(fd, "w", encoding="utf-8", newline="\n") as temporary_file:
            json.dump(data, temporary_file, ensure_ascii=False, indent=2)
            temporary_file.write("\n")
            temporary_file.flush()
            os.fsync(temporary_file.fileno())
        os.replace(temporary_name, counter_path)
    except Exception:
        try:
            os.unlink(temporary_name)
        except FileNotFoundError:
            pass
        raise

    return {
        "status": "selected",
        "project_id": selected_id,
        "project_name": selected.get("name", selected_id),
        "project_path": (PROJECTS_RELATIVE_PATH / selected_id).as_posix(),
        "selection_count": selected["selection_count"],
        "last_selected_at": selected_at,
    }


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--repo-root",
        type=Path,
        default=Path.cwd(),
        help="Repository checkout root (defaults to current directory).",
    )
    args = parser.parse_args()

    try:
        result = select_and_increment(args.repo_root)
    except SelectionError as exc:
        print(json.dumps({"status": "failed", "reason": str(exc)}, ensure_ascii=False))
        return 1

    print(json.dumps(result, ensure_ascii=False))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
