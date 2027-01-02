#!/usr/bin/env python3
"""Build a bounded, deterministic, secret-screened project input package."""
from __future__ import annotations

import argparse
import hashlib
import json
import os
import re
import tempfile
from datetime import datetime, timezone
from pathlib import Path
from typing import Any

MAX_FILE_BYTES = 32 * 1024
MAX_TOTAL_BYTES = 200 * 1024
MAX_FILES = 60

EXCLUDED_DIRS = {
    ".git", ".github", ".idea", ".gradle", ".venv", "venv", "node_modules",
    "vendor", "build", "dist", "out", "target", "coverage", ".next", ".expo",
    "pods", "deriveddata", "__pycache__", ".pytest_cache", ".mypy_cache", ".tox",
    "tmp", "temp", "cache", "caches", "generated", "third_party", "gemini",
}
EXCLUDED_FILE_NAMES = {"proje_secim_sayaclari.json", "rapor.json"}
PRIORITY_DOCS = {
    "readme.md", "current_status.md", "decisions.md", "next_steps.md",
    "project_history.md", "timeline_ve_kararlar.md", "gemini_handoff.md",
    "project_handoff.md", "agents.md", "contributing.md", "architecture.md",
}
CONFIG_NAMES = {
    "pyproject.toml", "requirements.txt", "package.json", "cargo.toml", "go.mod",
    "gemfile", "podfile", "build.gradle", "build.gradle.kts", "settings.gradle",
    "settings.gradle.kts", "pom.xml", "pubspec.yaml",
}
ALLOWED_SUFFIXES = {
    ".md", ".kt", ".java", ".py", ".js", ".jsx", ".ts", ".tsx", ".dart",
    ".swift", ".go", ".rs", ".cs", ".cpp", ".h", ".html", ".css", ".scss",
    ".sql", ".sh", ".yml", ".yaml", ".toml", ".ini", ".xml", ".json",
    ".proto", ".graphql", ".gql", ".txt",
}
SECRET_PATTERNS = [
    re.compile(r"-----BEGIN (?:RSA |EC |OPENSSH )?PRIVATE KEY-----", re.I),
    re.compile(r"\bAKIA[0-9A-Z]{16}\b"),
    re.compile(r"\bgh[pousr]_[A-Za-z0-9]{20,}\b"),
    re.compile(r"\bgithub_pat_[A-Za-z0-9_]{20,}\b"),
    re.compile(r"\bAIza[0-9A-Za-z_-]{30,}\b"),
    re.compile(
        r"""(?im)(?:^|[{\s,])["']?(?:api[_-]?key|access[_-]?token|refresh[_-]?token|auth[_-]?token|client[_-]?secret|secret[_-]?key|private[_-]?key|password|passwd|secret)["']?\s*[:=]\s*["']?(?!your[_ -]|<|xxx|changeme|placeholder|example)[A-Za-z0-9._~+/=-]{12,}"""
    ),
    re.compile(r"(?i)\bBearer\s+[A-Za-z0-9._~+/=-]{20,}"),
]


class PackageError(Exception):
    """Raised when a safe input package cannot be produced."""


def _role(path: str) -> tuple[int, str]:
    name = Path(path).name.casefold()
    if name in PRIORITY_DOCS:
        return 0, "project_document"
    if name in CONFIG_NAMES or name.endswith((".openapi.yaml", ".openapi.json")):
        return 1, "project_configuration"
    return 2, "source_or_test"


def _is_test(path: str) -> bool:
    name = Path(path).name.casefold()
    return name.startswith("test_") or ".test." in name or ".spec." in name


def _secret_detected(content: str) -> bool:
    return any(pattern.search(content) for pattern in SECRET_PATTERNS)


def _walk_files(project_root: Path):
    for current, dirs, files in os.walk(project_root, followlinks=False):
        current_path = Path(current)
        dirs[:] = sorted(
            [
                name for name in dirs
                if name.casefold() not in EXCLUDED_DIRS
                and not (current_path / name).is_symlink()
            ],
            key=str.casefold,
        )
        for filename in sorted(files, key=str.casefold):
            path = current_path / filename
            if path.is_symlink() or not path.is_file():
                continue
            yield path


def build_input_package(
    project_root: Path, project_id: str, project_name: str | None = None
) -> dict[str, Any]:
    root = project_root.resolve(strict=True)
    if not root.is_dir():
        raise PackageError(f"Project directory is not a directory: {project_root}")
    if not project_id or Path(project_id).name != project_id or project_id in {".", ".."}:
        raise PackageError("Invalid project id.")

    candidates: list[tuple[int, str, str, bytes, str]] = []
    excluded: list[dict[str, str]] = []
    limit_omissions = False
    for path in _walk_files(root):
        relative = path.relative_to(root).as_posix()
        lower_name = path.name.casefold()
        if lower_name in EXCLUDED_FILE_NAMES or "lock" in lower_name:
            excluded.append({"path": relative, "reason": "excluded_file"})
            continue
        if lower_name == ".env" or lower_name.startswith(".env."):
            excluded.append({"path": relative, "reason": "environment_file"})
            continue
        if not (
            path.suffix.casefold() in ALLOWED_SUFFIXES
            or lower_name.endswith((".openapi.yaml", ".openapi.json"))
        ):
            continue
        try:
            raw = path.read_bytes()
        except OSError:
            excluded.append({"path": relative, "reason": "unreadable_file"})
            continue
        if len(raw) > MAX_FILE_BYTES:
            excluded.append({"path": relative, "reason": "file_size_limit"})
            limit_omissions = True
            continue
        if b"\x00" in raw:
            excluded.append({"path": relative, "reason": "binary_content"})
            continue
        try:
            text = raw.decode("utf-8")
        except UnicodeDecodeError:
            excluded.append({"path": relative, "reason": "not_utf8"})
            continue
        if _secret_detected(text):
            excluded.append({"path": relative, "reason": "possible_secret_detected"})
            continue
        priority, role = _role(relative)
        if _is_test(relative):
            role = "test"
        candidates.append((priority, relative.casefold(), relative, raw, role))

    candidates.sort(key=lambda item: (item[0], item[1]))
    included: list[dict[str, Any]] = []
    total_bytes = 0
    total_limit_reached = False
    for _, _, relative, raw, role in candidates:
        size = len(raw)
        if len(included) >= MAX_FILES:
            excluded.append({"path": relative, "reason": "file_count_limit"})
            limit_omissions = True
            continue
        if total_limit_reached or total_bytes + size > MAX_TOTAL_BYTES:
            excluded.append({"path": relative, "reason": "total_size_limit"})
            limit_omissions = True
            total_limit_reached = True
            continue
        included.append({
            "path": relative,
            "sha256": hashlib.sha256(raw).hexdigest(),
            "size_bytes": size,
            "role": role,
            "content": raw.decode("utf-8"),
        })
        total_bytes += size

    if not included:
        raise PackageError("No eligible project files were found; package was not created.")

    return {
        "schema_version": "1.0",
        "project": {"id": project_id, "name": project_name or project_id},
        "metadata": {
            "generated_at": datetime.now(timezone.utc).replace(microsecond=0).isoformat(),
            "scope": "partial" if limit_omissions else "full",
            "input_file_count": len(included),
            "input_total_bytes": total_bytes,
            "excluded_file_count": len(excluded),
            "input_files": [
                {key: item[key] for key in ("path", "sha256", "size_bytes", "role")}
                for item in included
            ],
            "excluded_files": sorted(excluded, key=lambda item: item["path"].casefold()),
        },
        "files": included,
    }


def write_package(package: dict[str, Any], output_path: Path) -> None:
    output_path.parent.mkdir(parents=True, exist_ok=True)
    fd, temp_name = tempfile.mkstemp(
        prefix=f".{output_path.name}.", suffix=".tmp", dir=output_path.parent
    )
    try:
        with os.fdopen(fd, "w", encoding="utf-8", newline="\n") as handle:
            json.dump(package, handle, ensure_ascii=False, indent=2)
            handle.write("\n")
            handle.flush()
            os.fsync(handle.fileno())
        os.replace(temp_name, output_path)
    except Exception:
        try:
            os.unlink(temp_name)
        except FileNotFoundError:
            pass
        raise


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--project-root", type=Path, required=True)
    parser.add_argument("--project-id", required=True)
    parser.add_argument("--project-name")
    parser.add_argument(
        "--output", type=Path, required=True,
        help="Package path; keep outside the repository.",
    )
    args = parser.parse_args()
    try:
        package = build_input_package(args.project_root, args.project_id, args.project_name)
        write_package(package, args.output)
    except (PackageError, OSError) as exc:
        print(json.dumps({"status": "failed", "reason": str(exc)}, ensure_ascii=False))
        return 1
    metadata = package["metadata"]
    print(json.dumps({
        "status": "prepared",
        "project_id": args.project_id,
        "output": str(args.output),
        "input_file_count": metadata["input_file_count"],
        "input_total_bytes": metadata["input_total_bytes"],
        "excluded_file_count": metadata["excluded_file_count"],
        "scope": metadata["scope"],
    }, ensure_ascii=False))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
