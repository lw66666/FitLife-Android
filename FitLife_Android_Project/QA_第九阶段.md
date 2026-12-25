# FitLife v1.8.0 — 第九阶段构建准备与质量检查

## 本阶段完成
- 增加 FitLife 绿色 Android 启动图标。
- 更新 AndroidManifest：明确通知权限、禁用系统云备份、开启硬件加速、关闭明文网络流量。
- 加固 WebView：禁止 file URL 跨源访问、禁止混合内容、启用 Safe Browsing（Android 8.0+）；HTTP/HTTPS 链接交给系统浏览器，不在带 JS Bridge 的 WebView 内打开。
- 文件选择器改为 Storage Access Framework 的 `ACTION_OPEN_DOCUMENT`，按 WebView 声明的 accept type 选择文件。
- 版本更新为 1.8.0 / versionCode 9。
- 增加 Windows / Linux APK 构建辅助脚本。

## 自动检查结果
- HTML 内嵌 JavaScript：使用 Node.js `--check` 进行语法检查。
- Android 编译：当前执行环境未发现 Android SDK（ANDROID_HOME/ANDROID_SDK_ROOT、adb、aapt、sdkmanager 均缺失），也没有 Gradle 或 Gradle Wrapper，因此不能在此环境实际构建 APK。
- 真机功能：未连接 Android 设备，尚未进行安装、通知、文件读写、旋转屏幕或重启测试。

## APK 构建环境要求
- Android Studio 稳定版
- JDK 17 或 21
- Android SDK Platform 35
- Android Gradle Plugin 8.7.3（项目已配置）
- Gradle 8.9 或兼容版本

## 构建方式
1. 在 Android Studio 中打开项目目录 `FitLife_Android_Project`。
2. 安装 SDK Platform 35，完成 Gradle Sync。
3. 点击 Build → Build Bundle(s) / APK(s) → Build APK(s)。
4. 或在配置好环境变量后运行 `./build-apk.sh`（Linux/macOS）或 `build-apk.bat`（Windows）。
5. Debug APK 预期输出到 `app/build/outputs/apk/debug/app-debug.apk`。

## 真机验收清单
- [ ] 首次安装后能正常启动，显示 FitLife 图标和绿色界面。
- [ ] 关闭并重新打开 App，饮食、训练、体重、腰围等数据仍存在。
- [ ] 导出 JSON 到手机文件目录，再导入恢复，数据一致。
- [ ] 选择身体照片，能正常预览并在重启后显示。
- [ ] Android 13+ 授予通知权限后，饮食和训练提醒能收到通知。
- [ ] 拒绝通知权限时，App 仍可正常使用。
- [ ] 屏幕旋转后页面状态不异常。
- [ ] 训练计时器、逐组重量/次数记录和训练摘要正常。
- [ ] 在无网络环境下核心功能仍可使用。

## 已知限制
- 项目当前不包含 Gradle Wrapper；首次构建需要 Android Studio 或本机安装兼容 Gradle。
- 定时提醒使用非精确重复闹钟，系统省电策略可能延迟。
- WebView localStorage 与照片数据仍需用户定期导出 JSON；卸载/清除应用数据会丢失本地记录。
- 本次不是签名发布版 APK；正式发布还需配置 release signing、隐私政策和完整设备测试。
