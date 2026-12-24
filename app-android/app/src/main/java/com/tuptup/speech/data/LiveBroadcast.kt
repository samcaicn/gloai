package com.tuptup.speech.data

/**
 * 直播平台与开播配置基线，逐字段对齐 soundlive 反编译事实：
 *  - 平台枚举 Lz2/i;（smali_classes2/z2.1/i.smali）：a=显示名、b=platform key、c=内置直播 URL；
 *  - 播放模式 Lz2/l;（z2.1/l.smali）6 个枚举值；
 *  - 功能行 X2/N + H2/Q：语音/文字两个开关 + 常显间隔输入，默认全关，间隔默认 180/30/30/300/120。
 *
 * 顺序与原版枚举 ordinal 一致（0..13）。[key] 同时是 Platforms.ALL.script，用于回写采集引擎。
 */
object LiveBroadcast {

    data class Item(
        /** 列表显示名（原版 a 字段） */
        val name: String,
        /** 列表卡片上的一个字图标 */
        val mark: String,
        /** platform key（原版 b 字段），等于 Platforms.ALL.script */
        val key: String,
        /** 内置直播 URL（原版 c 字段）；null 表示该平台需要在「直播链接」卡里手填 */
        val url: String?,
        /** 对应 Platforms.ALL 里的登录态 key（采集侧配置名）；空则用通用选择器 */
        val engine: String = "",
    )

    /** 原版 14 个平台入口（z2.1/i.smali 的 ordinal 顺序） */
    val PLATFORMS: List<Item> = listOf(
        Item("平台直播通用版", "通", "platform_live_universal_version", null),
        Item("抖音直播普通版", "抖", "douyin_live_ordinary_version", "https://www.douyin.com/", "抖音"),
        Item("抖音团购", "团", "douyin_local_live_professional_version",
            "https://eos.douyin.com/livesite/live/current", "抖音团购"),
        Item("巨量百应", "巨", "douyin_baiying",
            "https://buyin.jinritemai.com/dashboard/live/control", "巨量百应"),
        Item("视频号直播", "视", "wx_sph",
            "https://channels.weixin.qq.com/platform/live/liveBuild", "视频号"),
        Item("快手直播普通版", "快", "kuaishou_common",
            "https://live.kuaishou.com/cate/DJRY/22088", "快手"),
        Item("淘宝直播普通版", "淘", "taobao_live_front",
            "https://login.taobao.com/havanaone/login/login.htm", "淘宝直播"),
        Item("拼多多普通版", "拼", "pdd_live_front",
            "https://mobile.yangkeduo.com/login.html", "拼多多"),
        Item("小红书直播", "红", "xhs",
            "https://ark.xiaohongshu.com/live_center_control", "小红书"),
        Item("小红书买手", "买", "xiaohongshu_live_center_control_maishou",
            "https://pgy.xiaohongshu.com/commerce/redlive/live_center_control", "小红书买手"),
        Item("淘宝直播中控", "淘", "taobao_live_center_control",
            "https://liveplatform.taobao.com/restful/index/live/list", "淘宝直播中控"),
        Item("多多直播中控", "多", "pdd_mobile_live",
            "https://live.pinduoduo.com/n-creator/live/live-record", "多多直播中控"),
        Item("京东直播中控", "京", "jd_live_center_control",
            "https://jlive.jd.com/index?from=jingmai", "京东直播"),
        Item("快手本地生活", "本", "kuaishou_local_live",
            "https://lbs.kuaishou.com/sandslash/live/liveHepler", "快手本地生活"),
    )

    /** 旧版本存储的平台名/采集侧 key → 现枚举项，避免升级后配置失联 */
    private val aliases = mapOf(
        "抖音直播" to "抖音直播普通版",
        "快手直播" to "快手直播普通版",
        "京东直播" to "京东直播中控",
    )

    private fun matchPlatform(name: String): Item? {
        PLATFORMS.firstOrNull { it.name == name }?.let { return it }
        aliases[name]?.let { alias -> PLATFORMS.firstOrNull { it.name == alias }?.let { return it } }
        // 旧版本存的是采集侧 key（如「抖音」「快手」），按 engine/key 反查
        return PLATFORMS.firstOrNull { it.engine == name || it.key == name }
    }

    fun byName(name: String): Item? = matchPlatform(name)

    /** 该平台在采集侧的配置名，空则退回平台显示名 */
    fun engineOf(name: String): String = matchPlatform(name)?.engine ?: ""

    fun keyOf(name: String): String = matchPlatform(name)?.key ?: ""

    /** 内置直播 URL；null 表示需在设置页手填链接 */
    fun builtinUrlOf(name: String): String? = matchPlatform(name)?.url

    /**
     * 播放模式（z2.1/l.smali）：a=显示名，b=枚举 ordinal，序列化名 ANCHOR_SEQUENTIAL 等。
     * LiveConfig.playMode 默认 ANCHOR_SEQUENTIAL。
     */
    data class PlayMode(val key: String, val label: String)

    val PLAY_MODES: List<PlayMode> = listOf(
        PlayMode("ANCHOR_SEQUENTIAL", "主播顺序播放"),
        PlayMode("ANCHOR_RANDOM", "主播随机播放"),
        PlayMode("LOCAL_SEQUENTIAL", "本地音频顺序播放"),
        PlayMode("LOCAL_RANDOM", "本地音频随机播放"),
        PlayMode("MIXED_SEQUENTIAL", "混合顺序播放"),
        PlayMode("MIXED_RANDOM", "混合随机播放"),
    )

    fun playModeAt(index: Int): PlayMode =
        PLAY_MODES.getOrElse(index.coerceIn(0, PLAY_MODES.size - 1)) { PLAY_MODES[0] }

    /**
     * 功能配置项（原版「功能配置」区，X2/N + H2/Q）：
     * 每行有「语音」「文字」两个开关 + 一个常显的间隔输入框；开关默认全关，
     * 间隔默认值见 [defInterval]，校验区间见 [min]/[max]。
     */
    data class Feature(
        val key: String,
        val label: String,
        /** 校验文案用的短名（场控/智能回复/欢迎回复/报时/插话） */
        val shortLabel: String,
        val defInterval: Int,
        val min: Int,
        val max: Int,
        val intervalLabel: String,
    )

    val FEATURES: List<Feature> = listOf(
        // 场控发送 = LiveConfig.isGuideVoice/isGuideText，guideInterval 默认 180
        Feature("sceneControl", "场控发送", "场控", 180, 60, 3600, "场控间隔（秒）"),
        // 智能回复 = isReplyVoice/isReplyText，replyInterval 默认 30
        Feature("smartReply", "智能回复", "智能回复", 30, 5, 3600, "智能回复间隔（秒）"),
        // 欢迎回复 = isGreetVoice/isGreetText，greetInterval 默认 30
        Feature("welcomeReply", "欢迎回复", "欢迎回复", 30, 5, 3600, "欢迎回复间隔（秒）"),
        // 定点报时 = isTellTimeVoice/isTellTimeText，tellTimeInterval 默认 300
        Feature("timedReport", "定点报时", "报时", 300, 60, 3600, "报时间隔（秒）"),
        // 实时插话 = isFoilVoice/isFoilText，foilInterval 默认 120
        Feature("realtimeTalk", "实时插话", "插话", 120, 30, 3600, "插话间隔（秒）"),
    )

    fun feature(key: String): Feature? = FEATURES.firstOrNull { it.key == key }

    /**
     * 主播槽位（core/model/TalentSlot.java）：talentId + 该槽自己的播放时长（分钟）。
     * 原版最多 2 个槽位，每个槽独立设置「分后切换」。
     */
    data class TalentSlot(
        val talentId: Int = 0,
        val durationMinutes: Int = 0,
    )
}
