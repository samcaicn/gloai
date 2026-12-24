# tuptup 原生安卓工程

Kotlin + Jetpack Compose。**当前主线是 soundlive「快直播」的原生复刻**（见下文），同时保留端侧 Jev 决策 / TTS 播讲能力。

## 快直播原生复刻版（当前主线）

App 入口 `MainActivity` → `SoundLiveApp`，后端走 `https://kuai-zhibo.pages.dev` 的 ealive 兼容层
（请求头 `token`，响应契约 `{code, msg, time, data}`）。

### 页面与路由（`ui/soundlive/SoundLiveApp.kt` 内 `route` 字符串）

| route | 页面 | 说明 |
| --- | --- | --- |
| 首页 Tab0 | `SlHomePage` | 快捷入口、算力余额、直播设置/兑换 |
| 话术 Tab1 | `SlScriptPage` | 话术池、改稿、单条试听 |
| 声音 Tab2 | `SlSoundHomePage` | 官方/克隆音色总览，真实 demo 试听 |
| 我的 Tab3 | `SlUserPage` | 账号、算力、功能入口 |
| `voice_clones` | `SlVoiceClonesPage` | 全部音色列表 + 试听条 + 编辑/删除 + 手动刷新 |
| `new_voice_clone` | `SlNewVoiceClonePage` | 上传或现场录音(8s) → 选方言 → 参考文本 → 克隆并自动试听 → 保存 |
| `clone_edit` | `SlCloneEditPage` | 改名 / 改参考文本（服务端按新文本重合成试听） |
| `talents` / `talent_create` / `talent_detail` | `SlTalent*Page` | 主播模型：绑定音色、提示词、分段话术增删改、FAQ、弹窗 |
| `settings` | `SlSettingsPage` | 语速/音调/音量、店铺资料、自动回复与自动重生成开关 |
| `recharge` / `score_records` / `computing_power` / `background_run` / `log_manager` / `feedback` / `about` / `developer` / `account` | — | 配套功能页 |

### 关键实现约定

- **试听**：`SlAudioBar`（`SoundLiveWidgets.kt`）播服务端 `demo_url`。**懒加载**——点击才创建
  `MediaPlayer`，列表滚动不会整屏并发缓冲；`autoPlay = true` 仅用于「克隆刚完成」场景。
- **音频数据契约**：`kzb_voices` / `kzb_clone_voices.demo_url` 为可公网访问的 wav/mp3；二进制存
  `kzb_uploads`，`/ealive/uploads/<id>.<ext>` 支持 Range 与 content-length。
- **克隆链路**：`previewCloneVoice`（DashScope 声音复刻 + 自动 TTS 合成试听）→ `saveCloneVoice`
  （首次按 `trial_token` 转正，之后按 `id` 更新）→ `deleteCloneVoice`。
- **话术字段**：`content_lines` 传数组（服务端 join 成 `\n`）；`faq/guide/popup` 以数组提交，
  回读统一用 `anyToListString()` 还原成「每行一条」（FAQ 行格式 `问题=答案`）。
- **录音上传**：`MicCapture.recordOnce(8000)` 取 16k/16bit 单声道 PCM → `SoundLiveApi.pcmToWav()`
  打包 WAV → `/api/common/upload`（≤700KB）。

## 端侧助手能力（保留）

### 架构（二开自 TIDY：Kotlin + ONNX Runtime + Room 分层）

```
app/src/main/java/com/tuptup/speech/
├── data/          Room 存储（店铺/产品/音色）+ SharedPreferences 配置
├── inference/
│   ├── BpeTokenizer.kt    HuggingFace tokenizer.json 的 ByteLevel BPE（vocab 50280）
│   └── JevEngine.kt       Verdict-151M ONNX 推理：NNAPI(GPU/NPU)→XNNPACK(CPU)→规则降级
├── network/
│   ├── LlmApi.kt          OpenAI 兼容 /chat/completions（任意自建/第三方端点）
│   └── ContextApi.kt      实时上下文：时间 + Open-Meteo 天气 + 抖音/百度热搜
├── tts/TtsEngine.kt       Android TextToSpeech（离线中文）+ 录音音色特征提取
└── ui/                    Compose 界面
```

### 核心流程

1. **Jev 端侧决策**（手机 GPU，~35ms/次）：把 时间+天气+热点+店铺 状态喂给 Verdict 模型，从 6 个话术策略（迎客/天气/热点/促销/产品/周末）里带概率地选一个。模型没下载时自动规则降级，不影响使用。
2. **文本 API 生成**：设置页填 base_url + key + model（DeepSeek/通义/自建网关均可），按选定策略生成口播话术；API 失败自动本地模板兜底。
3. **端侧 TTS 播讲**：系统中文语音离线播讲，可调速；"录制专属音色"用 AudioRecord 采 8~10 秒 → 端侧提取音高/响度 → 播讲自动套用。

## 编译（Android Studio 直接打开）

1. Android Studio（Ladybug+）打开本目录，Gradle 同步（AGP 8.6.1 / Kotlin 2.0.20 / JDK 17）。
2. 直接 Run 即可装机。**arm64-v8a only**，包体小、性能最佳。
3. 命令行：`JAVA_HOME=<jdk17> ./gradlew :app:assembleDebug`。

## 端侧模型（606MB，首次启动 App 内下载）

`Verdict-151M`（hf-mirror 国内镜像，App 设置页一键下载，带进度条）。
也可手动放置：把 `model.onnx` 推到设备 `/data/data/com.tuptup.speech/files/verdict.onnx`。

## 关键约定（二开注意）

- **prompt 契约**（对齐 Verdict 官方 webgpu-demo）：`label_marker="<>", sep_marker="<>", input_template="Question: {question}\n\nContext:\n{context}"`，校准温度 T=1.0716。改策略时保持此格式。
- **JevEngine 单例**：session 常驻，`decide()` 跑在 Dispatchers.Default；换模型只需替换 `modelFile()` 路径与 `prompt` 三常量。
- 模型输出取 logits 前 N 个（N=候选策略数），softmax(T) 后即各策略概率。
- 热点源在部分网络会被风控，`ContextApi.fetchHotspots()` 多源尽力，失败显示"热点暂不可用"不影响生成。
