#!/usr/bin/env bash
set -euo pipefail
PROJECT_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
SDK_ROOT="${ANDROID_SDK_ROOT:-$HOME/Android/Sdk}"
REV=15859902
BUILD_TOOLS=36.0.0
TMP="$(mktemp -d)"
trap 'rm -rf "$TMP"' EXIT
fail(){ echo "ERROR: $*" >&2; exit 1; }

command -v java >/dev/null 2>&1 || fail "Install JDK 21+ and ensure java is on PATH."
JV="$(java -version 2>&1 | awk -F '"' '/version/ {print $2; exit}')"
JM="${JV%%.*}"; [[ "$JM" == "1" ]] && JM="$(echo "$JV" | cut -d. -f2)"
[[ "$JM" =~ ^[0-9]+$ ]] && (( JM >= 21 )) || fail "JDK 21+ required; detected $JV."

case "$(uname -s)" in
 Darwin)
   if [[ "$(uname -m)" == "arm64" ]]; then
     ZIP="commandlinetools-mac_arm64-${REV}_latest.zip"
     SHA="835b62a26162b229b441d1f6d4680383815a270809eb33522c0d480fa5002c4e"
   else
     ZIP="commandlinetools-mac_x86_64-${REV}_latest.zip"
     SHA="c5a6378ab5cf7e0d5701921405115befff13e9ff7417fb588389338f8bd050f3"
   fi ;;
 Linux)
   ZIP="commandlinetools-linux-${REV}_latest.zip"
   SHA="4e4c464f145a7512b57d088ac6c278c03c9eea610886b35a5e0804e74eedf583" ;;
 *) fail "Unsupported OS. On Windows, run setup-android-sdk.ps1." ;;
esac

mkdir -p "$SDK_ROOT/cmdline-tools"
echo "Downloading Android command-line tools..."
curl -fL "https://dl.google.com/android/repository/$ZIP" -o "$TMP/tools.zip"
if command -v shasum >/dev/null 2>&1; then ACTUAL="$(shasum -a 256 "$TMP/tools.zip" | awk '{print $1}')"
else ACTUAL="$(sha256sum "$TMP/tools.zip" | awk '{print $1}')"; fi
[[ "$ACTUAL" == "$SHA" ]] || fail "SHA-256 verification failed."

mkdir "$TMP/unpack"
unzip -q "$TMP/tools.zip" -d "$TMP/unpack"
rm -rf "$SDK_ROOT/cmdline-tools/latest"
mkdir -p "$SDK_ROOT/cmdline-tools/latest"
cp -R "$TMP/unpack/cmdline-tools/." "$SDK_ROOT/cmdline-tools/latest/"
SDKMANAGER="$SDK_ROOT/cmdline-tools/latest/bin/sdkmanager"
[[ -x "$SDKMANAGER" ]] || fail "sdkmanager missing after extraction."

echo "Accepting SDK licences..."
yes | "$SDKMANAGER" --sdk_root="$SDK_ROOT" --licenses >/dev/null || true
echo "Installing Android API 36 and Build Tools 36.0.0..."
"$SDKMANAGER" --sdk_root="$SDK_ROOT" "platforms;android-36" "build-tools;$BUILD_TOOLS" "platform-tools"
printf 'sdk.dir=%s\n' "$SDK_ROOT" > "$PROJECT_ROOT/local.properties"
echo "Setup complete. Run: ./gradlew :lib:testDebugUnitTest"
echo "Do not commit local.properties."
