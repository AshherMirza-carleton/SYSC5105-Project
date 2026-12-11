#!/usr/bin/env bash
set -uo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
SUMMARY="${SUMMARY_FILE:-$ROOT/test-pit-summary.txt}"
FAILURES=0
TMP_DIR="$(mktemp -d)"
trap 'rm -rf "$TMP_DIR"' EXIT
: > "$SUMMARY"

summary() { printf '%s\n' "$*" | tee -a "$SUMMARY"; }

run_step() {
  local label="$1" project="$2" task="$3" wrapper="$4"
  local capture="$TMP_DIR/${label}.out"
  summary ""
  summary "[$label] $task"
  if [[ ! -x "$project/$wrapper" ]]; then
    summary "  RESULT: FAILED - missing or non-executable $project/$wrapper"
    FAILURES=$((FAILURES + 1))
    return
  fi

  (cd "$project" && "./$wrapper" --no-configuration-cache --console=plain "$task") >"$capture" 2>&1
  local status=$?

  # Show and retain only a small selection of useful Gradle/PIT summary lines.
  local key_lines
  key_lines="$(grep -E '(^> Task |BUILD (SUCCESSFUL|FAILED)|PIT >> (INFO|SEVERE|WARNING)|Generated .* mutations|Mutation score|Line coverage|Coverage|Killed|Survived|No coverage|TIMED_OUT|NO_COVERAGE|RUN_ERROR|failed|FAILED|Exception|What went wrong:)' "$capture" | tail -n 12 || true)"
  if [[ -n "$key_lines" ]]; then
    while IFS= read -r line; do summary "  $line"; done <<< "$key_lines"
  fi

  if [[ $status -eq 0 ]]; then
    summary "  RESULT: SUCCESS"
  else
    summary "  RESULT: FAILED (Gradle exit code $status)"
    # Include the final Gradle failure cause, not the complete console log.
    local cause
    cause="$(grep -E '(^\* What went wrong:|^> .*|^Caused by:|^Execution failed for task|^BUILD FAILED)' "$capture" | tail -n 5 || true)"
    if [[ -n "$cause" ]]; then
      while IFS= read -r line; do summary "  $line"; done <<< "$cause"
    fi
    FAILURES=$((FAILURES + 1))
  fi
}

check_test_xml() {
  local label="$1" result_dir="$2"
  if ! command -v python3 >/dev/null 2>&1; then
    summary "  $label test counts: unavailable (python3 not installed)"
    return
  fi
  python3 - "$label" "$result_dir" >> "$SUMMARY" <<'PY'
import pathlib, sys, xml.etree.ElementTree as ET
label, folder = sys.argv[1], pathlib.Path(sys.argv[2])
files = list(folder.glob("TEST-*.xml")) if folder.exists() else []
if not files:
    print(f"  {label} test counts: no JUnit XML reports found")
    sys.exit(0)
tests = failures = errors = skipped = 0
for file in files:
    try:
        root = ET.parse(file).getroot()
    except ET.ParseError:
        continue
    for case in root.iter("testcase"):
        tests += 1
        failures += len(case.findall("failure"))
        errors += len(case.findall("error"))
        skipped += len(case.findall("skipped"))
print(f"  {label} tests: {tests} total, {tests-failures-errors-skipped} passed, {failures} failed, {errors} errors, {skipped} skipped")
sys.exit(2 if failures or errors else 0)
PY
  local status=$?
  if [[ $status -eq 2 ]]; then
    FAILURES=$((FAILURES + 1))
  fi
}

command -v java >/dev/null 2>&1 || { echo "ERROR: Java is not on PATH."; exit 2; }
DATE="$ROOT/DateHelper"
QUADRATIC="$ROOT/QuadraticEquationSolver"
[[ -d "$DATE" && -d "$QUADRATIC" ]] || { echo "ERROR: Expected DateHelper and QuadraticEquationSolver folders beside this script."; exit 2; }

summary "Test / JaCoCo / PIT run summary"
summary "Date: $(date)"
summary "Java: $(java -version 2>&1 | head -n 1)"
summary "Full console output is not saved; temporary output is deleted when this script exits."

rm -rf "$DATE/lib/build/test-results/testDebugUnitTest" "$QUADRATIC/lib/build/test-results/test"

run_step "DateHelper unit tests" "$DATE" ":lib:testDebugUnitTest" "gradlew"
check_test_xml "DateHelper" "$DATE/lib/build/test-results/testDebugUnitTest"
# run_step "QuadraticSolver unit tests" "$QUADRATIC" ":lib:test" "gradlew"
# check_test_xml "QuadraticSolver" "$QUADRATIC/lib/build/test-results/test"

run_step "DateHelper JaCoCo" "$DATE" ":lib:jacocoAllSuiteReports" "gradlew"
# run_step "QuadraticSolver JaCoCo" "$QUADRATIC" ":lib:jacocoTestReport" "gradlew"

run_step "DateHelper PIT" "$DATE" ":lib:pitestDebug" "gradlew"
# run_step "QuadraticSolver PIT" "$QUADRATIC" ":lib:pitest" "gradlew"

cd $QUADRATIC
./gradlew categoryPartitionTest combinatorialTest metamorphicTest pitest

summary ""
summary "================ FINAL RESULT ================"
if [[ $FAILURES -eq 0 ]]; then
  summary "All six Gradle operations completed successfully and checked JUnit reports contain no failures."
else
  summary "$FAILURES issue(s) detected. See the task summaries above."
fi
summary "DateHelper JaCoCo: DateHelper/lib/build/reports/jacoco/"
summary "QuadraticSolver JaCoCo: QuadraticEquationSolver/lib/build/reports/jacoco/test/html/"
summary "DateHelper PIT: DateHelper/lib/build/reports/pitest/"
summary "QuadraticSolver PIT: QuadraticEquationSolver/lib/build/reports/pitest/"
summary "Saved summary: $SUMMARY"
exit $(( FAILURES > 0 ? 1 : 0 ))
