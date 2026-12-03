#!/usr/bin/env bash
# Runs every example (skips ones needing keyboard input). Fails if any crashes.
cd "$(dirname "$0")/../lessons"
fail=0
for f in */code/*.java; do
  if grep -q "// @skip-ci" "$f"; then echo "SKIP $f"; continue; fi
  if timeout 60 java "$f" < /dev/null > /dev/null 2>&1; then echo "OK   $f"; else echo "FAIL $f"; fail=1; fi
done
exit $fail
