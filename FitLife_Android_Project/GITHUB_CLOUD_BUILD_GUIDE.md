# FitLife GitHub 云端编译指南（无需本机安装 Android Studio）

## 已准备好的自动编译配置
`.github/workflows/build-apk.yml` 使用 GitHub Actions：Ubuntu runner、JDK 17、Android SDK 35、Gradle 8.9。成功后会上传 `FitLife-debug-apk` 构建产物。

## 操作步骤
1. 登录 https://github.com/new 创建一个仓库，名称可填 `FitLife-Android`，建议选择 **Private**，不要勾选初始化 README、.gitignore 或 License。
2. 创建仓库后，在仓库页面选择 **Add file → Upload files**。
3. 解压本项目 ZIP，将解压后的项目内所有文件和文件夹上传到仓库根目录。注意要上传 `.github` 隐藏文件夹；若网页文件选择器不方便上传整个目录，建议使用 GitHub Desktop（不需要 Android Studio）或在网页端逐个创建 workflow 文件。
4. 点击 **Commit changes** 保存上传。
5. 打开仓库顶部 **Actions** 标签页，选择 **Build FitLife APK** 工作流；如果首次出现启用提示，点击 **I understand my workflows, go ahead and enable them**。
6. 点击 **Run workflow → Run workflow**。也可以直接 push 到 `main` 分支自动触发。
7. 等待任务完成。绿色勾表示编译成功；进入该次运行页面，在底部 **Artifacts** 下载 `FitLife-debug-apk`。
8. 解压下载文件，得到 `app-debug.apk`，传到 Android 手机安装。

## 安全和注意事项
- 仓库建议保持 Private。源码上传到 GitHub 代表你将项目文件存放在 GitHub 账户中。
- 不要上传个人健身照片、备份 JSON、账号密码、密钥或其他私人数据；本项目源码包不需要这些信息。
- GitHub Actions 免费额度和可用性受账户/仓库类型及 GitHub 当时政策限制；如遇额度或权限提示，以 GitHub 页面为准。
- Debug APK 仅用于个人测试，不是 Play 商店发布签名包。
- 当前 workflow 只负责云端编译，不代表 APK 已经编译成功；只有 Actions 运行绿色成功后才可下载 APK。
