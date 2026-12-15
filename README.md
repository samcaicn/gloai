# tuptup 端侧话术助手（mobile 分支）

手机端门店话术工具，**纯端侧、无 PC 后端**：

```
设置店铺/产品 → Jev 决策(手机GPU秒选话术策略) → 文本API生成话术 → 端侧TTS播讲 → 音色可选/录音克隆
```

## 一、架构（v2 端侧版）

| 环节 | 实现方式 | 是否需要网络 |
|---|---|---|
| 店铺/产品/音色数据 | IndexedDB 存本机 | 否 |
| 时间/地点/天气 | 本机时钟 + Open-Meteo（城市→经纬度→天气） | 天气需联网 |
| 热点 | 百度/抖音/微博热榜多源（Capacitor Http 绕过 CORS） | 需联网，失败降级 |
| **决策（Jev-like）** | **手机 GPU WebGPU 跑 OpenJev/Verdict-151M**，从候选话术策略秒选；未下载时用规则降级 | 首次下模型约60MB，之后离线 |
| **文本话术生成** | **OpenAI 兼容 API**（你填 base_url/key/model） | 需联网；未配置时本地模板兜底 |
| TTS 播讲 | 系统 speechSynthesis（零下载）或 Kokoro-82M WebGPU | 系统语音离线 |
| 专属音色 | 端侧录音 → 提取音高/响度特征 → 参数复现 | 否 |

**设计要点**：这是 Jev 的"快慢分工"——判/选交给端侧小决策模型（毫秒级），写交给文本 API。官方 TypeSafe Jev 闭源无权重，所以用开源复刻 `heman10x/rlcd-modernbert-151m`（Verdict，Apache-2.0，ONNX，单次前向 <35ms，带校准概率）。

## 二、快速开始

### 手机浏览器（PWA，最简单）
```
任意静态服务器托管 web/ 目录，手机同网访问；浏览器菜单"添加到主屏幕"
```
开发调试可用：`npx serve web -l 8020`，然后手机访问 `http://<电脑IP>:8020`。

### 打包成安卓/iOS App（Capacitor，需构建环境）
本机无 Java/Android SDK/Xcode，无法直接产出 APK/IPA。在有构建环境的机器上：
```bash
cd mobile
npm install
npx cap add android        # 或 npx cap add ios
npx cap sync
npx cap open android        # Android Studio 里打包
```
- 应用内无需填服务器地址（端侧应用）。
- 已启用 CapacitorHttp 插件，用于热榜跨域请求。
- iOS WKWebView（Safari 18+）与 Android WebView（Chrome 131+）支持 WebGPU。

## 三、使用流程

1. **店铺页**：填名称、地点、特色、天气城市 → 保存（存本机）。
2. **产品页**：加多个产品，每个填介绍要点（每行一条）。
3. **设置页**：
   - 文本 API：填你的 OpenAI 兼容端点（base_url 如 `https://xxx/v1`、API Key、模型名如 `qwen-flash`/`deepseek-chat`）。点"测试连接"验证。**不填也能用**（本地模板话术）。
   - Jev 决策：默认开启，首次生成时下载约 60MB 模型到浏览器缓存；可关闭退回规则决策。
   - 播讲引擎：系统语音（零下载）或 Kokoro-82M（约150MB，音色更自然）。
4. **话术页**：输入场景 → 生成 → Jev 先选策略 → API 生成话术 → 逐句/连续播讲。
5. **音色页**：选系统/预设音色；或录音 + 授权 → 端侧提取音高特征生成"专属音色"。

## 四、模型与资源

| 资源 | 地址 / 说明 |
|---|---|
| Jev 决策模型 | `heman10x/rlcd-modernbert-151m`（HuggingFace，Apache-2.0，model.onnx + tokenizer.json） |
| Kokoro TTS | `onnx-community/Kokoro-82M-v1.0-ONNX`（可选，中文音色 zf_/zm_ 系列） |
| 运行时库 | onnxruntime-web、kokoro-js，从 CDN 动态加载（可改本地 vendor） |
| 天气 | Open-Meteo 免费 API（无需 Key） |

> 首次使用 Jev/Kokoro 需联网下载模型到浏览器缓存（Cache Storage），之后离线可用。微信内置浏览器无 WebGPU，会自动降级为规则决策 + 系统语音。

## 五、目录结构

```
mobile/
  web/
    index.html / style.css / app.js        主界面
    js/store.js          IndexedDB 存储
    js/context.js        时间/天气/热点聚合
    js/jev.js            Jev 决策封装（含策略集 + 规则降级）
    js/api_llm.js        文本 API 客户端（OpenAI 兼容）
    js/tts.js            端侧 TTS + 录音音色提取
    workers/jev.worker.js   Jev ONNX/WebGPU 推理（Worker）
    workers/tts.worker.js   Kokoro 推理（Worker）
    manifest.json / sw.js / icon.svg   PWA
  capacitor.config.json / package.json    App 壳配置
  README.md
```

## 六、与旧版（PC 后端）的区别

v1 版本依赖 PC 上的 Flask 后端（8020）+ TTS 服务（8091）。v2 已彻底移除后端：
- 话术生成：从"PC 后端转调 AI"改为"手机直连 OpenAI 兼容 API"。
- TTS：从"PC 8091 服务"改为"手机端侧 speechSynthesis / Kokoro"。
- 决策：新增端侧 Jev-like 模型（手机 GPU）。
- 数据：从"PC 上 config.json"改为"手机 IndexedDB"。

## 七、已知限制

- 官方 Jev 闭源，端侧用的是开源复刻（接口形态一致，非官方权重）。
- 文本 API 需要你自己的 Key；不填则用本地模板话术（上下文仍真实注入）。
- Web 版录制的"专属音色"是端侧音高/响度特征复现，不是神经网络声音克隆；原生 APK 已接入 Fish Audio 真实声音复刻。
- 热点依赖公开接口，可能被目标站拦截，届时自动降级。

## 八、Android 原生 APK 与直播间评论采集

`app-android/` 是 Compose 原生工程，CI（GitHub `samcaicn/gloai` speech-apk 分支）构建签名 APK，
本地反编译产物与源码推在工蜂 `git@git.code.tencent.com:AImarketing/aizhibo.git`。
GitHub 只做 CI/升级，工蜂是源码主仓。

底部导航：**首页 / 直播 / 评论 / 数据 / 设置**。

### 评论采集能力（复刻自反编译分析）

反编译 `com.vboke.app` 与 `huituixia.zblm` 得到的真实链路是
**WebView DOM 注入采集**（非平台官方 API）：服务端下发关键词规则 → WebView 加载用户已登录的
直播间页面 → `evalJS("pinglun()")` 抓评论 DOM → 关键词命中后 `reply_keywords_text()` 自动回复，
实时通道走 `wss://<server>/wss`（khinit 握手 + 25s 心跳）。详见 `reverse/reports/ANALYSIS.md`。

本地实现（`app-android/.../live/LiveCommentClient.kt` + `ui/CommentPage.kt`）提供通用能力，
不内置任何平台私有协议或凭据：

- 在「评论」tab 填入**你自己已登录**的直播间 URL 和评论节点 CSS 选择器（如
  `[class*=comment], [class*=danmu]`），点「加载并采集」；
- 脚本定时扫描评论 DOM，去重后回流到评论流；
- 在「自动回复规则」添加 `关键词 → 回复`，命中后自动填入直播间输入框并发送（2 秒节流）；
- 也可通过 `connectWebSocket(server, aid, mid, platform)` 接自己的实时评论推送服务。

> 注意：采集依赖页面 DOM 结构，平台改版后需调整 CSS 选择器；请遵守目标平台服务条款，
> 仅用于你自己账号/自有直播间的自动化，不要用于未授权抓取。

### 声音复刻与评论联动（核心链路）

- 新版全部页面改为**暖白风**，首页收敛为「评论采集 / 声音复刻」两个核心入口。
- 设置 → 音色：填 **Fish Audio API Key**，录 10~15 秒清晰人声，照着文案读，点「生成专属音色」
  得到可复用的 `reference_id`（Voice ID）。`s2.1-pro-free` 可免费测试，生产用 `s2.1-pro`。
- 评论页打开「新评论用复刻音色播讲」，新评论会自动用你的专属声音读出；复刻失败自动降级系统 TTS，
  不会卡住播讲。关键词自动回复继续走页面输入框注入，2 秒节流。
- 「回流自检」按钮会注入一条测试评论，用来在不依赖平台账号的情况下验证
  JS Bridge → Kotlin → 评论流 → TTS 整条链路。
- 克隆他人声音必须取得本人授权。
