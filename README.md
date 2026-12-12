# PDF Edit (Android)

一个本地处理、无广告的 Android PDF 编辑器，可选接入在线文档分享。基于开源项目
[shardulvs/pdfinspector-android](https://github.com/shardulvs/pdfinspector-android)（MIT）构建。

PDF 的打开、查看、点选、编辑、删除全部在本机完成，不上传；仅当你主动使用「在线分享」时才会上传文档。

## 一期范围（当前）

核心能力是 **打开 PDF → 点选元素 → 删除元素**：

- **打开 PDF**：通过系统文件选择器（SAF）打开，不申请存储权限；也支持从其他 App 分享/打开 PDF。
- **元素解析**：把每一页的内容流解析成可导航的元素树（文本、矢量路径、图片，按 PDF 绘制顺序分组），
  类似浏览器的 DevTools。
- **点选元素**：在页面上点击元素，或在元素树中点击条目，两侧双向高亮联动；支持缩放、平移、
  适宽/适高、全屏。
- **删除元素（surgical delete）**：只重写被选中元素对应的那一小段内容流，页面其余部分保持不变。
- **另存副本**：通过系统文件选择器另存为新文件，原文件永不被修改。

编辑能力（移动/缩放/改色/改字、字体回退、撤销重做、导入字体等）来自上游，**已保留**，继续可用。

## 在线分享（可选）

接入 [ppt.tuptup.top](https://ppt.tuptup.top) 文档分享站（页面与 SSO 登录 SDK 来自
`tupai/pdf_share`）：

- **在线分享入口**：空状态页或工具栏进入内嵌浏览器（WebView），直接上传/查看 PDF、PPT，
  登录走站点自带的统一账号（sso.js），App 不单独做登录页。
- **分享此文档**：打开 PDF 后点工具栏分享按钮，App 把当前（含编辑）的 PDF 上传并生成
  8 位短码链接，可一键复制。上传链路：`/api/token` 签发凭证 → 七牛直传 → `/api/share` 注册短码。

## 二期规划

- 中文字体/OCR 相关编辑增强
- 更多元素批量操作
- 主题与界面细节打磨

## 技术栈

| 项 | 版本 |
| --- | --- |
| Kotlin | 2.0.21 |
| Jetpack Compose | BOM 2024.10.01 / Material 3 |
| AGP | 8.12.3 |
| Gradle wrapper | 8.13 |
| PDF 解析与编辑 | `com.tom-roush:pdfbox-android:2.0.27.0` |
| 页面渲染 | Android `PdfRenderer`（pdfium），pdfbox 兜底 |
| compileSdk / minSdk / targetSdk | 35 / 26 / 35 |
| JDK | 17 |

## 构建

```bash
git clone <your-repo-url>.git
cd pdfedit
JAVA_HOME=/path/to/jdk-17 ./gradlew assembleDebug
```

产物：`app/build/outputs/apk/debug/app-debug.apk`

## GitHub CI 与自动热更新

`.github/workflows/android.yml`：push 到 `pdfedit-apk` 分支（或手动触发）后，CI 用固定 keystore 签名构建 arm64 release APK，`versionCode = 100 + run_number`，然后：

1. 上传 Actions artifact（`pdfedit-apk-<versionCode>`）。
2. 发布/更新公开 GitHub Release，tag 为 `pdfedit-v<versionCode>`，附带 `pdfedit-arm64.apk`。

**App 内自动更新**：在「关于我们 → 检查更新」中匿名查询上述 Release feed（无需登录），发现更高 `versionCode` 即提示下载并拉起系统安装器。因所有构建使用同一签名，覆盖安装不会丢失数据。

工作流使用 JDK 17 + Android SDK + Gradle wrapper，无需本地安装 Android 环境；需要 4 个仓库 secrets（复用同仓其它 APK 通道的签名 key）：
`SIGNING_KEY` / `SIGNING_KEY_ALIAS` / `SIGNING_KEY_PASSWORD` / `SIGNING_STORE_PASSWORD`。

## 目录结构

```
app/src/main/java/SVS/pdfinspector/
├── engine/            # 内容流解析、几何、删除/编辑
├── ui/                # 画布、元素树、工具栏、主题、关于/更新弹窗
├── update/            # 自动更新：Release 查询、下载、覆盖安装
├── PdfDocumentViewModel.kt
└── MainActivity.kt
```

## 许可

MIT，见 [LICENSE](LICENSE)。上游版权归 shardulvs 所有。
