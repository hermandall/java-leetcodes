#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
OUT_DIR="$ROOT_DIR/out"

rm -rf "$OUT_DIR"
mkdir -p "$OUT_DIR"

mapfile -t SOURCES < <(find "$ROOT_DIR/src/main/java" "$ROOT_DIR/src/test/java" -name '*.java' | sort)

if [ "${#SOURCES[@]}" -eq 0 ]; then
  echo "No Java sources found."
  exit 1
fi

javac -d "$OUT_DIR" "${SOURCES[@]}"
java -cp "$OUT_DIR" TestRunner
