@echo off
setlocal
cd /d "%~dp0"
where java >nul 2>nul || (echo ERROR: Install JDK 17 or 21.& exit /b 1)
where gradle >nul 2>nul || (echo ERROR: Install Gradle 8.9+ or open this project in Android Studio. Gradle Wrapper is not included.& exit /b 2)
if "%ANDROID_HOME%%ANDROID_SDK_ROOT%"=="" (echo ERROR: Install Android SDK Platform 35 and set ANDROID_HOME.& exit /b 3)
gradle --no-daemon assembleDebug
if errorlevel 1 exit /b %errorlevel%
echo APK output: app\build\outputs\apk\debug\app-debug.apk
