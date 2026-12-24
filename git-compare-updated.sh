#!/usr/bin/bash

set -Eeuo pipefail

# Usage:
#   ./git-compare.sh [OPTIONS] REF1 REF2 [OUTPUT_DIR]
#
# Examples:
#   ./git-compare.sh main feature
#   ./git-compare.sh main origin/feature
#   ./git-compare.sh origin/main origin/dev
#   ./git-compare.sh abc123 def456
#   ./git-compare.sh --no-fetch main feature
#   ./git-compare.sh --base abc123 main feature
#
# Options:
#   --no-fetch     Do not fetch remote updates
#   --base REF     Explicitly specify comparison base
#   -h, --help     Show help

FETCH=true
BASE_REF=""
ARGS=()

usage() {
    sed -n '3,22p' "$0"
    exit 0
}

while [[ $# -gt 0 ]]; do
    case "$1" in
        --no-fetch)
            FETCH=false
            shift
            ;;
        --base)
            [[ $# -ge 2 ]] || {
                echo "Error: --base requires a reference"
                exit 1
            }
            BASE_REF=$2
            shift 2
            ;;
        -h|--help)
            usage
            ;;
        *)
            ARGS+=("$1")
            shift
            ;;
    esac
done

if [[ ${#ARGS[@]} -lt 2 || ${#ARGS[@]} -gt 3 ]]; then
    echo "Usage: $0 [OPTIONS] REF1 REF2 [OUTPUT_DIR]"
    exit 1
fi

REF1=${ARGS[0]}
REF2=${ARGS[1]}
OUT=${ARGS[2]:-git-compare-output}

# Validate repository
git rev-parse --is-inside-work-tree >/dev/null

# Fetch remote updates
if [[ "$FETCH" == true ]]; then
    echo "Fetching remote updates..."
    git fetch --all --prune
fi

# Resolve commits
resolve_commit() {
    git rev-parse --verify "$1^{commit}"
}

LEFT=$(resolve_commit "$REF1") || {
    echo "Error: Cannot resolve $REF1"
    exit 1
}

RIGHT=$(resolve_commit "$REF2") || {
    echo "Error: Cannot resolve $REF2"
    exit 1
}

# Find merge base
if [[ -n "$BASE_REF" ]]; then
    BASE=$(resolve_commit "$BASE_REF") || {
        echo "Error: Cannot resolve base $BASE_REF"
        exit 1
    }
else
    if [[ "$(git rev-parse --is-shallow-repository)" == true ]]; then
        echo "Error: Shallow repository detected."
        echo "Fetch complete history or specify --base."
        exit 1
    fi

    mapfile -t BASES < <(
        git merge-base --all "$LEFT" "$RIGHT"
    )

    if [[ ${#BASES[@]} -eq 0 ]]; then
        echo "Error: No common ancestor found."
        exit 1
    fi

    if [[ ${#BASES[@]} -gt 1 ]]; then
        echo "Error: Multiple merge bases found:"
        printf '  %s\n' "${BASES[@]}"
        echo "Please specify --base explicitly."
        exit 1
    fi

    BASE=${BASES[0]}
fi

# Validate output directory
if [[ -e "$OUT" ]]; then
    echo "Error: Output already exists: $OUT"
    exit 1
fi

mkdir -p "$OUT/left" "$OUT/right"

# Collect the union of paths changed from the merge base on either branch.
# Both output directories will contain the same comparison scope.
declare -A SEEN_PATHS=()
CHANGED_PATHS=()

collect_changed_paths() {
    local commit=$1
    local -a paths=()

    mapfile -d '' -t paths < <(
        git diff \
            --no-renames \
            --name-only \
            -z \
            "$BASE" "$commit"
    )

    local file
    for file in "${paths[@]}"; do
        if [[ -z ${SEEN_PATHS["$file"]+present} ]]; then
            SEEN_PATHS["$file"]=1
            CHANGED_PATHS+=("$file")
        fi
    done
}

collect_changed_paths "$LEFT"
collect_changed_paths "$RIGHT"

# Extract every path in the union that exists in the requested commit.
# If a file was changed only on the other branch, its unchanged version
# is still copied here so directory comparison tools see it on both sides.
extract() {
    local commit=$1
    local target=$2

    local -a existing=()
    local -a pathspecs=()
    local file

    for file in "${CHANGED_PATHS[@]}"; do
        if git cat-file -e "$commit:$file" 2>/dev/null; then
            existing+=("$file")
            pathspecs+=(":(literal)$file")
        fi
    done

    if [[ ${#existing[@]} -eq 0 ]]; then
        echo "$target: 0 files"
        return
    fi

    git archive \
        --format=tar \
        "$commit" \
        -- "${pathspecs[@]}" |
        tar -xf - -C "$target"

    echo "$target: ${#existing[@]} files"
}

echo
echo "========== Comparison =========="
echo "Base:  $BASE"
echo "Left:  $LEFT ($REF1)"
echo "Right: $RIGHT ($REF2)"
echo "================================"
echo

extract "$LEFT" "$OUT/left"
extract "$RIGHT" "$OUT/right"

# Generate a patch comparing the two target commits (committed files only).
git diff --no-ext-diff --no-renames --binary "$LEFT" "$RIGHT" > "$OUT/diff.patch"

# Generate a report containing the full commit messages unique to either side.
{
    echo "# Commit Messages"
    echo
    printf 'Base:  `%s`\n' "$BASE"
    printf 'REF1:  `%s` (%s)\n' "$LEFT" "$REF1"
    printf 'REF2:  `%s` (%s)\n' "$RIGHT" "$REF2"
    echo
    echo "The full commit message (subject and body) is shown for each commit unique to either branch."
    echo
    printf '%s\n' '- `<`: commit exists only in REF1'
    printf '%s\n' '- `>`: commit exists only in REF2'
    echo
    echo '```text'
    git log \
        --left-right \
        --cherry-pick \
        --format='%m %h%n%B%n---' \
        "$LEFT...$RIGHT"
    echo '```'
} > "$OUT/report.md"

echo
echo "Comparison ready:"
echo "  Left:   $OUT/left"
echo "  Right:  $OUT/right"
echo "  Diff:   $OUT/diff.patch"
echo "  Report: $OUT/report.md"
echo

