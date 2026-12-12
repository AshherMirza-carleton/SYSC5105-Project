$ErrorActionPreference = "Continue"
$Root = $PSScriptRoot
$SummaryFile = if ($env:SUMMARY_FILE) { $env:SUMMARY_FILE } else { Join-Path $Root "test-pit-summary.txt" }
$TempRoot = Join-Path ([System.IO.Path]::GetTempPath()) ("datehelper-pit-" + [guid]::NewGuid())
New-Item -ItemType Directory -Force -Path $TempRoot | Out-Null
$script:Failures = 0
"" | Set-Content -Encoding UTF8 $SummaryFile

function Add-Summary([string]$Text) {
    $Text | Tee-Object -FilePath $SummaryFile -Append
}

function Invoke-GradleStep([string]$Label, [string]$Project, [string]$Task) {
    Add-Summary ""
    Add-Summary "[$Label] $Task"
    $Wrapper = Join-Path $Project "gradlew.bat"
    if (-not (Test-Path $Wrapper)) {
        Add-Summary "  RESULT: FAILED - missing $Wrapper"
        $script:Failures++
        return
    }

    $Capture = Join-Path $TempRoot "$($Label -replace '[^a-zA-Z0-9_-]','_').out"
    Push-Location $Project
    try {
        & $Wrapper --no-configuration-cache --console=plain $Task *> $Capture
        $ExitCode = $LASTEXITCODE
    } finally { Pop-Location }

    $KeyLines = Get-Content $Capture | Where-Object {
        $_ -match '(^> Task |BUILD (SUCCESSFUL|FAILED)|PIT >> (INFO|SEVERE|WARNING)|Generated .* mutations|Mutation score|Line coverage|Coverage|Killed|Survived|No coverage|TIMED_OUT|NO_COVERAGE|RUN_ERROR|failed|FAILED|Exception|What went wrong:)'
    } | Select-Object -Last 12
    foreach ($Line in $KeyLines) { Add-Summary "  $Line" }

    if ($ExitCode -eq 0) {
        Add-Summary "  RESULT: SUCCESS"
    } else {
        Add-Summary "  RESULT: FAILED (Gradle exit code $ExitCode)"
        $Cause = Get-Content $Capture | Where-Object {
            $_ -match '(^\* What went wrong:|^> .*|^Caused by:|^Execution failed for task|^BUILD FAILED)'
        } | Select-Object -Last 5
        foreach ($Line in $Cause) { Add-Summary "  $Line" }
        $script:Failures++
    }
}

function Test-JUnitXml([string]$Label, [string]$Folder) {
    $Files = Get-ChildItem -Path $Folder -Filter "TEST-*.xml" -File -ErrorAction SilentlyContinue
    if (-not $Files) {
        Add-Summary "  $Label test counts: no JUnit XML reports found"
        return
    }
    $Tests = 0; $Failed = 0; $Errors = 0; $Skipped = 0
    foreach ($File in $Files) {
        try {
            [xml]$Doc = Get-Content $File.FullName -Raw
            foreach ($Case in $Doc.SelectNodes("//testcase")) {
                $Tests++
                $Failed += $Case.SelectNodes("./failure").Count
                $Errors += $Case.SelectNodes("./error").Count
                $Skipped += $Case.SelectNodes("./skipped").Count
            }
        } catch { Add-Summary "  WARNING: Could not parse $($File.Name)" }
    }
    $Passed = $Tests - $Failed - $Errors - $Skipped
    Add-Summary "  ${Label} tests: $Tests total, $Passed passed, $Failed failed, $Errors errors, $Skipped skipped"
    if ($Failed -gt 0 -or $Errors -gt 0) { $script:Failures++ }
}

try {
    $Java = Get-Command java -ErrorAction SilentlyContinue
    if (-not $Java) { throw "Java is not on PATH. Install JDK 21+." }
    $Date = Join-Path $Root "DateHelper"
    $Quadratic = Join-Path $Root "QuadraticEquationSolver"
    if (-not (Test-Path $Date) -or -not (Test-Path $Quadratic)) {
        throw "Expected DateHelper and QuadraticEquationSolver folders beside this script."
    }

    Add-Summary "Test / JaCoCo / PIT run summary"
    Add-Summary "Date: $(Get-Date -Format 'yyyy-MM-dd HH:mm:ss')"
    Add-Summary "Java: $((& java -version 2>&1 | Select-Object -First 1))"
    Add-Summary "Full console output is not saved; temporary output is deleted when this script exits."

    Remove-Item -Recurse -Force (Join-Path $Date "lib\build\test-results\testDebugUnitTest") -ErrorAction SilentlyContinue
    Remove-Item -Recurse -Force (Join-Path $Quadratic "lib\build\test-results\test") -ErrorAction SilentlyContinue

    Invoke-GradleStep "DateHelper unit tests" $Date ":lib:testDebugUnitTest"
    Test-JUnitXml "DateHelper" (Join-Path $Date "lib\build\test-results\testDebugUnitTest")
    Invoke-GradleStep "QuadraticSolver unit tests" $Quadratic ":lib:test"
    Test-JUnitXml "QuadraticSolver" (Join-Path $Quadratic "lib\build\test-results\test")

    Invoke-GradleStep "DateHelper JaCoCo" $Date ":lib:jacocoAllSuiteReports"
    Invoke-GradleStep "QuadraticSolver JaCoCo" $Quadratic ":lib:jacocoTestReport"
    Invoke-GradleStep "DateHelper PIT" $Date ":lib:pitestDebug"
    Invoke-GradleStep "QuadraticSolver PIT" $Quadratic ":lib:pitest"

    Add-Summary ""
    Add-Summary "================ FINAL RESULT ================"
    if ($script:Failures -eq 0) {
        Add-Summary "All six Gradle operations completed successfully and checked JUnit reports contain no failures."
    } else {
        Add-Summary "$($script:Failures) issue(s) detected. See the task summaries above."
    }
    Add-Summary "DateHelper JaCoCo: DateHelper/lib/build/reports/jacoco/"
    Add-Summary "QuadraticSolver JaCoCo: QuadraticEquationSolver/lib/build/reports/jacoco/test/html/"
    Add-Summary "DateHelper PIT: DateHelper/lib/build/reports/pitest/"
    Add-Summary "QuadraticSolver PIT: QuadraticEquationSolver/lib/build/reports/pitest/"
    Add-Summary "Saved summary: $SummaryFile"
}
finally {
    if (Test-Path $TempRoot) { Remove-Item -Recurse -Force $TempRoot }
}
if ($script:Failures -gt 0) { exit 1 }
