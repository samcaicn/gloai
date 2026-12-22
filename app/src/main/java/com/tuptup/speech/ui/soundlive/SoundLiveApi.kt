package com.tuptup.speech.ui.soundlive

import android.content.Context
import com.tuptup.speech.device.DeviceAuth
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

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

    /** 统一 POST，返回 (成功, data)；失败原因在 msg */
    suspend fun post(ctx: Context, path: String, body: JSONObject = JSONObject()): Triple<Boolean, String, Any?> =
        withContext(Dispatchers.IO) {
            val acc = DeviceAuth.ensureToken(ctx) ?: return@withContext Triple(false, "设备登录中，请稍候", null)
            try {
                val conn = URL(BASE + path).openConnection() as HttpURLConnection
                conn.requestMethod = "POST"
                conn.connectTimeout = 10_000
                conn.readTimeout = 25_000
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

    /** 账号信息：score = 剩余可合成字符，expires_in = 剩余秒数 */
    suspend fun userInfo(ctx: Context): JSONObject? {
        val (ok, _, data) = post(ctx, "/api/ealive.user/info")
        return if (ok && data is JSONObject) data else null
    }

    suspend fun officialVoices(ctx: Context): List<Voice> {
        val (ok, _, data) = post(ctx, "/api/ealive.voice_character/index")
        return if (ok) asArray(data).toVoices() else emptyList()
    }

    suspend fun myClones(ctx: Context): List<Voice> {
        val arr = DeviceAuth.cloneVoices(ctx) ?: return emptyList()
        return arr.toVoices()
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
        val body = JSONObject().apply {
            put("title", t.title)
            put("content_lines", JSONArray().put(t.content))
            put("raw_content", t.content)
            put("voice_character_id", t.voiceCharacterId)
            put("guide", t.guide)
            put("popup", t.popup)
            put("faq", t.faq)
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
        val (ok, msg, data) = post(ctx, "/api/ealive.voice_character/previewCloneVoice", body)
        return Triple(ok, msg, data as? JSONObject)
    }

    suspend fun saveClone(ctx: Context, name: String, dialect: String, refUrl: String,
                          refText: String, trialToken: String, voice: String): Pair<Boolean, String> {
        val body = JSONObject().apply {
            put("title", name); put("name", name); put("dialect", dialect)
            put("ref_voice_src", refUrl); put("ref_text", refText)
            put("trial_token", trialToken); put("voice", voice)
        }
        val (ok, msg, _) = post(ctx, "/api/ealive.voice_character/saveCloneVoice", body)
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
            isActive = o.optInt("is_active", 1),
        )
    }

    private fun JSONArray.toTalents(): List<Talent> = (0 until length()).mapNotNull { i ->
        val o = optJSONObject(i) ?: return@mapNotNull null
        Talent(
            id = o.optInt("id"),
            title = o.optString("title"),
            content = o.optString("content", o.optString("raw_content")),
            voiceCharacterId = o.optInt("voice_character_id"),
            faq = o.optString("faq"),
            guide = o.optString("guide"),
            popup = o.optString("popup"),
        )
    }
}
