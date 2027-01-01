#!/usr/bin/env bash
# Commit only the given Gemini-owned output files to a persistent automation branch.
#
# The source workspace stays untouched. A detached worktree of the persistent
# branch is created, only the listed files are copied and staged, and the
# resulting commit is pushed without force. On a non-fast-forward rejection the
# latest branch tip is fetched and the same owned outputs are re-applied on top
# of it. Other commits on the branch are never overwritten.
set -euo pipefail

BRANCH=""
COMMIT_MESSAGE=""
ALLOW_REGEX=""
FILES=()

usage() {
  echo "Usage: $0 --branch <name> --commit-message <msg> --allow-regex <regex> -- <file>..." >&2
  exit 2
}

while [[ $# -gt 0 ]]; do
  case "$1" in
    --branch) BRANCH="${2:-}"; shift 2 ;;
    --commit-message) COMMIT_MESSAGE="${2:-}"; shift 2 ;;
    --allow-regex) ALLOW_REGEX="${2:-}"; shift 2 ;;
    --) shift; break ;;
    -h|--help) usage ;;
    *) echo "Unknown argument: $1" >&2; usage ;;
  esac
done

while [[ $# -gt 0 ]]; do
  FILES+=("$1")
  shift
done

[[ -n "$BRANCH" ]] || usage
[[ -n "$COMMIT_MESSAGE" ]] || usage
[[ -n "$ALLOW_REGEX" ]] || usage
(( ${#FILES[@]} > 0 )) || usage

SOURCE_ROOT="$(pwd)"
MAX_ATTEMPTS=3

for file in "${FILES[@]}"; do
  if [[ "$file" == /* || "$file" == *".."* ]]; then
    echo "Refusing unsafe output path: $file" >&2
    exit 1
  fi
  if [[ ! "$file" =~ $ALLOW_REGEX ]]; then
    echo "Output path is not owned by this automation: $file" >&2
    exit 1
  fi
  if [[ ! -f "$SOURCE_ROOT/$file" ]]; then
    echo "Expected output file is missing: $file" >&2
    exit 1
  fi
done

git fetch --no-tags origin "refs/heads/$BRANCH:refs/remotes/origin/$BRANCH"
PERSISTENT_REF="refs/remotes/origin/$BRANCH"

TMP_DIR="$(mktemp -d)"
WORKTREE="$TMP_DIR/work"
cleanup() {
  git worktree remove --force "$WORKTREE" >/dev/null 2>&1 || true
  rm -rf "$TMP_DIR"
}
trap cleanup EXIT

git worktree add --detach "$WORKTREE" "$PERSISTENT_REF" >/dev/null
git -C "$WORKTREE" config user.name "github-actions[bot]"
git -C "$WORKTREE" config user.email "41898282+github-actions[bot]@users.noreply.github.com"

stage_outputs() {
  local file
  for file in "${FILES[@]}"; do
    mkdir -p "$WORKTREE/$(dirname "$file")"
    cp "$SOURCE_ROOT/$file" "$WORKTREE/$file"
    git -C "$WORKTREE" add -- "$file"
  done

  # Safety net: only the explicitly listed owned files may be staged.
  local staged
  while IFS= read -r staged; do
    [[ -n "$staged" ]] || continue
    local allowed=0
    for file in "${FILES[@]}"; do
      if [[ "$staged" == "$file" ]]; then
        allowed=1
        break
      fi
    done
    if (( allowed == 0 )); then
      echo "Unexpected staged path: $staged" >&2
      exit 1
    fi
  done < <(git -C "$WORKTREE" diff --cached --name-only)
}

for (( attempt = 1; attempt <= MAX_ATTEMPTS; attempt++ )); do
  if (( attempt > 1 )); then
    echo "Push rejected; re-applying owned outputs on the latest $BRANCH tip (attempt $attempt/$MAX_ATTEMPTS)."
    git fetch --no-tags origin "refs/heads/$BRANCH:refs/remotes/origin/$BRANCH"
    git -C "$WORKTREE" reset --hard "$PERSISTENT_REF" >/dev/null
  fi

  stage_outputs

  if git -C "$WORKTREE" diff --cached --quiet; then
    echo "No output changes to commit for $BRANCH."
    exit 0
  fi

  git -C "$WORKTREE" commit -m "$COMMIT_MESSAGE" >/dev/null

  if git -C "$WORKTREE" push origin "HEAD:refs/heads/$BRANCH"; then
    git -C "$WORKTREE" rev-parse HEAD
    exit 0
  fi
done

echo "Failed to push Gemini outputs to $BRANCH after $MAX_ATTEMPTS attempts." >&2
exit 1
