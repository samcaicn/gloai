# livematting · 无幕直播（无绿幕实时去背景）

> 参考 `C:\code1\videocut`（WMRemover）「利用紧邻帧真实内容补齐被遮挡区域」的原理做**反向操作**：
> 分割模型自动识别**人像 = 必须整体保留的区域**，其余区域（背景）用时间窗内**真实露出的背景帧内容**重建后替换/去除——
> 实现类似 LanSong SDK `AI_MATTING` 的直播无绿幕抠像效果，且背景来自**真实拍摄内容**而非生成模型臆造。

---

## 一、原理：wm_tfill 的正向与反向

videocut 的 `wm_tfill.py`（去水印核心 pass）：

| 步骤 | 正向（去水印） | 反向（本工程，去背景） |
|---|---|---|
| 目标 | 重建被水印**局部遮挡**的画面 | 重建被人像**大面积遮挡**的背景板 |
| 保留区 | 非水印区（原样保留） | **人像区**（`selfie_multiclass` 非背景类别并集，原样保留） |
| 样本约束 | 只接受落在邻帧自身**非遮挡区**的像素 | 只接受窗口内该位置**不是人像**的帧（`mask < 0.5`） |
| 几何对齐 | DIS 稠密光流映射到邻帧 | 灰度行/列投影平移对齐（移动端降级版，见下） |
| 聚合 | 梯度加权残差排序 + 共识剔离群 + 加权平均 | 按亮度键插入排序取**中值**（等效稳健统计，RGB 同源） |
| 兜底 | 无样本的 holes 交给 LaMa 修复模型 | 无样本的 holes 保留上一版背景并计数显示，随窗口填满 |
| 输出 | 干净整帧视频 | ①干净背景板（可换任意虚拟背景）②前景 alpha（RGBA 合成） |

**为什么反向操作成立**：直播/会议场景机位固定，背景在足够长的时间窗内总会露出；
人走过的地方会被"擦"成真实背景——这正是去背景想要的效果，且避免了逐帧 AI 生成的闪烁、破洞与延迟。

**移动端刻意降级**（相对 videocut 桌面版）：

- DIS 稠密光流 → 行/列灰度投影平移（链式估计帧间微抖 ±8px，累计漂移 >40px 自动重置窗口）。
  手机直播绝大多数是支架固定机位；若后续要手持走动，再把升级光流列上路线。
- 逐帧刷新 → 每 12 帧重算一次背景板（背景变化慢，算力留给分割；见第五节性能取舍）。
- 桌面 LaMa 兜底 → 不接修复模型；holes 区域沿用旧背景（视觉上是"尚未擦干净"），界面实时显示空洞占比。

## 二、数据流

```
CameraX Preview ──(OES 纹理, 零拷贝)────────────────────────────► GL 渲染
CameraX ImageAnalysis(RGBA_8888, KEEP_ONLY_LATEST)
        │                         │
        ▼ 256×256 双线性采样       ▼ 240×180 双线性采样
 SegmentationEngine             BackgroundRestorer
 (MediaPipe selfie_multiclass)  (环形缓冲24帧 + 平移对齐 + 时域中值)
        │ 前景概率 mask            │ 干净背景板 + 模糊版
        ▼                         ▼
   maskTex(GL_LUMINANCE)      bgTex / blurTex(GL_RGBA)
        └────────────► LiveMattingRenderer 片元合成 ◄────────┘
                         棋盘格 / 纯色 / 虚化 / 原景(调试)
```

- 合成：`rgb = mix(bg, camera, alpha)`，alpha = 人像概率（过渡带半宽由 UI「羽化」控制）。
- AE/AWB 锁定：时域中值对光照漂移极敏感，锁死后背景板统计基准一致（沿用 version2 经验）。

## 三、构建与运行

环境：JDK 17 + Android SDK（本地 `.tools/android-sdk`，见 `local.properties`，不入库）。

```bash
cd livematting
JAVA_HOME=/c/code/lvmuzhibo/.tools/jdk17/jdk-17.0.21.1+2 ./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

- 包名 `com.lvmu.livematting`，minSdk 28，仅 arm64-v8a，竖屏锁定。
- 模型资产 `assets/selfie_multiclass_256x256.tflite`（~3.8MB，MediaPipe Tasks Vision 1.5.0 运行时）。
- 界面顶部四档合成模式（原景/透明/纯色/虚化），底部：镜头切换、截图（存应用私有 Pictures 目录）、
  窗口档位（12/24/36 帧）、背景色卡、羽化滑条；状态行显示 fps / 后端 / 窗口 / 空洞率 / 刷新耗时。

## 四、单元测试（JVM，无需设备）

```bash
JAVA_HOME=/c/code/lvmuzhibo/.tools/jdk17/jdk-17.0.21.1+2 ./gradlew testDebugUnitTest
```

合成场景：确定性 hash 纹理作真实背景 + 红色移动竖条作人像（mask=1），帧可整体平移模拟手持微抖；
网格尺寸已参数化（常规 24×16，漂移类用例放大到 96×64 以免小网格的弱纹理方向掩盖行为）；
AGP `isReturnDefaultValues=true` 将 `android.util.Log` / `SystemClock` 桩为空实现（故用例只断言算法状态，不断言 `lastRefreshMs`）。

| 用例 | 断言 |
|---|---|
| `unoccludedPixelsRestoreExactBackground` | 样本满格 8/8，背景板逐位精确等于真实纹理 |
| `occludedThenExposedPixelRecoversAndPersistentOcclusionBecomesHole` | 扫过即恢复；长期遮挡计 hole，holes 不落在当前已露出区 |
| `jitterIsAlignedNotGhosted` | ±2px 交替抖动下，对齐后背景板与无抖动基线逐位一致 |
| `flatFrameDoesNotDriftOrReset` | 纯色画面（投影全等）不误估位移：窗口满格、无 rebase、背景板无黑边 |
| `longJitterRunStaysAlignedAcrossAnchorWraps` | 60 帧 ±2px 抖动跨多次锚帧校验与环形槽回绕，基准仍逐位精确 |
| `overshootDriftRebasesAndWindowStaysUsable` | 96×64 网格 6px/帧 持续漂移超限触发 rebase（重建为单帧）后，窗口从头继续累积（封顶 windowSize） |
| `resetThenNextPushStartsFreshWindow` | reset 后首帧即锚：背景板复现该帧、样本清零 |
| `resetClearsWindow` | bufferedFrames / holeRatio / sampleCount 全部归零 |

对齐链的容错设计（由上述用例驱动修复的四类真实缺陷）：

1. **弱纹理方向漂移**：平坦行/列的投影匹配被噪声左右 → `SHIFT_GATE` 置信门控，非零位移须显著优于「不动」才采纳；
2. **单帧误估污染链式积分**（不可逆，会永久错位）：每 8 帧与锚帧投影直接比对总位移，偏差 ≥3px 以直接估计为准；
3. **污染帧滞留环内**：校正触发时环内偏差超阈值的帧一并按直接估计改写，并立即重算背景板（不受 REFRESH_EVERY 节流限制）；
   批量修正跳过「饱和帧」（估计贴住 ±8px 搜索边界，此时直接法必然失真），只修小幅污染帧；
4. **零代价伪匹配**：纯色画面投影全等、所有位移 L1 代价为 0，普通门控拦不住 → `bestShift1D` 显式拦截 `zeroCost<=0` 的非零位移，否则每帧输出 -radius 造成漂移、反复 rebase。

> 以上为算法层确定性验证；分割质量与时域观感仍需真机（见下节）。

## 五、性能（JVM 基准与优化记录）

基准方法：合成场景（240×180 纹理 + 移动竖条 + ±2px 抖动），`PerfBenchmarkTest` 预热 48 帧后测 256 帧，
区分普通帧与刷新帧。**数字为桌面 JVM 量级，非真机**；真机按主频折算（ARM 中端通常为桌面 ×5~15）。

| 指标（P50） | 优化前 | 优化后 |
|---|---|---|
| 普通帧 `push` | 61us | **55us** |
| 刷新帧（recompute+blurBox） | 7.9ms | **4.9ms** |
| 刷新节奏 | 每 8 帧 | 每 12 帧 |
| 等效每帧均摊 | ~990us/帧 | **~408us/帧（-59%）** |

> 上表为两轮一致复现值；受桌面负载影响单轮会有浮动（最近一轮实测普通帧 P50 46us、刷新帧 4.4ms），量级不变。

已落地的优化项：

1. **三路快速选择替代插入排序**：中位统计只需第 k/2 顺序统计量，快速选择期望比较 ~2k（原 ~k²/4）；三路分区免疫纯色画面退化。刷新帧 -37%；
2. **采样坐标预取**：窗口内各帧的 slot/位移每刷新预算一次，去掉逐像素取模；
3. **缓冲复用**：投影 px/py、采样 samp、模糊行缓冲 blurTmp 全部改为成员复用——消除每帧 ~1.5KB、每 12 帧 172KB 的分配与 GC 压力；
4. **REFRESH_EVERY 8→12**：背景变化慢，拉长间隔直接摊薄峰值开销；代价是走动后的擦除响应 ~0.33s→~0.5s（24fps）。

后续可调旋钮：`build.gradle.kts` 的 `BG_W/BG_H`（降分辨率成比例省算力）、`DEFAULT_WINDOW`（窗口越短中值稳健性越低）、
`TRACK_RADIUS`（缩小搜索域）。真机上建议以 Logcat 的「本帧采样+重建」耗时为准再定档。

## 六、真机验证要点

1. 打开后约 1 秒（窗口 24 帧）背景板趋于完整，空洞率应降到个位数百分比。
2. 「透明」档是质检视图：棋盘格边缘不应有残留人脸色块或黑边。
3. 人在画面前走动：经过区域应在离开后数帧内被真实背景填充（贴墙家具、地面等都会显影）。
4. 前后摄切换会清空重建窗口（画面内容无连续性），属预期行为。
5. Logcat 过滤 `LiveMatting`：分割均耗、背景板刷新耗时、上传事件。

## 七、已知边界与后续路线

- **分割引擎**：默认 MediaPipe `selfie_multiclass_256x256`（专为人像设计、30fps 级、无人交互自动出 mask）。
  若要换成"真·SAM"（如 MobileSAM / EdgeSAM TFLite，网格点自动 prompt + 最大连通域选人），
  只需实现 `SegmentationEngine.segment()` 同签名的替代类并注入 `CameraController`，管线其余部分不变。
- **运动模糊/快速挥手**：分割 EMA 会拖影，属 mask 平滑的固有取舍；可调 `smoothMask` 系数。
- **虚拟背景图/推流**：渲染器预留 RGBA 背景纹理通道；推流可用 MediaCodec 从同一 SurfaceView 编码。
- **升级光流对齐**：把 `bestShift1D` 换成稀疏特征+仿射估计即可提升手持场景稳定性。
- 无 CI（本地验证工程）；接 CI 时复制 version2 workflow 改 tag 与预设即可。

## 八、与工作区内其他工程的关系

- `version2`（GPU 色键 + MediaPipe AI）：本工程的相机链路、GL 骨架、AE/AWB 锁定直接移植自它。
- `greenmatting-demo`（v1 TFLite 链路）：更早一代，仅作历史参考。
- videocut/WMRemover（`C:\code1\videocut`）：原理来源，见第一节对照表。
