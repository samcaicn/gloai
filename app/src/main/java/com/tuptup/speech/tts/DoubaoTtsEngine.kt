package com.tuptup.speech.tts

import android.content.Context
import android.util.Log
import com.tuptup.speech.data.Settings
import com.tuptup.speech.sso.SsoManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.File
import java.util.concurrent.TimeUnit

/**
 * 豆包 TTS 客户端：本类不再持有任何厂商 Key。
 *
 * 全部请求发往独立 Worker（zhiboapp）：
 *   POST https://zhibo.tuptup.top/api/tts        -> mp3 字节
 *   POST https://zhibo.tuptup.top/api/tts/clone  -> speaker_id
 * Worker 侧保存 DOUBAO_API_KEY（Cloudflare secret），并用 SSO token 验签 + 音色白名单。
 * 客户端只持 SSO access_token（AndroidKeyStore 加密、短时效、可撤销）。
 */
class DoubaoTtsEngine(private val ctx: Context) {
    private val settings = Settings(ctx.applicationContext)
    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .writeTimeout(20, TimeUnit.SECONDS)
        .readTimeout(45, TimeUnit.SECONDS)
        .callTimeout(60, TimeUnit.SECONDS)
        .build()

    companion object {
        private const val TAG = "DoubaoTTS"
        private const val WORKER_BASE = "https://zhibo.tuptup.top"

        /** 6 个汉字音色 → 豆包 3.0 官方音色 ID（与 Worker 白名单一致） */
        data class Voice(val sid: Int, val name: String, val gender: String, val speaker: String, val voice3: String)
        val VOICES = listOf(
            Voice(3, "元气小满", "女声",
                "zh_female_wenrouxiaoya_uranus_bigtts",
                "multi_female_huoliyingxiao_nv_v3_uranus_bigtts"),
            Voice(9, "营销小楠", "女声",
                "zh_female_vv_uranus_bigtts",
                "multi_female_yingxiaokefu_xiaonan_v3_uranus_bigtts"),
            Voice(21, "邻家姐姐", "女声",
                "zh_female_linjianvhai_uranus_bigtts",
                "multi_female_chunribu_v3_uranus_bigtts"),
            Voice(58, "开朗小弟", "男声",
                "zh_male_m191_uranus_bigtts",
                "multi_male_kailangdidi_v3_uranus_bigtts"),
            Voice(66, "阳光小伙", "男声",
                "zh_male_ruyayichen_uranus_bigtts",
                "multi_male_yangguangqingnian_v3_uranus_bigtts"),
            Voice(77, "流畅女声", "女声",
                "zh_male_kuailexiaodong_uranus_bigtts",
                "multi_female_liuchangnv_v3_uranus_bigtts")
        )

        /** 购物主播语气（Worker 侧同一套指令） */
        const val INSTRUCTIONS =
            "直播间带货主播的语气，热情、有感染力，语速稍快，重音明显，口语化，像在跟直播间老朋友唠嗑，重点词上调，不要新闻联播式播报"

        fun voice(sid: Int): Voice? = VOICES.firstOrNull { it.sid == sid }
        fun decorate2(text: String): String = text.trim()
    }

    /** SSO 已登录才算可用 */
    val configured: Boolean get() = SsoManager.isLoggedIn(ctx)
    val version: String get() = "3.0"

    /** 合成到 outFile：成功 null，失败错误信息 */
    suspend fun synthesize(text: String, sid: Int, outFile: File, useClone: Boolean = false): String? =
        withContext(Dispatchers.IO) {
            val token = SsoManager.accessToken(ctx)
                ?: return@withContext "未登录 SSO：请先在设置里登录"
            val vid = if (useClone) settings.doubaoCloneSpeaker else (voice(sid)?.voice3 ?: VOICES.first().voice3)
            if (useClone && vid.isBlank()) return@withContext "未配置克隆音色 ID"

            val body = JSONObject().apply {
                put("text", text)
                put("voice", vid)
                put("speed", 1.08)
                put("pitch", 1)
                if (useClone) put("cloneSpeaker", vid)
            }.toString()

            val t0 = System.currentTimeMillis()
            try {
                val req = Request.Builder()
                    .url("$WORKER_BASE/api/tts")
                    .header("Authorization", "Bearer $token")
                    .header("Content-Type", "application/json; charset=utf-8")
                    .post(body.toRequestBody("application/json; charset=utf-8".toMediaType()))
                    .build()
                val resp = client.newCall(req).execute()
                if (!resp.isSuccessful) {
                    val msg = resp.body?.string()?.take(160) ?: ""
                    Log.w(TAG, "worker http=${resp.code} $msg")
                    return@withContext "TTS Worker 失败 http=${resp.code} ${msg.take(80)}"
                }
                val bytes = resp.body?.bytes() ?: return@withContext "TTS Worker 无响应体"
                if (bytes.size < 100) return@withContext "TTS Worker 音频为空"
                outFile.writeBytes(bytes)
                Log.d(TAG, "worker OK bytes=${bytes.size} in ${System.currentTimeMillis() - t0}ms voice=$vid")
                null
            } catch (e: Exception) {
                Log.w(TAG, "worker failed: ${e.message} in ${System.currentTimeMillis() - t0}ms")
                "TTS Worker 异常 ${e.message?.take(60)}"
            }
        }

    /** 声音复刻：上传参考音频到 Worker，返回 speaker_id（S_xxx） */
    suspend fun cloneVoice(audioFile: File): String? = withContext(Dispatchers.IO) {
        val token = SsoManager.accessToken(ctx) ?: return@withContext null
        val b64 = android.util.Base64.encodeToString(audioFile.readBytes(), android.util.Base64.NO_WRAP)
        val body = JSONObject().apply {
            put("audioBase64", b64)
            put("demoText", "大家好，欢迎来到直播间")
        }.toString()
        try {
            val req = Request.Builder()
                .url("$WORKER_BASE/api/tts/clone")
                .header("Authorization", "Bearer $token")
                .header("Content-Type", "application/json; charset=utf-8")
                .post(body.toRequestBody("application/json; charset=utf-8".toMediaType()))
                .build()
            val resp = client.newCall(req).execute()
            val s = resp.body?.string() ?: ""
            Log.d(TAG, "clone http=${resp.code} resp=${s.take(160)}")
            if (!resp.isSuccessful) return@withContext null
            JSONObject(s).optString("speaker_id").takeIf { it.isNotBlank() }
        } catch (e: Exception) {
            Log.w(TAG, "clone failed: ${e.message}")
            null
        }
    }
}
