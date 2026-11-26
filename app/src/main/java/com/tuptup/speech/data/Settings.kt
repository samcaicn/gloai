package com.tuptup.speech.data

import android.content.Context

/** 本机配置：店铺/产品背景、文本 API、播讲与决策开关。
 *  全部存 SharedPreferences，不上传、不依赖账号。 */
class Settings(ctx: Context) {
    private val sp = ctx.applicationContext.getSharedPreferences("tuptup_speech", Context.MODE_PRIVATE)

    var shopName: String
        get() = sp.getString("shopName", "") ?: ""
        set(v) = sp.edit().putString("shopName", v).apply()

    var shopLocation: String
        get() = sp.getString("shopLocation", "") ?: ""
        set(v) = sp.edit().putString("shopLocation", v).apply()

    var shopFeatures: String
        get() = sp.getString("shopFeatures", "") ?: ""
        set(v) = sp.edit().putString("shopFeatures", v).apply()

    var city: String
        get() = sp.getString("city", "郑州") ?: "郑州"
        set(v) = sp.edit().putString("city", v).apply()

    var apiBase: String
        get() = sp.getString("apiBase", "") ?: ""
        set(v) = sp.edit().putString("apiBase", v).apply()

    var apiKey: String
        get() = sp.getString("apiKey", "") ?: ""
        set(v) = sp.edit().putString("apiKey", v).apply()

    var apiModel: String
        get() = sp.getString("apiModel", "") ?: ""
        set(v) = sp.edit().putString("apiModel", v).apply()

    val apiConfigured: Boolean
        get() = apiBase.isNotBlank() && apiKey.isNotBlank() && apiModel.isNotBlank()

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

    var jevEnabled: Boolean
        get() = sp.getBoolean("jevEnabled", true)
        set(v) = sp.edit().putBoolean("jevEnabled", v).apply()

    // ---- 声音复刻（Fish Audio）----
    var fishApiKey: String
        get() = sp.getString("fishApiKey", "") ?: ""
        set(v) = sp.edit().putString("fishApiKey", v).apply()

    var fishVoiceId: String
        get() = sp.getString("fishVoiceId", "") ?: ""
        set(v) = sp.edit().putString("fishVoiceId", v).apply()

    var fishModel: String
        get() = sp.getString("fishModel", "s2.1-pro-free") ?: "s2.1-pro-free"
        set(v) = sp.edit().putString("fishModel", v).apply()

    var cloneTranscript: String
        get() = sp.getString("cloneTranscript", "大家好，我是主播，欢迎来到直播间，今天给大家介绍我们的产品。")
            ?: "大家好，我是主播，欢迎来到直播间，今天给大家介绍我们的产品。"
        set(v) = sp.edit().putString("cloneTranscript", v).apply()

    var cloneSamplePath: String
        get() = sp.getString("cloneSamplePath", "") ?: ""
        set(v) = sp.edit().putString("cloneSamplePath", v).apply()

    val cloneReady: Boolean
        get() = fishApiKey.isNotBlank() && fishVoiceId.isNotBlank()

    /** 音色模式：default=系统/在线默认音色，clone=云端 Fish 复刻，local=端侧 ZipVoice 克隆 */
    var voiceMode: String
        get() = sp.getString("voiceMode", "default") ?: "default"
        set(v) = sp.edit().putString("voiceMode", v).apply()

    /** 端侧克隆：参考音频对应的原文，ZipVoice 用它对齐音色 */
    var localRefText: String
        get() = sp.getString("localRefText", "") ?: ""
        set(v) = sp.edit().putString("localRefText", v).apply()

    val useLocalVoice: Boolean
        get() = voiceMode == "local"

    val useCloneVoice: Boolean
        get() = voiceMode == "clone" && cloneReady

    // ---- 评论联动 ----
    var commentSpeakEnabled: Boolean
        get() = sp.getBoolean("commentSpeakEnabled", false)
        set(v) = sp.edit().putBoolean("commentSpeakEnabled", v).apply()

    var commentAutoReplyEnabled: Boolean
        get() = sp.getBoolean("commentAutoReplyEnabled", true)
        set(v) = sp.edit().putBoolean("commentAutoReplyEnabled", v).apply()

    var commentSelector: String
        get() = sp.getString("commentSelector", "[class*=comment], [class*=danmu], .chat-item") ?: "[class*=comment], [class*=danmu], .chat-item"
        set(v) = sp.edit().putString("commentSelector", v).apply()

    var liveUrl: String
        get() = sp.getString("liveUrl", "") ?: ""
        set(v) = sp.edit().putString("liveUrl", v).apply()
}
