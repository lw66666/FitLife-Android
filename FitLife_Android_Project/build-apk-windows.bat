@echo off
setlocal EnableExtensions
cd /d "%~dp0"

echo ==========================================
echo FitLife v1.8.0 - Windows APK Builder
echo ==========================================

set "GRADLE_VERSION=8.9"
set "TOOLS_DIR=%CD%\.tools"
set "GRADLE_HOME=%TOOLS_DIR%\gradle-%GRADLE_VERSION%"

REM Locate Android Studio's bundled JBR if JAVA_HOME is not configured.
if not defined JAVA_HOME (
  if exist "%ProgramFiles%\Android\Android Studio\jbr\bin\java.exe" set "JAVA_HOME=%ProgramFiles%\Android\Android Studio\jbr"
  if not defined JAVA_HOME if exist "%LOCALAPPDATA%\Programs\Android Studio\jbr\bin\java.exe" set "JAVA_HOME=%LOCALAPPDATA%\Programs\Android Studio\jbr"
)
if defined JAVA_HOME set "PATH=%JAVA_HOME%\bin;%PATH%"
where java >nul 2>nul
if errorlevel 1 (
  echo ERROR: Java runtime not found.
  echo Install Android Studio first, then run this script again.
  pause
  exit /b 1
)

REM Locate the default Android SDK installed by Android Studio.
if not defined ANDROID_HOME (
  if defined ANDROID_SDK_ROOT set "ANDROID_HOME=%ANDROID_SDK_ROOT%"
)
if not defined ANDROID_HOME if exist "%LOCALAPPDATA%\Android\Sdk\platforms\android-35" set "ANDROID_HOME=%LOCALAPPDATA%\Android\Sdk"
if not defined ANDROID_HOME (
  echo ERROR: Android SDK not found.
  echo In Android Studio, open Tools ^> SDK Manager and install Android SDK Platform 35.
  pause
  exit /b 2
)
set "ANDROID_SDK_ROOT=%ANDROID_HOME%"
if not exist "%ANDROID_HOME%\platforms\android-35" (
  echo ERROR: Android SDK Platform 35 is missing.
  echo Open Android Studio ^> Tools ^> SDK Manager ^> SDK Platforms and install Android 15 / API 35.
  pause
  exit /b 3
)

REM Download the matching Gradle distribution locally when needed.
if not exist "%GRADLE_HOME%\bin\gradle.bat" (
  if not exist "%TOOLS_DIR%" mkdir "%TOOLS_DIR%"
  echo Downloading Gradle %GRADLE_VERSION% from the official Gradle distribution server...
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ProgressPreference='SilentlyContinue'; Invoke-WebRequest 'https://services.gradle.org/distributions/gradle-%GRADLE_VERSION%-bin.zip' -OutFile '%TOOLS_DIR%\gradle-%GRADLE_VERSION%-bin.zip'; Expand-Archive -LiteralPath '%TOOLS_DIR%\gradle-%GRADLE_VERSION%-bin.zip' -DestinationPath '%TOOLS_DIR%' -Force"
  if errorlevel 1 (
    echo ERROR: Gradle download or extraction failed. Check your network and try again.
    pause
    exit /b 4
  )
)

echo.
echo Java:
java -version
echo.
echo Android SDK: %ANDROID_HOME%
echo Gradle:
"%GRADLE_HOME%\bin\gradle.bat" --version

echo.
echo Building FitLife Debug APK. First build may take several minutes...
"%GRADLE_HOME%\bin\gradle.bat" --no-daemon clean assembleDebug
if errorlevel 1 (
  echo.
  echo BUILD FAILED. Copy the error output and send it to ChatGPT for diagnosis.
  pause
  exit /b 5
)

echo.
echo BUILD SUCCESS!
echo APK: %CD%\app\build\outputs\apk\debug\app-debug.apk
echo Copy this APK to your Android phone and install it.
pause
