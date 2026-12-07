# 导播台评论采集借鉴分析（视频号 / 抖音）

来源：`reverse/yunke/java/com/yunke/rpa/business/scripts/{wechatvideo,douyin}/`
对照：`app-android/.../live/WechatChannelsRpaService.kt`

## 一、视频号：云客怎么做

入口链：`WeChatVideoListener.onAccessibilityEvent` → `f.a()`（findMessage） → `f.c()`（去重新评论）

**两条采集路（主路 + 兜底）**

1. 主路 `f.a()`：
   ```java
   BySelector.o(ByAuto.a.f("com.tencent.mm:id/i8m"), 0, 1, 0)  // 按微信评论资源 ID 精确定位
   ```
   拿到节点后交给 `f.c(ArrayList<UiObjectByAuto>)`。
2. 兜底 `f.g()`（findMessageByRecyclerView）：找 `androidx.recyclerview.widget.RecyclerView`，
   从**最后一个 child 往前**取最多 10 条，每个 child 深度最多 2 层取文本：
   `child.getText()` → `child(0).getText()` → `child(0).child(0).getText()`。

**去重与推送（主路兜底共用）**
- `kotlin.collections.v.Q(list)` 反转，恢复时间正序
- `g.g`：容量 **50** 的 `ArrayDeque`，`contains()` 去重，超 50 `removeFirst()`（滑动窗口）
- 新评论 → `d.a.setValue(content)`（StateFlow）→ AI 回复 / 播讲

**结束统计**：观众总数/点赞数/关注数/评论总数/最高在线人数/分享次数 → JSON 上报（`captureLiveData$1$6`）

## 二、抖音：云客怎么做

核心类 `com.yunke.rpa.business.scripts.douyin.m`，入口 `m.n(AccessibilityNodeInfo)`：

1. 从评论节点**倒序**取最多 10 条，每个 child 深度最多 2 层取文本（同视频号兜底路）
2. **排除系统消息**：`c.a` = `["本平台提倡绿色健康直播，严禁在平台内", "欢迎来到直播间！抖音严禁未成年人直播、礼物消费或向未成年人销售酒类商品。"]`
3. **剥脏前缀**：`char[] {8206, 42, 32}` = `\u200E* `（LRM 标记 + 星号 + 空格），去掉后 trim
4. **两层去重**：`m.k`（容量 50 的 ArrayDeque 窗口）+ `k.b`（上一条评论，连续重复直接丢）
5. 推送：`k.a`（StateFlow）；`'弹幕：  sender ： msg'` 由 `DyRPAMessageParser$parse$11` 格式化
6. 另有 `DYWebsocket` 数据通道 + `DyHookConfigManager` hook 参数下发（评论主路仍是 RPA 节点）

## 三、对照快直播现状

| 维度 | 云客（视频号/抖音） | 快直播 `WechatChannelsRpaService` |
|---|---|---|
| 评论节点定位 | 视频号主路用资源 ID `com.tencent.mm:id/i8m`，RecyclerView 兜底 | 只按 `RecyclerView` 类名找，全树递归 |
| 取条数 | 倒序最多 10 条（最新优先） | 全量递归收集，无上限 |
| 文本深度 | 固定最多 2 层 | 无限递归 `collectTexts`（text + contentDescription 都收） |
| 去重 | 50 条滑动窗口 | `lastVisible` 可见集差分 + `recentPushed` 60s 时间窗（更强） |
| 系统消息过滤 | 抖音有专属排除词 | 有 UI_WORDS + WARN_WORDS + 进场语正则（已较全） |
| 结束统计 | 6 项 JSON 上报 | 正则解析展示（观众/最高在线/新增关注/点赞/评论/分享） |

## 四、可借鉴点（按价值排序）

**P0 — 视频号加资源 ID 主路**：现在只按 RecyclerView 类名找，容易把嵌套 UI 文本也收进来。
云客用 `com.tencent.mm:id/i8m` 精确命中评论节点，找不到再退 RecyclerView。
我们关播已经在用 `com.tencent.mm:id/igx`，说明同版本微信资源 ID 稳定可用；ID 会随微信版本变，必须保留兜底。

```kotlin
// 建议：captureComments 里 sources 的选取改为
val byId = runCatching {
    root.findAccessibilityNodeInfosByViewId("com.tencent.mm:id/i8m")
}.getOrDefault(emptyList())
val lists = ArrayList<AccessibilityNodeInfo>().apply { addAll(byId) }
if (lists.isEmpty()) collectByClassName(root, "androidx.recyclerview.widget.RecyclerView", lists)
val sources = if (lists.isEmpty()) listOf(root) else lists
```

**P1 — 限制文本深度与条数**：云客固定 2 层、最多 10 条，避免全树递归把按钮/状态文字当评论。
我们的 `collectTexts` 无限递归且同时收 `contentDescription`，噪声更大。
建议在 RecyclerView/评论节点内改成「倒序 child、深度 2 层、最多 10 条」的专用提取器，
保留原来的 `collectTexts` 只用于验证弹窗/结束页判定。

**P1 — 抖音脏字符清洗**：若后续接抖音 RPA，`\u200E* ` 前缀必须剥掉，否则评论文本带不可见控制字符，
AI 回复和去重都会被污染。抖音系统消息排除词也直接照搬 `c.a`。

**P2 — 上一条连续去重**：云客 `k.b` 只挡连续重复，我们 60s 时间窗已经更强，可不加；
但如果要接抖音，建议把 `recentPushed` 上限从 500 降到 50（对齐云客窗口，减少内存与误判）。

## 五、结论

快直播的视频号采集已经比云客多一层「可见集差分 + 60s 防重放」，去重更稳；
真正缺的是**资源 ID 精确定位**和**限定深度/条数的专用提取器**。
抖音那边我们是空白，云客的方案可直接复用框架，但必须加 `\u200E* ` 清洗和抖音排除词。
