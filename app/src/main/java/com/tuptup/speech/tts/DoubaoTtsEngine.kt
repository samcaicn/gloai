package com.tuptup.speech.tts

import android.content.Context
import android.util.Log
import com.tuptup.speech.data.Settings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.File
import java.util.Locale
import java.util.UUID
import java.util.concurrent.TimeUnit

/**
 * 豆包语音合成 2.0（火山引擎方舟 / openspeech V3 接口）。
 *
 * - 普通音色：X-Api-Resource-Id = seed-tts-2.0，speaker 为官方 2.0 音色 ID（*_uranus_bigtts）
 * - 克隆音色：X-Api-Resource-Id = seed-icl-2.0，speaker 为声音复刻得到的 S_xxx
 * - 鉴权：X-Api-Key = 方舟 API Key（用户提供的 ark-xxx）
 * - 情绪：文本里可插 [开心地] / [温柔地] 等括号指令，模型按指令演绎语气
 *
 * key 无效（401）时 synthesize 返回错误串，由 TtsEngine 自动降级到其他通道。
 */
class DoubaoTtsEngine(private val ctx: Context) {
    private val settings = Settings(ctx.applicationContext)
    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .writeTimeout(20, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .callTimeout(40, TimeUnit.SECONDS)
        .build()

    companion object {
        private const val TAG = "DoubaoTTS"
        private const val TTS_URL = "https://openspeech.bytedance.com/api/v3/tts/unidirectional"
        const val RESOURCE_TTS = "seed-tts-2.0"
        const val RESOURCE_CLONE = "seed-icl-2.0"

        /** 6 个汉字音色 → 豆包 2.0 官方音色 ID（沿用端侧 sid 映射，用户无感） */
        data class Voice(val sid: Int, val name: String, val gender: String, val speaker: String)
        val VOICES = listOf(
            Voice(3, "温柔女声", "女声", "zh_female_wenrouxiaoya_uranus_bigtts"),
            Voice(9, "清亮女声", "女声", "zh_female_qingchezizi_uranus_bigtts"),
            Voice(21, "甜美女声", "女声", "zh_female_tianmeixiaoyuan_uranus_bigtts"),
            Voice(58, "沉稳男声", "男声", "zh_male_m191_uranus_bigtts"),
            Voice(66, "磁性男声", "男声", "zh_male_ruyayichen_uranus_bigtts"),
            Voice(77, "活力男声", "男声", "zh_male_kuailexiaodong_uranus_bigtts")
        )
        fun voice(sid: Int): Voice? = VOICES.firstOrNull { it.sid == sid }

        /** 方言/情绪指令：按文本特征自动加前缀，让模型用合适语气播报 */
        fun decorate(text: String): String {
            val t = text.trim()
            if (t.length > 80) return t
            return when {
                Regex("欢迎|来了|欢迎来到|新进|进场").containsMatchIn(t) -> "[开心地]$t"
                Regex("谢谢|感谢|关注|点赞|支持").containsMatchIn(t) -> "[温柔地]$t"
                Regex("买|下单|优惠|活动|福利|秒杀|库存").containsMatchIn(t) -> "[热情地]$t"
                Regex("\\?|？|吗|怎么|什么|为什么").containsMatchIn(t) -> "[耐心地]$t"
                else -> t
            }
        }
    }

    /** 当前是否可用：key 非空即可试，失败由 synthesize 返回错误 */
    val configured: Boolean get() = settings.doubaoApiKey.isNotBlank()

    /**
     * 合成到 outFile，成功返回 null，失败返回错误信息。
     * useClone=true 时用克隆音色（settings.doubaoCloneSpeaker），资源 ID 切 seed-icl-2.0。
     */
    suspend fun synthesize(text: String, sid: Int, outFile: File, useClone: Boolean = false): String? =
        withContext(Dispatchers.IO) {
            val key = settings.doubaoApiKey
            if (key.isBlank()) return@withContext "未配置豆包 API Key"

            val cloneSpeaker = settings.doubaoCloneSpeaker
            if (useClone && cloneSpeaker.isBlank()) return@withContext "未配置克隆音色 ID"

            val speaker = if (useClone) cloneSpeaker else (voice(sid)?.speaker ?: VOICES.first().speaker)
            val resource = if (useClone) RESOURCE_CLONE else RESOURCE_TTS
            val body = JSONObject().apply {
                put("req_params", JSONObject().apply {
                    put("text", decorate(text))
                    put("speaker", speaker)
                    put("audio_params", JSONObject().apply {
                        put("format", "mp3")
                        put("sample_rate", 24000)
                    })
                })
            }.toString()

            val t0 = System.currentTimeMillis()
            return@withContext try {
                val req = Request.Builder()
                    .url(TTS_URL)
                    .header("X-Api-Key", key)
                    .header("X-Api-Resource-Id", resource)
                    .header("X-Api-Request-Id", UUID.randomUUID().toString())
                    .header("Content-Type", "application/json; charset=utf-8")
                    .post(body.toRequestBody("application/json; charset=utf-8".toMediaType()))
                    .build()
                val resp = client.newCall(req).execute()
                val bytes = resp.body?.bytes()
                if (!resp.isSuccessful || bytes == null || bytes.size < 100) {
                    val msg = bytes?.let {
                        try { JSONObject(String(it, Charsets.UTF_8)).optString("message", "") } catch (_: Exception) { "" }
                    } ?: ""
                    Log.w(TAG, "http=${resp.code} size=${bytes?.size ?: 0} msg=$msg")
                    "豆包合成失败 http=${resp.code} ${msg.take(60)}"
                } else {
                    // V3 单向接口成功时直接返回 mp3 二进制；失败返回 JSON（含 header.code）
                    val head = String(bytes.copyOf(minOf(200, bytes.size)), Charsets.UTF_8)
                    if (head.trimStart().startsWith("{") && head.contains("\"header\"")) {
                        val code = try { JSONObject(String(bytes, Charsets.UTF_8)).getJSONObject("header").optInt("code") } catch (_: Exception) { -1 }
                        Log.w(TAG, "biz error code=$code body=${head.take(120)}")
                        "豆包合成错误 code=$code"
                    } else {
                        outFile.writeBytes(bytes)
                        Log.d(TAG, "OK bytes=${bytes.size} in ${System.currentTimeMillis() - t0}ms speaker=$speaker resource=$resource")
                        null
                    }
                }
            } catch (e: Exception) {
                Log.w(TAG, "failed: ${e.message} in ${System.currentTimeMillis() - t0}ms")
                "豆包请求异常 ${e.message?.take(60)}"
            }
        }

    /**
     * 声音复刻 2.0：上传 3 秒参考音频，返回 speaker_id（S_xxx）。
     * 需在火山控制台开通「声音复刻模型 2.0」。
     */
    suspend fun cloneVoice(audioFile: File): String? = withContext(Dispatchers.IO) {
        val key = settings.doubaoApiKey
        if (key.isBlank()) return@withContext null
        val b64 = android.util.Base64.encodeToString(audioFile.readBytes(), android.util.Base64.NO_WRAP)
        val body = JSONObject().apply {
            put("audio", JSONObject().apply {
                put("data", b64)
                put("format", "wav")
            })
            put("speaker_id", "S_" + UUID.randomUUID().toString().replace("-", "").take(12))
            put("language", 0)
            put("extra_params", JSONObject().apply {
                put("demo_text", "大家好，欢迎来到直播间")
            })
        }.toString()
        try {
            val req = Request.Builder()
                .url("https://openspeech.bytedance.com/api/v3/tts/voice_clone")
                .header("X-Api-Key", key)
                .header("X-Api-Request-Id", UUID.randomUUID().toString())
                .header("Content-Type", "application/json; charset=utf-8")
                .post(body.toRequestBody("application/json; charset=utf-8".toMediaType()))
                .build()
            val resp = client.newCall(req).execute()
            val s = resp.body?.string() ?: ""
            Log.d(TAG, "clone http=${resp.code} resp=${s.take(200)}")
            if (!resp.isSuccessful) return@withContext null
            val obj = JSONObject(s)
            obj.optString("speaker_id").takeIf { it.isNotBlank() }
                ?: obj.optJSONObject("data")?.optString("speaker_id")?.takeIf { it.isNotBlank() }
        } catch (e: Exception) {
            Log.w(TAG, "clone failed: ${e.message}")
            null
        }
    }
}
