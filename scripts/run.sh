#!/usr/bin/env bash
set -euo pipefail

if [ "$#" -lt 1 ]; then
  echo "Usage: ./scripts/run.sh <fully.qualified.ClassName> [args...]"
  exit 1
fi

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
OUT_DIR="$ROOT_DIR/out"
CLASS_NAME="$1"
shift

mkdir -p "$OUT_DIR"
mapfile -t SOURCES < <(find "$ROOT_DIR/src/main/java" -name '*.java' | sort)

javac -d "$OUT_DIR" "${SOURCES[@]}"
java -cp "$OUT_DIR" "$CLASS_NAME" "$@"
