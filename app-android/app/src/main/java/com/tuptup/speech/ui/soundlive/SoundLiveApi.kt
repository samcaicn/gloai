package com.tuptup.speech.ui.soundlive

import android.content.Context
import com.tuptup.speech.device.DeviceAuth
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

/**
 * soundlive 复刻界面数据层：全部走 kuai-zhibo.pages.dev 的 ealive 兼容层。
 * 请求头使用 `token`（非 Bearer），响应契约 {code:1/0, msg, time, data}。
 */
object SoundLiveApi {

    private const val BASE = "https://kuai-zhibo.pages.dev"

    data class Voice(
        val id: Int = 0,
        val name: String = "",
        val dialect: String = "普通话",
        val voice: String = "",
        val demoUrl: String = "",
        val refText: String = "",
        val avatar: String = "",
        val isActive: Int = 1,
    )

    data class Score(
        val id: Int = 0,
        val date: String = "",
        val score: Int = 0,
        val memo: String = "",
    )

    data class Talent(
        val id: Int = 0,
        val title: String = "",
        val content: String = "",
        val voiceCharacterId: Int = 0,
        val faq: String = "",
        val guide: String = "",
        val popup: String = "",
    )

    /** 统一 POST，返回 (成功, data)；失败原因在 msg。timeoutMs 用于复刻等长耗时上游调用 */
    suspend fun post(ctx: Context, path: String, body: JSONObject = JSONObject(), timeoutMs: Int = 25_000): Triple<Boolean, String, Any?> =
        withContext(Dispatchers.IO) {
            val acc = DeviceAuth.ensureToken(ctx) ?: return@withContext Triple(false, "设备登录中，请稍候", null)
            try {
                val conn = URL(BASE + path).openConnection() as HttpURLConnection
                conn.requestMethod = "POST"
                conn.connectTimeout = 10_000
                conn.readTimeout = timeoutMs
                conn.setRequestProperty("token", acc.token)
                conn.setRequestProperty("Content-Type", "application/json; charset=utf-8")
                conn.doOutput = true
                conn.outputStream.use { it.write(body.toString().toByteArray()) }
                val http = conn.responseCode
                val text = (if (http in 200..299) conn.inputStream else conn.errorStream)
                    ?.bufferedReader()?.readText() ?: ""
                if (http !in 200..299) return@withContext Triple(false, "网络异常 http=$http", null)
                val root = JSONObject(text)
                val ok = root.optInt("code", 0) == 1
                Triple(ok, root.optString("msg", ""), root.opt("data"))
            } catch (e: Exception) {
                Triple(false, e.message ?: "网络错误", null)
            }
        }

    private fun asArray(data: Any?): JSONArray = when (data) {
        is JSONArray -> data
        is JSONObject -> JSONArray().put(data)
        else -> JSONArray()
    }

    /**
     * 原版权面用 POST form（@Field）的接口走这里，与上面的 JSON 版分开。
     * 见 com.metal.ealive.core.network.b0（smali: core/network/b0.smali）。
     */
    private suspend fun postForm(
        ctx: Context, path: String, fields: Map<String, String>,
    ): Triple<Boolean, String, Any?> = withContext(Dispatchers.IO) {
        val acc = DeviceAuth.ensureToken(ctx) ?: return@withContext Triple(false, "设备登录中，请稍候", null)
        try {
            val body = fields.entries.joinToString("&") {
                "${URLEncoder.encode(it.key, "UTF-8")}=${URLEncoder.encode(it.value, "UTF-8")}"
            }
            val conn = URL(BASE + path).openConnection() as HttpURLConnection
            conn.requestMethod = "POST"
            conn.connectTimeout = 10_000
            conn.readTimeout = 25_000
            conn.setRequestProperty("token", acc.token)
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8")
            conn.doOutput = true
            conn.outputStream.use { it.write(body.toByteArray()) }
            val http = conn.responseCode
            val text = (if (http in 200..299) conn.inputStream else conn.errorStream)
                ?.bufferedReader()?.readText() ?: ""
            if (http !in 200..299) return@withContext Triple(false, "网络异常 http=$http", null)
            val root = JSONObject(text)
            Triple(root.optInt("code", 0) == 1, root.optString("msg", ""), root.opt("data"))
        } catch (e: Exception) {
            Triple(false, e.message ?: "网络错误", null)
        }
    }

    /** api/ealive.live/platform_script 的返回体（NetworkPlatformScript：platformJs + url） */
    data class PlatformScript(val platformJs: String = "", val url: String = "")

    /** 按平台拉取云端解析脚本与落地页（原版 b0.a，入参 platform） */
    suspend fun platformScript(ctx: Context, platform: String): PlatformScript? {
        val (ok, _, data) = postForm(ctx, "/api/ealive.live/platform_script", mapOf("platform" to platform))
        val o = data as? JSONObject ?: return null
        return if (ok) PlatformScript(o.optString("platformJs"), o.optString("url")) else null
    }

    /** 上报直播页 DOM 快照（原版 b0.b，入参 platform / url / html） */
    suspend fun domSnapshot(ctx: Context, platform: String, url: String, html: String): Boolean =
        postForm(ctx, "/api/ealive.live/domSnapshot",
            mapOf("platform" to platform, "url" to url, "html" to html)).first

    /** 账号信息：score = 剩余可合成字符，expires_in = 剩余秒数 */
    suspend fun userInfo(ctx: Context): JSONObject? {
        val (ok, _, data) = post(ctx, "/api/ealive.user/info")
        return if (ok && data is JSONObject) data else null
    }

    suspend fun officialVoices(ctx: Context): List<Voice> {
        val (ok, _, data) = post(ctx, "/api/ealive.voice_character/index")
        return if (ok) asArray(data).toVoices() else emptyList()
    }

    /** 我的克隆音色：直接读服务端（保证新增/删除/改名即时生效） */
    suspend fun myClones(ctx: Context): List<Voice> {
        val (ok, _, data) = post(ctx, "/api/ealive.voice_character/getCloneVoices")
        return if (ok) asArray(data).toVoices() else emptyList()
    }

    /** 修改克隆音色的参考文本（服务端会用新文本重新合成试听，耗时较长） */
    suspend fun updateCloneRefText(ctx: Context, id: Int, refText: String): Pair<Boolean, String> {
        val body = JSONObject().put("id", id).put("ref_text", refText)
        val (ok, msg, _) = post(ctx, "/api/ealive.voice_character/updateRefText", body, timeoutMs = 90_000)
        return ok to (msg.ifBlank { if (ok) "已更新" else "更新失败" })
    }

    /** 重命名克隆音色（无专用接口时复用保存接口） */
    suspend fun renameClone(ctx: Context, id: Int, name: String, refText: String): Pair<Boolean, String> {
        val body = JSONObject().put("id", id).put("title", name).put("name", name)
            .put("ref_text", refText)
        val (ok, msg, _) = post(ctx, "/api/ealive.voice_character/saveCloneVoice", body)
        return ok to (if (ok) "已改名" else msg.ifBlank { "操作失败" })
    }

    suspend fun scoreRecords(ctx: Context): List<Score> {
        val arr = DeviceAuth.scoreRecords(ctx) ?: return emptyList()
        return (0 until arr.length()).map { i ->
            val o = arr.optJSONObject(i) ?: JSONObject()
            Score(o.optInt("id"), o.optString("date"), o.optInt("score"), o.optString("memo"))
        }
    }

    suspend fun talents(ctx: Context): List<Talent> {
        val (ok, _, data) = post(ctx, "/api/ealive.talent/index")
        return if (ok) asArray(data).toTalents() else emptyList()
    }

    suspend fun saveTalent(ctx: Context, t: Talent): Triple<Boolean, String, Int> {
        // 分段话术：按行拆成数组，与服务端 syncSegments 生成对应段落
        val lines = t.content.split('\n').map { it.trim() }.filter { it.isNotEmpty() }
            .ifEmpty { listOf("") }
        val body = JSONObject().apply {
            put("title", t.title)
            put("content_lines", JSONArray(lines))
            put("raw_content", t.content)
            put("voice_character_id", t.voiceCharacterId)
            // guide/popup/faq 均为「每行一条」的多行文本，服务端按数组存
            put("guide", JSONArray(linesOf(t.guide)))
            put("popup", JSONArray(linesOf(t.popup)))
            put("faq", JSONArray(linesOf(t.faq)))
        }
        val path = if (t.id > 0) "/api/ealive.talent/edit" else "/api/ealive.talent/create"
        if (t.id > 0) body.put("id", t.id)
        val (ok, msg, data) = post(ctx, path, body)
        return Triple(ok, msg, (data as? JSONObject)?.optInt("id", t.id) ?: t.id)
    }

    suspend fun deleteTalent(ctx: Context, id: Int): Boolean =
        post(ctx, "/api/ealive.talent/delete", JSONObject().put("id", id)).first

    suspend fun activateCard(ctx: Context, code: String): Pair<Boolean, String> {
        val (ok, msg, _) = post(ctx, "/api/ealive.user/activateCard", JSONObject().put("code", code.trim()))
        return ok to (if (ok) "兑换成功，算力已到账" else msg.ifBlank { "兑换失败" })
    }

    suspend fun previewClone(ctx: Context, dialect: String, refUrl: String, refText: String): Triple<Boolean, String, JSONObject?> {
        val body = JSONObject().apply {
            put("dialect", dialect)
            put("ref_voice_src", refUrl)
            put("ref_text", refText)
        }
        // 复刻训练 + 试听合成，上游可达数十秒
        val (ok, msg, data) = post(ctx, "/api/ealive.voice_character/previewCloneVoice", body, timeoutMs = 120_000)
        return Triple(ok, msg, data as? JSONObject)
    }

    suspend fun saveClone(ctx: Context, name: String, dialect: String, refUrl: String,
                          refText: String, trialToken: String, voice: String): Pair<Boolean, String> {
        val body = JSONObject().apply {
            put("title", name); put("name", name); put("dialect", dialect)
            put("ref_voice_src", refUrl); put("ref_text", refText)
            put("trial_token", trialToken); put("voice", voice)
        }
        val (ok, msg, _) = post(ctx, "/api/ealive.voice_character/saveCloneVoice", body, timeoutMs = 60_000)
        return ok to (if (ok) "已保存" else msg.ifBlank { "保存失败" })
    }

    suspend fun deleteClone(ctx: Context, id: Int): Boolean =
        post(ctx, "/api/ealive.voice_character/deleteCloneVoice", JSONObject().put("id", id)).first

    suspend fun feedback(ctx: Context, content: String): Pair<Boolean, String> {
        val (ok, msg, _) = post(ctx, "/api/ealive.feedback/add", JSONObject().put("content", content))
        return ok to (if (ok) "已收到反馈，谢谢" else msg.ifBlank { "提交失败" })
    }

    /** 上传参考音频：raw POST，Worker 上限 700KB，返回可访问 URL */
    suspend fun uploadAudio(ctx: Context, uri: android.net.Uri): Pair<Boolean, String> = withContext(Dispatchers.IO) {
        val acc = DeviceAuth.ensureToken(ctx) ?: return@withContext false to "设备登录中"
        try {
            val bytes = ctx.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                ?: return@withContext false to "读取音频失败"
            if (bytes.size > 700 * 1024) return@withContext false to "音频不能超过 700KB"
            val conn = URL("$BASE/api/common/upload").openConnection() as HttpURLConnection
            conn.requestMethod = "POST"
            conn.connectTimeout = 10_000; conn.readTimeout = 30_000
            conn.setRequestProperty("token", acc.token)
            conn.setRequestProperty("Content-Type", "audio/mpeg")
            conn.doOutput = true
            conn.outputStream.use { it.write(bytes) }
            val http = conn.responseCode
            val text = (if (http in 200..299) conn.inputStream else conn.errorStream)
                ?.bufferedReader()?.readText() ?: ""
            val root = JSONObject(text)
            if (root.optInt("code", 0) == 1) {
                val d = root.optJSONObject("data")
                true to (d?.optString("fullurl", d.optString("url")) ?: "")
            } else false to root.optString("msg", "上传失败")
        } catch (e: Exception) {
            false to (e.message ?: "上传异常")
        }
    }

    /** 直接上传字节（录音等场景），返回可访问 URL */
    suspend fun uploadBytes(ctx: Context, bytes: ByteArray, filename: String, mime: String): Pair<Boolean, String> =
        withContext(Dispatchers.IO) {
            val acc = DeviceAuth.ensureToken(ctx) ?: return@withContext false to "设备登录中"
            try {
                if (bytes.size > 700 * 1024) return@withContext false to "音频不能超过 700KB"
                val conn = URL("$BASE/api/common/upload").openConnection() as HttpURLConnection
                conn.requestMethod = "POST"
                conn.connectTimeout = 10_000; conn.readTimeout = 30_000
                conn.setRequestProperty("token", acc.token)
                conn.setRequestProperty("Content-Type", mime.ifBlank { "audio/wav" })
                conn.doOutput = true
                conn.outputStream.use { it.write(bytes) }
                val http = conn.responseCode
                val text = (if (http in 200..299) conn.inputStream else conn.errorStream)
                    ?.bufferedReader()?.readText() ?: ""
                val root = JSONObject(text)
                if (root.optInt("code", 0) == 1) {
                    val d = root.optJSONObject("data")
                    true to (d?.optString("fullurl", d.optString("url")) ?: "")
                } else false to root.optString("msg", "上传失败")
            } catch (e: Exception) {
                false to (e.message ?: "上传异常")
            }
        }

    /** 16kHz / 16bit / 单声道 PCM 打包成 WAV（DashScope 复刻可直接用） */
    fun pcmToWav(pcm: ByteArray, sampleRate: Int = 16000): ByteArray {
        val header = ByteArray(44)
        val totalDataLen = pcm.size + 36
        fun put(off: Int, v: Int) { header[off] = (v and 0xff).toByte(); header[off + 1] = ((v shr 8) and 0xff).toByte(); header[off + 2] = ((v shr 16) and 0xff).toByte(); header[off + 3] = ((v shr 24) and 0xff).toByte() }
        fun putStr(off: Int, s: String) { s.toByteArray(Charsets.US_ASCII).copyInto(header, off) }
        putStr(0, "RIFF"); put(4, totalDataLen); putStr(8, "WAVE"); putStr(12, "fmt ")
        put(16, 16); put(20, 1); put(22, 1); put(24, sampleRate); put(28, sampleRate * 2)
        put(32, 2); put(34, 16); putStr(36, "data"); put(40, pcm.size)
        return header + pcm
    }

    suspend fun appVersion(ctx: Context): String {
        val (ok, _, data) = post(ctx, "/api/ealive.app/getVersion")
        return if (ok && data is JSONObject) data.optString("version", data.optString("version_name", "v317")) else "v317"
    }

    private fun JSONArray.toVoices(): List<Voice> = (0 until length()).mapNotNull { i ->
        val o = optJSONObject(i) ?: return@mapNotNull null
        Voice(
            id = o.optInt("id"),
            name = o.optString("name"),
            dialect = o.optString("dialect_name", o.optString("dialect", "普通话")),
            voice = o.optString("voice", o.optString("ali_voice_id")),
            demoUrl = o.optString("demo_url"),
            refText = o.optString("ref_text"),
            avatar = o.optString("avatar").trim(),
            isActive = o.optInt("is_active", 1),
        )
    }

    private fun linesOf(s: String): List<String> =
        s.split('\n').map { it.trim() }.filter { it.isNotEmpty() }.ifEmpty { listOf("") }

    /**
     * 服务端 talentRow 的 faq 是 [{ask,answer}] 对象数组，guide/popup 是字符串数组，
     * 统一还原成 App 内的「每行一条」文本（FAQ 行格式：问题=答案）。
     */
    private fun anyToListString(v: Any?): String {
        if (v == null || v == JSONObject.NULL) return ""
        val arr = when (v) {
            is JSONArray -> v
            is String -> if (v.isBlank()) return "" else runCatching { JSONArray(v) }.getOrNull() ?: return v.trim()
            else -> return v.toString().trim()
        }
        return (0 until arr.length()).joinToString("\n") { i ->
            when (val el = arr.opt(i)) {
                is JSONObject -> {
                    val ask = el.optString("ask", el.optString("question", "")).trim()
                    val ans = el.optString("answer", el.optString("reply", "")).trim()
                    if (ask.isEmpty() && ans.isEmpty()) "" else "$ask=$ans"
                }
                else -> arr.optString(i, "").trim()
            }
        }.trim()
    }

    private fun JSONArray.toTalents(): List<Talent> = (0 until length()).mapNotNull { i ->
        val o = optJSONObject(i) ?: return@mapNotNull null
        Talent(
            id = o.optInt("id"),
            title = o.optString("title"),
            content = o.optString("content", ""),
            voiceCharacterId = o.optInt("voice_character_id"),
            faq = anyToListString(o.opt("faq")),
            guide = anyToListString(o.opt("guide")),
            popup = anyToListString(o.opt("popup")),
        )
    }
}
