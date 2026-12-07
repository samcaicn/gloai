package com.tuptup.speech.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

/**
 * 导播台直播间配置。镜像「导播台」StudioLiveFragment 的可编辑项：
 * 组件图层 / 背景 / 语音 / 音乐 / 时长 / 回复 / 弹窗 / 封面 / 平台 / 安全区 / 清屏 / 画布比例 / 定时发布。
 * 用 JSON 存本机 SharedPreferences —— 不进 Room，避免改 schema 触发迁移。
 */
data class StudioLayer(
    val id: String = UUID.randomUUID().toString().take(8),
    val type: String = "camera",       // camera / video / image / digital
    val name: String = "相机1",
    val locked: Boolean = false,
    val visible: Boolean = true,
    val path: String = "",
    val x: Float = 0.5f,               // 相对画布中心 0..1
    val y: Float = 0.5f,
    val scale: Float = 1f,
    val alpha: Float = 1f
) {
    fun toJson() = JSONObject().apply {
        put("id", id); put("type", type); put("name", name)
        put("locked", locked); put("visible", visible); put("path", path)
        put("x", x.toDouble()); put("y", y.toDouble())
        put("scale", scale.toDouble()); put("alpha", alpha.toDouble())
    }

    companion object {
        fun from(o: JSONObject) = StudioLayer(
            id = o.optString("id", UUID.randomUUID().toString().take(8)),
            type = o.optString("type", "camera"),
            name = o.optString("name", "图层"),
            locked = o.optBoolean("locked", false),
            visible = o.optBoolean("visible", true),
            path = o.optString("path", ""),
            x = o.optDouble("x", 0.5).toFloat(),
            y = o.optDouble("y", 0.5).toFloat(),
            scale = o.optDouble("scale", 1.0).toFloat(),
            alpha = o.optDouble("alpha", 1.0).toFloat()
        )
    }
}

data class VoiceItem(
    val id: Long = 0L,
    val text: String = "",
    val durationSec: Int = 0,
    val fromScript: Boolean = true
) {
    fun toJson() = JSONObject().apply {
        put("id", id); put("text", text); put("durationSec", durationSec); put("fromScript", fromScript)
    }
    companion object {
        fun from(o: JSONObject) = VoiceItem(
            id = o.optLong("id"), text = o.optString("text"),
            durationSec = o.optInt("durationSec"), fromScript = o.optBoolean("fromScript", true)
        )
    }
}

data class MusicItem(
    val name: String = "",
    val path: String = "",
    val durationSec: Int = 0
) {
    fun toJson() = JSONObject().apply {
        put("name", name); put("path", path); put("durationSec", durationSec)
    }
    companion object {
        fun from(o: JSONObject) = MusicItem(
            name = o.optString("name"), path = o.optString("path"),
            durationSec = o.optInt("durationSec")
        )
    }
}

data class StudioRoom(
    var id: String = UUID.randomUUID().toString().take(8),
    var name: String = "我的直播间-${UUID.randomUUID().toString().take(4)}",
    var platform: String = "全平台",
    var coverPath: String = "",
    var canvasRatio: String = "9:16",     // 9:16 / 16:9 / 1:1
    var layers: MutableList<StudioLayer> = mutableListOf(StudioLayer(type = "camera", name = "相机1")),
    var backgroundPath: String = "",
    var voiceItems: MutableList<VoiceItem> = mutableListOf(),
    var voiceOrder: String = "sequential",   // sequential / random
    var voiceVolume: Int = 100,
    var musicVolume: Int = 100,              // 背景音乐音量独立于语音音量
    var musicItems: MutableList<MusicItem> = mutableListOf(),
    var durationMode: String = "custom",     // material / custom
    var customDurationMin: Int = 60,
    var replySource: String = "local",       // local / cloud
    var popupByList: Boolean = false,
    var popupByTime: Boolean = false,
    var showSafeArea: Boolean = false,
    var clearScreen: Boolean = false,
    var timedStartAt: Long = 0L
) {
    fun toJson() = JSONObject().apply {
        put("id", id); put("name", name); put("platform", platform)
        put("coverPath", coverPath); put("canvasRatio", canvasRatio)
        put("layers", JSONArray().apply { layers.forEach { put(it.toJson()) } })
        put("backgroundPath", backgroundPath)
        put("voiceItems", JSONArray().apply { voiceItems.forEach { put(it.toJson()) } })
        put("voiceOrder", voiceOrder); put("voiceVolume", voiceVolume)
        put("musicVolume", musicVolume)
        put("musicItems", JSONArray().apply { musicItems.forEach { put(it.toJson()) } })
        put("durationMode", durationMode); put("customDurationMin", customDurationMin)
        put("replySource", replySource)
        put("popupByList", popupByList); put("popupByTime", popupByTime)
        put("showSafeArea", showSafeArea); put("clearScreen", clearScreen)
        put("timedStartAt", timedStartAt)
    }

    companion object {
        fun from(o: JSONObject) = StudioRoom().apply {
            id = o.optString("id", UUID.randomUUID().toString().take(8))
            name = o.optString("name", "我的直播间")
            platform = o.optString("platform", "全平台")
            coverPath = o.optString("coverPath", "")
            canvasRatio = o.optString("canvasRatio", "9:16")
            val la = o.optJSONArray("layers")
            layers = if (la == null || la.length() == 0) mutableListOf(StudioLayer(type = "camera", name = "相机1"))
            else mutableListOf<StudioLayer>().apply { for (i in 0 until la.length()) add(StudioLayer.from(la.getJSONObject(i))) }
            backgroundPath = o.optString("backgroundPath", "")
            val va = o.optJSONArray("voiceItems")
            voiceItems = if (va == null) mutableListOf()
            else mutableListOf<VoiceItem>().apply { for (i in 0 until va.length()) add(VoiceItem.from(va.getJSONObject(i))) }
            voiceOrder = o.optString("voiceOrder", "sequential")
            voiceVolume = o.optInt("voiceVolume", 100)
            musicVolume = o.optInt("musicVolume", 100)
            val ma = o.optJSONArray("musicItems")
            musicItems = if (ma == null) mutableListOf()
            else mutableListOf<MusicItem>().apply { for (i in 0 until ma.length()) add(MusicItem.from(ma.getJSONObject(i))) }
            durationMode = o.optString("durationMode", "custom")
            customDurationMin = o.optInt("customDurationMin", 60)
            replySource = o.optString("replySource", "local")
            popupByList = o.optBoolean("popupByList", false)
            popupByTime = o.optBoolean("popupByTime", false)
            showSafeArea = o.optBoolean("showSafeArea", false)
            clearScreen = o.optBoolean("clearScreen", false)
            timedStartAt = o.optLong("timedStartAt", 0L)
        }
    }
}

/** 直播间配置本机存储：一个房间一份 JSON；首页只读当前房间。 */
class StudioStore(ctx: Context) {
    private val sp = ctx.applicationContext.getSharedPreferences("studio_room", Context.MODE_PRIVATE)

    fun load(): StudioRoom {
        val raw = sp.getString("room", "") ?: ""
        return if (raw.isBlank()) StudioRoom()
        else runCatching { StudioRoom.from(JSONObject(raw)) }.getOrDefault(StudioRoom())
    }

    fun save(room: StudioRoom) {
        sp.edit().putString("room", room.toJson().toString()).apply()
    }

    fun clear() = sp.edit().remove("room").apply()
}
