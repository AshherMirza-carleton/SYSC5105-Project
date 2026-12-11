$ErrorActionPreference = "Stop"
$ProjectRoot = $PSScriptRoot
$SdkRoot = if ($env:ANDROID_SDK_ROOT) { $env:ANDROID_SDK_ROOT } else { Join-Path $HOME "Android\Sdk" }
$Rev = "15859902"
$ZipName = "commandlinetools-win-$($Rev)_latest.zip"
$ExpectedHash = "90ae805d20434428bffcb699c290860f19bb5f66a67e6b330067e3de801fb04a"
$Temp = Join-Path ([IO.Path]::GetTempPath()) ("datehelper-sdk-" + [guid]::NewGuid())
try {
    if (-not (Get-Command java -ErrorAction SilentlyContinue)) { throw "Install JDK 21+ and ensure java is on PATH." }
    $VersionText = (& java -version 2>&1 | Out-String)
    if ($VersionText -notmatch 'version "(\d+)') { throw "Could not detect Java version." }
    if ([int]$Matches[1] -lt 21) { throw "JDK 21+ required; detected Java $($Matches[1])." }

    New-Item -ItemType Directory -Force -Path (Join-Path $SdkRoot "cmdline-tools"), $Temp | Out-Null
    $Archive = Join-Path $Temp $ZipName
    Write-Host "Downloading Android command-line tools..."
    Invoke-WebRequest "https://dl.google.com/android/repository/$ZipName" -OutFile $Archive
    $ActualHash = (Get-FileHash -Algorithm SHA256 $Archive).Hash.ToLowerInvariant()
    if ($ActualHash -ne $ExpectedHash) { throw "SHA-256 verification failed." }

    $Unpack = Join-Path $Temp "unpacked"
    Expand-Archive $Archive $Unpack
    $Latest = Join-Path $SdkRoot "cmdline-tools\latest"
    if (Test-Path $Latest) { Remove-Item -Recurse -Force $Latest }
    New-Item -ItemType Directory -Force -Path $Latest | Out-Null
    Copy-Item (Join-Path $Unpack "cmdline-tools\*") $Latest -Recurse -Force
    $SdkManager = Join-Path $Latest "bin\sdkmanager.bat"
    if (-not (Test-Path $SdkManager)) { throw "sdkmanager.bat missing after extraction." }

    Write-Host "Accepting SDK licences..."
    1..30 | ForEach-Object { "y" } | & $SdkManager "--sdk_root=$SdkRoot" --licenses | Out-Null
    Write-Host "Installing Android API 36 and Build Tools 36.0.0..."
    & $SdkManager "--sdk_root=$SdkRoot" "platforms;android-36" "build-tools;36.0.0" "platform-tools"
    if ($LASTEXITCODE -ne 0) { throw "sdkmanager package installation failed." }

    "sdk.dir=$($SdkRoot -replace '\\','/')" | Set-Content -Encoding ASCII (Join-Path $ProjectRoot "local.properties")
    Write-Host "Setup complete. Run: .\gradlew.bat :lib:testDebugUnitTest"
    Write-Host "Do not commit local.properties."
}
finally { if (Test-Path $Temp) { Remove-Item -Recurse -Force $Temp } }
