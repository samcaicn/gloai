# PDF Edit (Android)

一个离线、无广告、无账号的 Android PDF 编辑器。基于开源项目
[shardulvs/pdfinspector-android](https://github.com/shardulvs/pdfinspector-android)（MIT）构建。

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

## GitHub CI

`.github/workflows/android.yml` 配置如下：

- push / PR 到 `master` 或 `main`：自动构建 debug APK，并上传为 Actions artifact（`pdfedit-debug-apk`）。
- 推送 `v*` 标签（如 `v1.0.0`）：构建 APK 并自动发布到 GitHub Releases。

工作流使用 JDK 17 + Android SDK + Gradle wrapper，无需本地安装 Android 环境。

## 目录结构

```
app/src/main/java/SVS/pdfinspector/
├── engine/            # 内容流解析、几何、删除/编辑
├── ui/                # 画布、元素树、工具栏、主题
├── PdfDocumentViewModel.kt
└── MainActivity.kt
```

## 许可

MIT，见 [LICENSE](LICENSE)。上游版权归 shardulvs 所有。
