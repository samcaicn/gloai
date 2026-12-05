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

    // 内置 AI 网关：默认免设置即可用；用户填入自己的配置则覆盖。
    // 空白也回退内置，兼容早期版本在 SharedPreferences 里残留的空字符串。
    var apiBase: String
        get() = sp.getString("apiBase", "")?.takeIf { it.isNotBlank() } ?: BUILTIN_API_BASE
        set(v) = sp.edit().putString("apiBase", v).apply()

    var apiKey: String
        get() = sp.getString("apiKey", "")?.takeIf { it.isNotBlank() } ?: BUILTIN_API_KEY
        set(v) = sp.edit().putString("apiKey", v).apply()

    var apiModel: String
        get() = sp.getString("apiModel", "")?.takeIf { it.isNotBlank() } ?: BUILTIN_API_MODEL
        set(v) = sp.edit().putString("apiModel", v).apply()

    val apiConfigured: Boolean
        get() = apiBase.isNotBlank() && apiKey.isNotBlank() && apiModel.isNotBlank()

    companion object {
        /** 热更新代理（独立 Pages Worker，大陆可达；token 只在服务端） */
        const val HOT_UPDATE_BASE = "https://kuaizhibo-update.pages.dev"

        const val BUILTIN_API_BASE = "https://aiapi.tuptup.top/v1"
        const val BUILTIN_API_KEY = "sk-BBVvCQz8paR63jmgDpzwattVCxfi"
        const val BUILTIN_API_MODEL = "Auto"
        /**
         * 豆包语音合成 3.0 的 API Key（语音控制台，UUID 格式，非方舟 ark-）。
         * 当前阶段内置免用户设置；正式发版迁到 CF Worker 中转（App 只带 Worker 地址），
         * 避免反编译拿到厂商密钥。用户若自行填入 Key 则覆盖此默认值。
         */
        const val BUILTIN_DOUBAO_KEY = "449b9cbd-d651-40b8-8685-c9482439c27e"
    }

    /** 豆包 TTS API Key：内置默认，用户可填自己的覆盖 */
    var doubaoApiKey: String
        get() = sp.getString("doubaoApiKey", "")?.takeIf { it.isNotBlank() } ?: BUILTIN_DOUBAO_KEY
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
}
