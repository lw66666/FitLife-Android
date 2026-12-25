# FitLife Android 项目 v1.8.0

离线优先的个人减脂增肌管理 Android App 原型，采用 Android WebView + 本地 HTML/JavaScript。

## 项目配置
- Android Gradle Plugin：8.7.3
- Gradle：8.9
- compileSdk / targetSdk：35
- minSdk：23
- versionName：1.8.0
- versionCode：9

## 本阶段更新
- Windows APK 构建脚本：`build-apk-windows.bat`
- Windows 从零安装与构建说明：`WINDOWS_APK_BUILD_GUIDE.md`
- Android 绿色启动图标、WebView 安全设置、系统文件选择器优化。

## 构建
Windows 用户先安装 Android Studio 并通过 SDK Manager 安装 Android SDK Platform 35，然后双击 `build-apk-windows.bat`。脚本首次运行会下载 Gradle 8.9，并构建 Debug APK。

预期 APK 路径：`app/build/outputs/apk/debug/app-debug.apk`

当前交付为源码项目，尚未在本环境中编译 APK。真机验收请参照 `QA_第九阶段.md` 和 `WINDOWS_APK_BUILD_GUIDE.md`。
