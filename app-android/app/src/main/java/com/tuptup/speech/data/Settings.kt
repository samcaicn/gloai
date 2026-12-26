package com.tuptup.speech.data

import android.content.Context

/** 本机配置：工作信息、AI 接口、播讲与音色。全部存 SharedPreferences，不上传、不依赖账号。 */
class Settings(ctx: Context) {
    private val sp = ctx.applicationContext.getSharedPreferences("tuptup_speech", Context.MODE_PRIVATE)

    init {
        // v183 的移动 UA 把视频号 mobile.html（「请在电脑上登录」）误判为已登录，
        // 写过一份匿名 cookie 快照。一次性清掉，避免开播页带着假登录态采集不到评论。
        if (!sp.getBoolean("clearedVhFalseLogin", false)) {
            clearPlatformLoggedIn("视频号")
            sp.edit().putBoolean("clearedVhFalseLogin", true).apply()
        }
    }

    /** 基本工作信息 = 店铺名称 + 工作内容，AI 据此生成话术 */
    var shopName: String
        get() = sp.getString("shopName", "") ?: ""
        set(v) = sp.edit().putString("shopName", v).apply()

    var workInfo: String
        get() = sp.getString("workInfo", sp.getString("shopFeatures", "") ?: "") ?: ""
        set(v) = sp.edit().putString("workInfo", v).apply()

    /** 供天气补充信息使用；AI 生成不依赖此项 */
    var city: String
        get() = sp.getString("city", "郑州") ?: "郑州"
        set(v) = sp.edit().putString("city", v).apply()

    companion object {
        /** 热更新代理（kuai-zhibo.pages.dev 统一服务，大陆可达；token 只在服务端） */
        const val HOT_UPDATE_BASE = "https://kuai-zhibo.pages.dev"
        // 话术网关 aiapi.tuptup.top 的 Key 只存 zhiboapp Worker secret（AI_API_KEY），
        // 客户端不再内置 Key、也不提供接口/模型配置；话术一律走 Worker /api/script。
    }

    /**
     * 仅为端到端实时语音（Seeduplex，独立资源）保留的用户自填 Key；
     * 普通 TTS 播讲一律走 Worker + SSO token，不读这个字段。
     */
    var doubaoApiKey: String
        get() = sp.getString("doubaoApiKey", "") ?: ""
        set(v) = sp.edit().putString("doubaoApiKey", v).apply()

    /** 豆包版本：3.0（默认，新控制台 + 82 个英文情感标签）/ 2.0（老 openspeech） */
    var doubaoVersion: String
        get() = sp.getString("doubaoVersion", "3.0") ?: "3.0"
        set(v) = sp.edit().putString("doubaoVersion", v).apply()

    /** 豆包声音复刻得到的 speaker_id（S_xxx），空则用官方音色 */
    var doubaoCloneSpeaker: String
        get() = sp.getString("doubaoCloneSpeaker", "") ?: ""
        set(v) = sp.edit().putString("doubaoCloneSpeaker", v).apply()

    /** 是否启用豆包云端 TTS（默认开；关闭则走百度在线端点） */
    var doubaoEnabled: Boolean
        get() = sp.getBoolean("doubaoEnabled", true)
        set(v) = sp.edit().putBoolean("doubaoEnabled", v).apply()

    var selectedVoiceId: String
        get() = sp.getString("selectedVoiceId", "") ?: ""
        set(v) = sp.edit().putString("selectedVoiceId", v).apply()

    var hasVoiceProfile: Boolean
        get() = sp.getBoolean("hasVoiceProfile", false)
        set(v) = sp.edit().putBoolean("hasVoiceProfile", v).apply()

    var voicePitch: Float
        get() = sp.getFloat("voicePitch", 1.0f)
        set(v) = sp.edit().putFloat("voicePitch", v).apply()

    var voiceVolume: Float
        get() = sp.getFloat("voiceVolume", 1.0f)
        set(v) = sp.edit().putFloat("voiceVolume", v).apply()

    var ttsSpeed: Float
        get() = sp.getFloat("ttsSpeed", 1.0f)
        set(v) = sp.edit().putFloat("ttsSpeed", v).apply()

    /** 音色模式：default=主播音色，mine=我的声音（本机复刻） */
    var voiceMode: String
        get() = sp.getString("voiceMode", "default") ?: "default"
        set(v) = sp.edit().putString("voiceMode", v).apply()

    /** 我的声音：参考音频对应的原文 */
    var localRefText: String
        get() = sp.getString("localRefText", "") ?: ""
        set(v) = sp.edit().putString("localRefText", v).apply()

    val useLocalVoice: Boolean
        get() = voiceMode == "mine"

    /** 主播音色包当前选中的音色 ID */
    var anchorVoiceSid: Int
        get() = sp.getInt("anchorVoiceSid", 3)
        set(v) = sp.edit().putInt("anchorVoiceSid", v).apply()

    // ---- 评论联动 ----
    var commentSpeakEnabled: Boolean
        get() = sp.getBoolean("commentSpeakEnabled", true)
        set(v) = sp.edit().putBoolean("commentSpeakEnabled", v).apply()

    var liveUrl: String
        get() = sp.getString("liveUrl", "") ?: ""
        set(v) = sp.edit().putString("liveUrl", v).apply()

    /** 评论采集节点选择器：默认通用，特殊平台可改 */
    var commentSelector: String
        get() = sp.getString("commentSelector", "[class*=comment], [class*=danmu], .chat-item")
            ?: "[class*=comment], [class*=danmu], .chat-item"
        set(v) = sp.edit().putString("commentSelector", v).apply()

    /** 是否已自动下载过专业音色包（成功一次后不再重复拉取 180MB） */
    var anchorAutoDownloaded: Boolean
        get() = sp.getBoolean("anchorAutoDownloaded", false)
        set(v) = sp.edit().putBoolean("anchorAutoDownloaded", v).apply()

    /** 补充工作/产品信息后是否立即重新生成话术 */
    var autoRegen: Boolean
        get() = sp.getBoolean("autoRegen", true)
        set(v) = sp.edit().putBoolean("autoRegen", v).apply()

    /** 话术风格版本：prompt 改版后 +1，App 自动清掉旧风格 AI 原稿重新生成 */
    var scriptStyleVer: Int
        get() = sp.getInt("scriptStyleVer", 0)
        set(v) = sp.edit().putInt("scriptStyleVer", v).apply()

    /** 热更新：上次检查时间（6h 节流，失败也会记时间避免频繁打服务端） */
    var hotUpdateLastCheck: Long
        get() = sp.getLong("hotUpdateLastCheck", 0L)
        set(v) = sp.edit().putLong("hotUpdateLastCheck", v).apply()

    // ---- AI 陪播（麦克风 → ASR → AI 角色回复 → 播讲队列）----
    /** 陪播总开关 */
    var companionEnabled: Boolean
        get() = sp.getBoolean("companionEnabled", false)
        set(v) = sp.edit().putBoolean("companionEnabled", v).apply()

    /** 当前选中的陪播角色 id */
    var companionSceneId: String
        get() = sp.getString("companionSceneId", "old_friend") ?: "old_friend"
        set(v) = sp.edit().putString("companionSceneId", v).apply()

    /** 收音模式：push=长按说话，continuous=持续监听 */
    var companionMicMode: String
        get() = sp.getString("companionMicMode", "push") ?: "push"
        set(v) = sp.edit().putString("companionMicMode", v).apply()

    /** 火山语音 ASR API Key（与 TTS Key 分开；内置 Key 实测未开通 ASR，需用户填自己的） */
    var asrApiKey: String
        get() = sp.getString("asrApiKey", "") ?: ""
        set(v) = sp.edit().putString("asrApiKey", v).apply()

    /**
     * 阶段一陪播的 ASR 来源：local=端侧 SenseVoice（零 Key，默认）/ cloud=云端豆包 ASR（需开通 Key）。
     * 端到端模式（companionRealtimeMode）不走这里。
     * 默认 local：云端 Key 实测未开通（403），端侧是目前唯一开箱可用的链路。
     */
    var companionAsrSource: String
        get() = sp.getString("companionAsrSource", "local") ?: "local"
        set(v) = sp.edit().putString("companionAsrSource", v).apply()

    /** 端到端实时语音模式开关（阶段二：Seeduplex 3.0，语音进语音出） */
    var companionRealtimeMode: Boolean
        get() = sp.getBoolean("companionRealtimeMode", false)
        set(v) = sp.edit().putBoolean("companionRealtimeMode", v).apply()

    /** 端到端模式音色（豆包 speaker id；空则用默认 vv） */
    var realtimeVoice: String
        get() = sp.getString("realtimeVoice", "") ?: ""
        set(v) = sp.edit().putString("realtimeVoice", v).apply()

    /** 已在 WebView 登录并保存 cookie 的平台名（逗号分隔） */
    var loggedInPlatforms: String
        get() = sp.getString("loggedInPlatforms", "") ?: ""
        set(v) = sp.edit().putString("loggedInPlatforms", v).apply()

    /**
     * 视频号采集通道：默认走「网页扫码登录 + 原生协议采集」。
     * 只有用户在登录页主动点「无障碍兜底」才置 true；网页扫码成功时自动复位。
     */
    var vhUseRpaFallback: Boolean
        get() = sp.getBoolean("vhUseRpaFallback", false)
        set(v) = sp.edit().putBoolean("vhUseRpaFallback", v).apply()

    /** 每个平台的完整 cookie 快照（域名+路径+值），杀进程/重启后恢复用 */
    fun platformCookies(name: String): String =
        sp.getString("cookies_$name", "") ?: ""

    fun savePlatformCookies(name: String, cookies: String) =
        sp.edit().putString("cookies_$name", cookies)
            .putLong("cookieAt_$name", System.currentTimeMillis()).apply()

    /** cookie 快照时间：用于提示登录态可能过期 */
    fun cookieSavedAt(name: String): Long = sp.getLong("cookieAt_$name", 0L)

    fun isPlatformLoggedIn(name: String): Boolean =
        loggedInPlatforms.split(",").any { it == name } &&
            platformCookies(name).isNotBlank() // 有 cookie 快照才算真的登录，避免只点按钮的空标记

    fun markPlatformLoggedIn(name: String) {
        val set = loggedInPlatforms.split(",").filter { it.isNotBlank() }.toMutableSet()
        set.add(name)
        loggedInPlatforms = set.joinToString(",")
    }

    fun clearPlatformLoggedIn(name: String) {
        val set = loggedInPlatforms.split(",").filter { it.isNotBlank() && it != name }.toMutableSet()
        loggedInPlatforms = set.joinToString(",")
        sp.edit().remove("cookies_$name").remove("cookieAt_$name").apply()
    }

    // ---- 局域网评论中继（PC 采集器推评论进来，App 只负责接收）----
    /** 中继模式总开关：开启后不再需要手机登录任何平台，直接消费局域网服务 */
    var relayEnabled: Boolean
        get() = sp.getBoolean("relayEnabled", false)
        set(v) = sp.edit().putBoolean("relayEnabled", v).apply()

    /** 中继取数方式：sse=等待推送（主通道），poll=定时拉取（兜底/对账） */
    var relayMode: String
        get() = sp.getString("relayMode", "sse") ?: "sse"
        set(v) = sp.edit().putString("relayMode", v).apply()

    /** 中继服务地址，形如 192.168.1.10:18765；界面展示用，同时用于扫描回填 */
    var relayHost: String
        get() = sp.getString("relayHost", "") ?: ""
        set(v) = sp.edit().putString("relayHost", v).apply()

    /** 中继访问密码：默认 123456，可修改 */
    var relayPassword: String
        get() = sp.getString("relayPassword", "123456") ?: "123456"
        set(v) = sp.edit().putString("relayPassword", v).apply()

    /** 最近一次扫描到的候选服务（供界面提示） */
    var relayLastFound: String
        get() = sp.getString("relayLastFound", "") ?: ""
        set(v) = sp.edit().putString("relayLastFound", v).apply()

    // ---- 直播平台 / 开播配置（逐字段对齐反编译：Lz2/i;、Lz2/l;、X2/N + H2/Q）----
    /** 当前开播平台显示名，取值见 LiveBroadcast.PLATFORMS（默认枚举第 0 项） */
    var livePlatform: String
        get() = sp.getString("livePlatform", LiveBroadcast.PLATFORMS[0].name)
            ?: LiveBroadcast.PLATFORMS[0].name
        set(v) = sp.edit().putString("livePlatform", v).apply()

    /** 播放模式索引，取值见 LiveBroadcast.PLAY_MODES（z2.1/l.smali） */
    var livePlayMode: Int
        get() = sp.getInt("livePlayMode", 0).coerceIn(0, LiveBroadcast.PLAY_MODES.size - 1)
        set(v) = sp.edit().putInt("livePlayMode", v.coerceIn(0, LiveBroadcast.PLAY_MODES.size - 1)).apply()

    /** 直播链接是否记住（原版 N.l / LiveConfig.urlPersisted，默认 true） */
    var liveUrlPersisted: Boolean
        get() = sp.getBoolean("liveUrlPersisted", true)
        set(v) = sp.edit().putBoolean("liveUrlPersisted", v).apply()

    /**
     * 多模型轮播（原版 talentSlots.size > 1）。
     * 每个槽位独立时长见 [liveSlot1Minutes] / [liveSlot2Minutes]（TalentSlot.durationMinutes）。
     */
    var liveMultiModel: Boolean
        get() = sp.getBoolean("liveMultiModel", false)
        set(v) = sp.edit().putBoolean("liveMultiModel", v).apply()

    /** 槽位 1 播放时长（分钟），0=未设置 */
    var liveSlot1Minutes: Int
        get() = sp.getInt("liveSlot1Minutes", 0)
        set(v) = sp.edit().putInt("liveSlot1Minutes", v.coerceIn(0, 120)).apply()

    /** 槽位 2 播放时长（分钟），0=未设置 */
    var liveSlot2Minutes: Int
        get() = sp.getInt("liveSlot2Minutes", 0)
        set(v) = sp.edit().putInt("liveSlot2Minutes", v.coerceIn(0, 120)).apply()

    /** 槽位 1 主播模型 id，0=未选择 */
    var liveTalentId: Int
        get() = sp.getInt("liveTalentId", 0)
        set(v) = sp.edit().putInt("liveTalentId", v).apply()

    /** 槽位 2 主播模型 id，0=未选择 */
    var liveTalentId2: Int
        get() = sp.getInt("liveTalentId2", 0)
        set(v) = sp.edit().putInt("liveTalentId2", v).apply()

    /** 副播音色 id（LiveConfig.subVoiceCharacterId，0=未选择） */
    var liveSubVoiceId: Int
        get() = sp.getInt("liveSubVoiceId", 0)
        set(v) = sp.edit().putInt("liveSubVoiceId", v).apply()

    /** 个性化：称呼后缀词条（原版 nicknameSuffix 列表，逗号分隔存储） */
    var liveNickSuffixes: String
        get() = sp.getString("liveNickSuffixes", "") ?: ""
        set(v) = sp.edit().putString("liveNickSuffixes", v).apply()

    /** 个性化：忽略用户词条（原版 ignoreNickname 列表，逗号分隔存储） */
    var liveIgnoreNicks: String
        get() = sp.getString("liveIgnoreNicks", "") ?: ""
        set(v) = sp.edit().putString("liveIgnoreNicks", v).apply()

    fun nickSuffixList(): List<String> = liveNickSuffixes.split(',').map { it.trim() }.filter { it.isNotEmpty() }

    fun ignoreNickList(): List<String> = liveIgnoreNicks.split(',').map { it.trim() }.filter { it.isNotEmpty() }

    /** 功能「语音」开关（LiveConfig.isGuideVoice/isReplyVoice/…），默认全关 */
    fun isVoiceOn(key: String): Boolean = sp.getBoolean("featVoice_$key", false)

    fun setVoiceOn(key: String, on: Boolean) = sp.edit().putBoolean("featVoice_$key", on).apply()

    /** 功能「文字」开关（LiveConfig.isGuideText/isReplyText/…），默认全关 */
    fun isTextOn(key: String): Boolean = sp.getBoolean("featText_$key", false)

    fun setTextOn(key: String, on: Boolean) = sp.edit().putBoolean("featText_$key", on).apply()

    /** 功能是否开启过（语音或文字任一开），供直播页摘要展示 */
    fun featureOn(key: String, def: Boolean): Boolean =
        sp.getBoolean("feat_$key", def) || isVoiceOn(key) || isTextOn(key)

    fun setFeatureOn(key: String, on: Boolean) = sp.edit().putBoolean("feat_$key", on).apply()

    /** 功能间隔秒数，key 见 LiveBroadcast.FEATURES */
    fun featureInterval(key: String, def: Int): Int = sp.getInt("featInt_$key", def)

    fun setFeatureInterval(key: String, sec: Int) =
        sp.edit().putInt("featInt_$key", sec.coerceIn(5, 3600)).apply()
}
