package com.tuptup.speech.data

/**
 * 直播平台：登录入口 + 直播页（开播采集）+ 评论节点选择器。集中管理，设置登录浮层与开播采集共用。
 *
 * 平台清单与登录/直播 URL 直接取自反编译原版「直播平台页」（com.metal.ealive.feature.live.LivePlatformScreen
 * 与平台枚举 Lz2/i;）：原版 14 个平台（抖音直播普通版/团购/巨量百应/快手普通版/本地生活/淘宝普通版/中控、
 * 拼多多普通版/中控、小红书直播/买手、京东中控、视频号、平台通用版），采集脚本 assets 目录下同名 js 与登录/直播页一一对应。
 * 早期快直播自建的 B站/斗鱼/虎牙 3 个入口保留在列表尾部，不影响原版顺序。
 *
 * 注意：[name] 是登录态 key（Settings.platformCookies/markPlatformLoggedIn 都用它做 key），
 * 重命名会丢失已保存的登录态；新平台用唯一 name，显示用 [label]。
 */
data class LivePlatform(
    /** 唯一 key（登录态存储用）。显示用 [label]。 */
    val name: String,
    /** 列表显示名（对齐原版「直播平台页」文案） */
    val label: String,
    /** 采集脚本名（原版 platform_js，assets/ 下同名 .js） */
    val script: String = "",
    val loginUrl: String,
    val liveUrl: String,
    val selector: String,
    /** true = 用同源容器页把 loginUrl 以 iframe 嵌入（给「必须在 iframe 里才能完成登录」的站点用，如视频号助手）。 */
    val embedIframe: Boolean = false,
    /** true = 拦截 loginUrl 的 OAuth 回调（含 code 的 oauth-callback URL）并在页面内换登录态（见 LoginSheet）。 */
    val interceptOauth: Boolean = false,
    /** true = 页面出现「加载失败，点击重试」时自动点击重试（视频号 login.html 靠它切换到扫码模式）。 */
    val autoClickRetry: Boolean = false
)

object Platforms {
    // 登录页必须用桌面 UA 打开（见 LoginSheet）：移动 UA 下各站只显示「下载APP」、
    // 闪屏或 500，根本没有登录入口。下列 URL 均在真机 Chrome 桌面 UA 下实测能看到登录：
    //   抖音 www.douyin.com → 自动弹「登录后免费畅享高清视频」扫码/验证码登录框
    //   快手 passport.kuaishou.com → 302 到 /pc/account/login（扫码/密码/验证码登录）
    //       （www.kuaishou.com 首页在 WebView 里常卡在骨架屏，登录按钮在侧栏看不到，不可用）
    //   B站 passport.bilibili.com/login → 直接密码/短信/扫码登录页
    //   视频号：原版用 channels.weixin.qq.com/platform/live/liveBuild（视频号助手直播搭建页）。
    //   淘宝 login.taobao.com/havanaone/login/login.htm → 302 密码/短信/扫码登录
    //   小红书 ark.xiaohongshu.com/live_center_control（创作服务平台直播中控台）
    //   拼多多 mobile.yangkeduo.com/login.html（商家登录）
    //   京东 jlive.jd.com/index?from=jingmai（京东直播中控）
    val ALL = listOf(
        // ---- 原版 14 个平台（名称/URL/脚本 直取反编译 z2.i） ----
        // 平台直播通用版：无固定站点，走通用直播页脚本，登录页用通用入口占位（不作强依赖）
        LivePlatform(
            "平台直播通用版", "平台直播通用版", "platform_live_universal_version",
            "platform_live_universal_version", "platform_live_universal_version",
            "[class*=comment], [class*=danmu], .chat-item"
        ),
        // 已有平台：登录/直播 URL 保持本地实测可达版本；script 对齐原版平台脚本
        LivePlatform(
            "抖音", "抖音直播普通版", "douyin_live_ordinary_version",
            "https://www.douyin.com/", "https://live.douyin.com/",
            "[class*=chatroom] [class*=item], [class*=comment], [class*=danmu]"
        ),
        LivePlatform(
            "抖音团购", "抖音团购", "douyin_local_live_professional_version",
            "https://eos.douyin.com/livesite/live/current", "https://eos.douyin.com/livesite/live/current",
            "[class*=chatroom] [class*=item], [class*=comment], [class*=danmu]"
        ),
        LivePlatform(
            "巨量百应", "巨量百应", "douyin_baiying",
            "https://buyin.jinritemai.com/mpa/account/login?log_out=1&type=24",
            "https://buyin.jinritemai.com/dashboard/live/control",
            "[class*=chatroom] [class*=item], [class*=comment], [class*=danmu]"
        ),
        LivePlatform(
            "快手", "快手直播普通版", "kuaishou_common",
            "https://passport.kuaishou.com/", "https://live.kuaishou.com/",
            "[class*=comment-item], [class*=comment], [class*=danmu]"
        ),
        LivePlatform(
            "快手本地生活", "快手本地生活", "kuaishou_local_live",
            "https://lbs.kuaishou.com/sandslash/live/liveHepler", "https://lbs.kuaishou.com/sandslash/live/liveHepler",
            "[class*=comment-item], [class*=comment], [class*=danmu]"
        ),
        LivePlatform(
            "淘宝直播", "淘宝直播普通版", "taobao_live_front",
            "https://live.taobao.com/", "https://live.taobao.com/",
            "[class*=comment], [class*=danmu], .chat-item"
        ),
        LivePlatform(
            "淘宝直播中控", "淘宝直播中控", "taobao_live_center_control",
            "https://liveplatform.taobao.com/restful/index/live/list", "https://liveplatform.taobao.com/restful/index/live/list",
            "[class*=comment], [class*=danmu], .chat-item"
        ),
        LivePlatform(
            "拼多多", "拼多多普通版", "pdd_live_front",
            "https://mms.pinduoduo.com/login/", "https://mms.pinduoduo.com/",
            "[class*=comment], [class*=danmu], .chat-item"
        ),
        LivePlatform(
            "多多直播中控", "多多直播中控", "pdd_mobile_live",
            "https://live.pinduoduo.com/n-creator/live/live-record", "https://live.pinduoduo.com/n-creator/live/live-record",
            "[class*=comment], [class*=danmu], .chat-item"
        ),
        LivePlatform(
            "小红书", "小红书直播", "xhs",
            "https://creator.xiaohongshu.com/login", "https://creator.xiaohongshu.com/",
            "[class*=comment], [class*=danmu], .chat-item"
        ),
        LivePlatform(
            "小红书买手", "小红书买手", "xiaohongshu_live_center_control_maishou",
            "https://pgy.xiaohongshu.com/commerce/redlive/live_center_control",
            "https://pgy.xiaohongshu.com/commerce/redlive/live_center_control",
            "[class*=comment], [class*=danmu], .chat-item"
        ),
        LivePlatform(
            "京东直播", "京东直播中控", "jd_live_center_control",
            "https://passport.jd.com/new/login.aspx", "https://live.jd.com/",
            "[class*=comment], [class*=danmu], .chat-item"
        ),
        // 视频号：原版用官方视频号助手直播搭建页（platform/live/liveBuild）。
        // 实测该页在 WebView 里会因「PC 微信桥接端口不可达」显示「加载失败，点击重试」，
        // 点击重试后内嵌 qrconnect 二维码（真机日志 connect.qrconnect_longpull_success），
        // 用户扫码确认后由页面内 SPA 自己消费 code（auth_with_oauth）并种下登录 Cookie。
        // App 要做的只有：兜住 WebView + 自动点一次「重试」（autoClickRetry）+ 导出 Cookie。
        LivePlatform(
            "视频号", "视频号直播", "wx_sph",
            "https://channels.weixin.qq.com/platform/live/liveBuild",
            "https://channels.weixin.qq.com/",
            "[class*=comment], [class*=danmu], .chat-item",
            autoClickRetry = true
        ),
        // ---- 快直播自建入口（原版没有，保留作扩展） ----
        LivePlatform(
            "B站", "B站直播", "",
            "https://passport.bilibili.com/login", "https://live.bilibili.com/",
            ".chat-item, [class*=danmaku], [class*=comment]"
        ),
        LivePlatform(
            "斗鱼", "斗鱼直播", "",
            "https://passport.douyu.com/", "https://www.douyu.com/",
            "[class*=chat-item], [class*=comment], [class*=danmu]"
        ),
        LivePlatform(
            "虎牙", "虎牙直播", "",
            "https://i.huya.com/", "https://www.huya.com/",
            "[class*=comment], [class*=danmu], .chat-item"
        )
    )

    fun byName(name: String): LivePlatform? = ALL.firstOrNull { it.name == name }
}
