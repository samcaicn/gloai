package com.tuptup.speech.data

/** 直播平台：登录入口 + 直播页（开播采集）+ 评论节点选择器。集中管理，设置登录浮层与开播采集共用。 */
data class LivePlatform(
    val name: String,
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
    //   视频号：必须走微信开放平台 qrconnect 纯网页授权。channels.weixin.qq.com/login.html
    //     是给「电脑上有 PC 微信」的环境用的：它的登录组件会先探测 localhost.weixin.qq.com:130xx-140xx
    //     （PC 微信客户端在本机开的桥接端口），手机上必然全部 ERR_CONNECTION_REFUSED → 「加载失败，点击重试」。
    //     qrconnect 页只展示二维码（桌面 UA），用户微信扫码确认后 302 回 oauth-callback 换登录态，不依赖任何本地端口。
    //     appId=wx20d84d087938fd46（视频号助手），redirect_uri 用它官方回调地址。
    //   淘宝 live.taobao.com → 302 到 login.taobao.com 密码/短信/扫码登录
    // 注意 taobaolive.taobao.com 已返回 500，不可用。
    val ALL = listOf(
        LivePlatform("抖音", "https://www.douyin.com/", "https://live.douyin.com/",
            "[class*=chatroom] [class*=item], [class*=comment], [class*=danmu]"),
        LivePlatform("快手", "https://passport.kuaishou.com/", "https://live.kuaishou.com/",
            "[class*=comment-item], [class*=comment], [class*=danmu]"),
        LivePlatform("B站", "https://passport.bilibili.com/login", "https://live.bilibili.com/",
            ".chat-item, [class*=danmaku], [class*=comment]"),
        // 视频号：直接用官方 login.html（实测这是手机上唯一能走通的真实网页入口）。
        // 它的登录组件先探测 PC 微信本机端口（localhost.weixin.qq.com:130xx-140xx）→ 手机必然 refused →
        // 显示「登录失败，点击重试」；点击重试后它会内嵌 qrconnect 二维码（真机日志 connect.qrconnect_longpull_success），
        // 用户扫码确认后由 login.html 内的 SPA 自己消费 code（auth_with_oauth）并种下登录 Cookie。
        // App 要做的只有：兜住 WebView + 自动点一次「重试」（autoClickRetry）+ 导出 Cookie。
        LivePlatform(
            "视频号",
            "https://channels.weixin.qq.com/login.html",
            "https://channels.weixin.qq.com/",
            "[class*=comment], [class*=danmu], .chat-item",
            autoClickRetry = true
        ),
        LivePlatform("淘宝直播", "https://live.taobao.com/", "https://live.taobao.com/",
            "[class*=comment], [class*=danmu], .chat-item"),
        // 以下 5 个为 2026-11-29 新增：桌面 UA 实测登录页可达（HTTP 200 + 登录标题/扫码入口）。
        // 小红书用创作服务平台（主播后台），主站 /login 只有扫码入口无管理后台。
        LivePlatform("小红书", "https://creator.xiaohongshu.com/login", "https://creator.xiaohongshu.com/",
            "[class*=comment], [class*=danmu], .chat-item"),
        LivePlatform("拼多多", "https://mms.pinduoduo.com/login/", "https://mms.pinduoduo.com/",
            "[class*=comment], [class*=danmu], .chat-item"),
        LivePlatform("京东直播", "https://passport.jd.com/new/login.aspx", "https://live.jd.com/",
            "[class*=comment], [class*=danmu], .chat-item"),
        LivePlatform("斗鱼", "https://passport.douyu.com/", "https://www.douyu.com/",
            "[class*=chat-item], [class*=comment], [class*=danmu]"),
        LivePlatform("虎牙", "https://i.huya.com/", "https://www.huya.com/",
            "[class*=comment], [class*=danmu], .chat-item")
    )

    fun byName(name: String): LivePlatform? = ALL.firstOrNull { it.name == name }
}
