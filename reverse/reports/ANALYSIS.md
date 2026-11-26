# AI无人直播 App 反编译分析

生成时间：2026-11-26
来源设备：OnePlus PGZ110（无线 adb `192.168.1.6:32853`）

## 1. 目标定位

截图「接入直播账号」页（绿色科技风、雷达圆环、17 CH）对应 **V播客 v1.3.0 / com.vboke.app**，
验证依据：
- 启动该包后首页为同款深色 `#08080F` + 绿色 `#07C160` 科技风
- 底部导航 `首页 / 直播 / 我的` 与截图完全一致
- dex 内 `assets/index.html` 的 CSS 变量 `--bg:#08080f --green:#07c160 --lime:#c7ff3d` 与截图配色一致

其他候选包（已排除）：
| 包名 | 名称 | 说明 |
|---|---|---|
| `com.aizhibo.app` | AI智播 | 蓝色卡片式，非目标 |
| `huituixia.zblm` / `huituike.zblm` / `com.hiyuyi.yyirobot` | Vbaoke-AI无人直播 | uni-app 老版商城风，非目标 |
| `com.cf.aibot` / `com.aiboss.app` | 应用启动器 | 聚合入口，非目标 |

## 2. 技术架构

**com.vboke.app（目标包）**
- 原生 Kotlin 壳（`classes.dex` 5.4MB）+ WebView
- 全部 UI 在单个 `assets/index.html`（19KB），原生侧仅负责壳与热更新
- 服务端地址（dex 字符串）：
  - `https://aizhibo.tuptup.top`
  - `https://aizhibo-update.pages.dev`
  - 热更接口 `/api/hot/manifest`、`/api/hot/index.html`
- 当前两个热更源均返回 `no_artifact` / `502`，即截图那页的云端最新 HTML 暂时取不到

**V播客 v1.3.0（com.vboke.app）的评论是假数据**：
- `index.html` 里弹幕来自硬编码 `dmPool`（5 条：`用户_8821`/`采购老王`/`小刚`/`用户_3390`/`阿美`）
- `toggleLive()` 启动 `setInterval(pushDM,1000)` 生成假弹幕 + 假 AI 回复
- 平台接入页无真实登录态注入

**真正的评论采集能力在老版 uni-app 包（huituixia.zblm / com.hiyuyi.yyirobot）里**，
反编译 `app-service.js` + `pages/browser/browser.vue` 得到完整链路：

```
1) POST http://ss.iba5.com/?s=/ApiLiveData/getlive
   参数: id, windowWidth, windowHeight, devicePixelRatio, baseurl, aid, platform, session_id
   返回: keywords(关键词规则), alldatalist, data(话术脚本)
2) WebView 加载用户已登录的直播间页面
3) evalJS("pinglun();")       ← 注入脚本抓 DOM 评论（评论获取检测）
   evalJS("start();")          ← 启动话术脚本
   evalJS("reply_keywords_text(text)")  ← 关键词命中后自动回复（2s 节流）
   evalJS("getgoods();")       ← 抓商品信息
4) 实时通道: wss://<pre_url>/wss
   握手: {type:"khinit", data:{aid, mid, platform}}
   心跳: {type:"connect"} 每 25s
   客服消息: {type:"tokefu"/"tokehu", data:{mid, msgtype, content}}
5) 服务端 API: ApiLiveAdmin/replys (规则列表), replyssave (保存),
   getliveaddress (推流地址), ctrl (控制台配置)
```

**结论**：原 App 的评论获取 = **WebView DOM 注入采集**，不是平台官方 API。
它依赖用户自己在 WebView 里登录直播间，注入 JS 读取评论 DOM，再按关键词规则回复。

**本地复刻**（`app-android/.../live/LiveCommentClient.kt` + `ui/CommentPage.kt`）：
- 不内置任何平台私有协议/凭据，提供通用能力：
  - `attachWebView(wv, selector, userSelector, interval)` 注入 DOM 采集脚本，
    `JavascriptInterface` 回传 Kotlin，`comments` StateFlow 抛出评论流
  - `ReplyRule(keyword, reply, exact)` 关键词规则 + 2s 节流（对齐原 App）
  - `injectReplyScript(inputSelector, buttonSelector)` + `sendReplyToPage(text)` 自动回复
  - `connectWebSocket(server, aid, mid, platform)` 复刻 khinit/25s 心跳协议
- 「评论采集」页（底部 tab 第 3 项）可配置直播间 URL + CSS 选择器、添加规则、看实时评论流
- 首页平台接入改为本机 SharedPreferences 持久化，数据中心展示真实运行状态（不伪造）

## 3. 复刻实现（已合入 app-android）

| 文件 | 内容 |
|---|---|
| `app-android/.../ui/HomePage.kt` | 1:1 复刻接入页：雷达圆环（Canvas 扫描动画）、5 平台图标、CONNECT 按钮、统计条、8 宫格开播工具、平台选择弹窗 |
| `app-android/.../ui/DataPage.kt` | 新增数据中心：接入平台/话术数/商品数/决策模型，运行状态、实时上下文、JEV 决策、数据管理 |
| `app-android/.../ui/MainScreen.kt` | 底部导航改为 `首页 / 直播 / 数据 / 设置`；原话术页挪到「直播」tab；店铺/产品/音色收进设置页子入口 |

配色：`#08080F` 底、`#07C160` 主绿、`#C7FF3D` 强调黄绿，与原 App 一致。

## 4. 目录说明

```
reverse/
├── apks/          原始 APK（本地保留，git 忽略）
│   ├── vboke.apk          目标包 com.vboke.app v1.3.0
│   ├── aibot_uni.apk      huituixia.zblm 老版
│   └── yyirobot.apk       com.hiyuyi.yyirobot 老版
├── vboke/
│   ├── classes.dex        反编译出的 dex
│   ├── vboke_index.html   核心 UI 源码（完整还原）
│   └── hot_index.html     热更接口返回占位
├── uni-app/js/    老版 uni-app 全部前端 JS（app-service.js 3.7MB 等）
└── reports/       本报告
```
