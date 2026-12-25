#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
echo "FitLife APK build preflight"
if ! command -v java >/dev/null 2>&1; then
  echo "ERROR: Java not found. Install JDK 17 or 21."; exit 1
fi
if ! command -v gradle >/dev/null 2>&1; then
  echo "ERROR: Gradle not found. Install Gradle 8.9+ or open this project in Android Studio."
  echo "This project currently does not include Gradle Wrapper files."
  exit 2
fi
if [[ -z "${ANDROID_HOME:-}${ANDROID_SDK_ROOT:-}" ]]; then
  echo "ERROR: ANDROID_HOME or ANDROID_SDK_ROOT is not set. Install Android SDK Platform 35."
  exit 3
fi
gradle --version
gradle --no-daemon assembleDebug
echo "APK output: app/build/outputs/apk/debug/app-debug.apk"
