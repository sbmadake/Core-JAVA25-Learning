#!/usr/bin/env bash
# Usage: ./scripts/run.sh <lesson-number> <FileName>   e.g. ./scripts/run.sh 03 Loops
set -euo pipefail
DIR=$(ls -d "$(dirname "$0")"/../lessons/${1:?lesson number}-* | head -n1)
java "$DIR/code/${2:?file name}.java"
