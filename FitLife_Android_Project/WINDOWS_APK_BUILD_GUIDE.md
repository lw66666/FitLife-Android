# FitLife v1.8.0 — Windows 安装与 APK 构建指南

你目前使用 Windows 电脑，尚未安装 Android Studio。按以下顺序操作即可；不需要单独安装 Java 或 Gradle，Android Studio 自带 Java 运行环境，构建脚本会在首次运行时下载 Gradle 8.9。

## 1. 安装 Android Studio

1. 打开 Google 官方下载页：https://developer.android.com/studio
2. 下载 Windows 64-bit 的 EXE 安装程序。
3. 双击安装，建议保留默认安装选项。
4. 第一次启动时选择 Standard（标准）安装，并允许下载 Android SDK 组件。

建议电脑至少有 8GB RAM 和 8GB 可用空间；如果还要运行模拟器，建议 16GB RAM 和更多磁盘空间。

## 2. 安装 Android SDK Platform 35

1. 打开 Android Studio。
2. 进入 Tools > SDK Manager。
3. 在 SDK Platforms 中勾选 Android 15 / API Level 35。
4. 在 SDK Tools 中确认 Android SDK Build-Tools、Platform-Tools 已安装。
5. 点击 Apply / OK，等待下载完成。

本项目 compileSdk / targetSdk 均为 35。Android 官方 SDK Manager 说明：https://developer.android.com/studio/intro/update

## 3. 解压 FitLife 项目

1. 将 `FitLife_Android_Project_v1.8.zip` 解压到一个普通目录，例如 `C:\Users\你的用户名\AndroidProjects\`。
2. 确认解压后能看到 `settings.gradle`、`build.gradle`、`app` 文件夹和 `build-apk-windows.bat`。
3. 不要只打开 ZIP 文件；必须先完整解压。

## 4. 在 Android Studio 打开项目

1. Android Studio 欢迎页点击 Open。
2. 选择解压后的 `FitLife_Android_Project` 文件夹（里面直接有 `settings.gradle` 的那一层）。
3. 等待 Gradle/插件和依赖同步完成。
4. 如果提示安装缺少的 SDK 组件，选择 Install。
5. 如果提示 Gradle JVM，选择 Android Studio 自带的 JBR / Embedded JDK（建议 JDK 17）。

项目使用 Android Gradle Plugin 8.7.3，对应 Gradle 8.9。官方兼容表：https://developer.android.com/build/releases/about-agp

## 5. 一键构建 APK（推荐）

关闭 Android Studio 的构建任务后，在 Windows 文件资源管理器中：
1. 打开解压后的 `FitLife_Android_Project` 文件夹。
2. 双击 `build-apk-windows.bat`。
3. 首次运行会从 Gradle 官方服务器下载 Gradle 8.9，之后会自动执行 `clean assembleDebug`。
4. 构建成功后，APK 位于：

`app\build\outputs\apk\debug\app-debug.apk`

如果 Windows SmartScreen 提示，请确认文件来自本项目目录后再决定是否运行。脚本内容是明文，可先用记事本检查。

## 6. 安装到 Android 手机

1. 用 USB 数据线、微信文件传输或云盘把 `app-debug.apk` 传到手机。
2. 在手机文件管理器中点击 APK。
3. 按系统提示允许该来源安装应用，然后安装 FitLife。
4. 第一次启动时，按需允许通知权限。
5. 先录入一条测试体重和一条训练记录，关闭 App 后重新打开，确认数据仍在。

## 7. 首轮验收清单

- [ ] App 能正常启动，图标和绿色界面正常。
- [ ] 饮食计划、训练计划、打卡日历、个人中心可打开。
- [ ] 逐组训练重量/次数能保存。
- [ ] 体重、腰围和饮水记录重启后仍存在。
- [ ] JSON 备份能导出，并可从系统文件选择器恢复。
- [ ] 身体照片能选择和显示。
- [ ] 通知权限允许后，饮食/训练提醒能收到。
- [ ] 关闭网络后，核心记录功能仍可用。

## 重要说明

- 当前交付是可构建的 Android Studio 项目源码，不是已经编译验证的 APK。
- 本构建脚本会联网下载 Gradle 8.9 和项目依赖；首次构建需要稳定网络。
- Debug APK 适合个人测试。若要公开发布，需要进一步配置正式签名、隐私政策、数据安全说明并完成多设备测试。
- 卸载应用或清除应用数据可能删除本机记录。更换手机前请先在 App 内导出 JSON 备份。
- Android 系统重启后闹钟提醒可能需要重新设置；本阶段尚未完成开机后提醒自动恢复。
