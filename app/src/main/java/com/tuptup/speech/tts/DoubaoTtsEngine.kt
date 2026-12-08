package com.tuptup.speech.tts

import android.content.Context
import android.util.Base64
import android.util.Log
import com.tuptup.speech.data.Settings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.UUID
import java.util.concurrent.TimeUnit

/**
 * 豆包语音合成引擎：3.0（主）+ 2.0（备选）。
 *
 * 3.0 = 新控制台体系，域名 voice.cn-beijing.volces.com，X-Api-Key 鉴权（控制台 API Key），
 *       POST /api/v3/text-to-speech/{voice_id}/streaming，返回 JSONL（ready/audio/final），
 *       audio 为 base64 分片，需拼接解码。情感用英文 Inline Tag：82 个标签，如 [happy]。
 * 2.0 = 老 openspeech 体系，X-Api-Resource-Id = seed-tts-2.0，speaker 为 2.0 音色 ID，
 *       情感用中文方括号指令。两套 key 不同，不能混用。
 *
 * 失败（401/未开通/网络错）返回错误串，由 TtsEngine 自动降级百度在线 → 端侧，不卡播讲。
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
        private const val V3_BASE = "https://voice.cn-beijing.volces.com/api/v3/text-to-speech/"
        private const val TTS_V2 = "https://openspeech.bytedance.com/api/v3/tts/unidirectional"
        private const val VOICE_CLONE = "https://openspeech.bytedance.com/api/v3/tts/voice_clone"
        const val RESOURCE_TTS = "seed-tts-2.0"
        const val RESOURCE_CLONE = "seed-icl-2.0"

        /**
         * 6 个汉字音色 → 豆包 3.0 官方音色 ID（沿用端侧 sid 映射，用户无感）。
         * speaker = 2.0 ID；voice3 = 3.0 ID（命名不同，不能互换）。
         * 2026-12-08 迭代：用户嫌上一批方言音色"很垃圾、完全没有主播应有的音色"，
         *   换成官方音色库里的抖音/剪映同款 + 营销活力音色（普通话），
         *   配合直播间主播语气指令 + 稍快语速，做真正的"主播感"而非素人念稿。
         */
        data class Voice(val sid: Int, val name: String, val gender: String, val speaker: String, val voice3: String)
        val VOICES = listOf(
            Voice(3, "元气小满", "女声",
                "zh_female_wenrouxiaoya_uranus_bigtts",
                "multi_female_huoliyingxiao_nv_v3_uranus_bigtts"),  // 活力小满：营销活力，直播带货感
            Voice(9, "俏皮阿妹", "女声",
                "zh_female_vv_uranus_bigtts",
                "multi_female_qiaopinv_v3_uranus_bigtts"),          // 俏皮女声：视频配音，年轻有梗
            Voice(21, "邻家姐姐", "女声",
                "zh_female_linjianvhai_uranus_bigtts",
                "multi_female_chunribu_v3_uranus_bigtts"),          // 春日部姐姐：陪聊剪映同款，亲切
            Voice(58, "开朗小弟", "男声",
                "zh_male_m191_uranus_bigtts",
                "multi_male_kailangdidi_v3_uranus_bigtts"),         // 开朗弟弟：抖音/剪映同款陪聊
            Voice(66, "阳光小伙", "男声",
                "zh_male_ruyayichen_uranus_bigtts",
                "multi_male_yangguangqingnian_v3_uranus_bigtts"),   // 阳光青年：年轻明亮
            Voice(77, "亮嗓小哥", "男声",
                "zh_male_kuailexiaodong_uranus_bigtts",
                "multi_male_liangsangmengzai_v3_uranus_bigtts")     // 亮嗓萌仔：嗓门亮、有能量
        )

        /** 直播间主播语气指令（TTS 3.0 instructions 字段）：热情、有感染力、快节奏、重音明显。 */
        const val INSTRUCTIONS = "直播间带货主播的语气，热情、有感染力，语速稍快，重音明显，口语化，像在跟直播间老朋友唠嗑，重点词上调，不要新闻联播式播报"
        fun voice(sid: Int): Voice? = VOICES.firstOrNull { it.sid == sid }

        /** 2.0 语气指令（中文方括号，仅 2.0 体系用） */
        fun decorate2(text: String): String {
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

    /** 当前版本：3.0（默认）或 2.0 */
    val version: String get() = settings.doubaoVersion

    /**
     * 合成到 outFile，成功返回 null，失败返回错误信息。
     * useClone=true 时用 settings.doubaoCloneSpeaker（S_xxx 复刻音色 ID）。
     */
    suspend fun synthesize(text: String, sid: Int, outFile: File, useClone: Boolean = false): String? =
        if (settings.doubaoVersion == "2.0") synthesizeV2(text, sid, outFile, useClone)
        else synthesizeV3(text, sid, outFile, useClone)

    /** 豆包 3.0：单向流式 HTTP，JSONL 事件里取 base64 音频分片拼接 */
    private suspend fun synthesizeV3(text: String, sid: Int, outFile: File, useClone: Boolean): String? =
        withContext(Dispatchers.IO) {
            val key = settings.doubaoApiKey
            if (key.isBlank()) return@withContext "未配置豆包 API Key（3.0 用语音控制台 Key）"
            val cloneSpeaker = settings.doubaoCloneSpeaker
            if (useClone && cloneSpeaker.isBlank()) return@withContext "未配置克隆音色 ID"

            val voiceId = if (useClone) cloneSpeaker else (voice(sid)?.voice3 ?: VOICES.first().voice3)
            val body = JSONObject().apply {
                put("text", text) // 纯文本，不叠任何情感标签，避免播音腔表演感
                put("model_id", "doubao-seed-tts-3.0")
                put("language_code", "auto")
                // 去播音腔核心：诚恳聊天气质指令（3.0 原生支持，实测可用）
                put("instructions", INSTRUCTIONS)
                put("output_format", JSONObject().apply {
                    put("format", "mp3")
                    put("sample_rate", 24000)
                    put("bit_rate", 64000)
                })
                put("enable_subtitle", false)
                put("voice_settings", JSONObject().apply {
                    put("speed", 1.08)   // 主播节奏：稍快，有推进感
                    put("pitch", 1)      // 略提亮，避免沉闷念稿感
                    if (useClone) put("similarity_boost", true)
                })
            }.toString()

            val t0 = System.currentTimeMillis()
            try {
                val req = Request.Builder()
                    .url(V3_BASE + voiceId + "/streaming")
                    .header("X-Api-Key", key)
                    .header("X-Request-Id", UUID.randomUUID().toString())
                    .header("Content-Type", "application/json; charset=utf-8")
                    .post(body.toRequestBody("application/json; charset=utf-8".toMediaType()))
                    .build()
                val resp = client.newCall(req).execute()
                if (!resp.isSuccessful) {
                    val s = resp.body?.string() ?: ""
                    val msg = try {
                        JSONObject(s).optJSONObject("error")?.optString("message") ?: ""
                    } catch (_: Exception) { "" }
                    Log.w(TAG, "v3 http=${resp.code} msg=$msg body=${s.take(120)}")
                    return@withContext "豆包3.0失败 http=${resp.code} ${msg.take(60)}"
                }
                val source = resp.body?.source()
                    ?: return@withContext "豆包3.0无响应体"
                val pcm = ByteArrayOutputStream()
                var chunks = 0
                var finished = false
                while (!source.exhausted() && !finished) {
                    val line = source.readUtf8Line() ?: break
                    if (line.isBlank()) continue
                    val ev = try { JSONObject(line) } catch (_: Exception) { continue }
                    when (ev.optString("event")) {
                        "audio" -> {
                            val b64 = ev.optString("audio")
                            if (b64.isNotBlank()) {
                                pcm.write(Base64.decode(b64, Base64.NO_WRAP))
                                chunks++
                            }
                        }
                        "error" -> {
                            val err = ev.optJSONObject("error")?.optString("message") ?: "unknown"
                            Log.w(TAG, "v3 stream error=$err")
                            return@withContext "豆包3.0错误 ${err.take(60)}"
                        }
                        "final" -> finished = true
                    }
                }
                if (pcm.size() < 100) {
                    Log.w(TAG, "v3 empty audio chunks=$chunks finished=$finished")
                    return@withContext "豆包3.0音频为空"
                }
                outFile.writeBytes(pcm.toByteArray())
                Log.d(TAG, "v3 OK bytes=${pcm.size()} chunks=$chunks in ${System.currentTimeMillis() - t0}ms voice=$voiceId")
                // 调试：把合成音频留档到公共目录，可直接拉出验听（保留最近 5 个）
                try {
                    val dbg = java.io.File(
                        android.os.Environment.getExternalStoragePublicDirectory(
                            android.os.Environment.DIRECTORY_DOWNLOADS
                        ), "tts_debug.mp3"
                    )
                    dbg.parentFile?.mkdirs()
                    dbg.writeBytes(pcm.toByteArray())
                    outFile.parentFile?.listFiles()?.sortedByDescending { it.lastModified() }
                        ?.drop(5)?.forEach { it.delete() }
                    Log.d(TAG, "v3 debug saved ${dbg.absolutePath}")
                } catch (_: Exception) {}
                null
            } catch (e: Exception) {
                Log.w(TAG, "v3 failed: ${e.message} in ${System.currentTimeMillis() - t0}ms")
                "豆包3.0异常 ${e.message?.take(60)}"
            }
        }

    /** 豆包 2.0：老 openspeech 单向接口，成功直接返回 mp3 二进制 */
    private suspend fun synthesizeV2(text: String, sid: Int, outFile: File, useClone: Boolean): String? =
        withContext(Dispatchers.IO) {
            val key = settings.doubaoApiKey
            if (key.isBlank()) return@withContext "未配置豆包 API Key"
            val cloneSpeaker = settings.doubaoCloneSpeaker
            if (useClone && cloneSpeaker.isBlank()) return@withContext "未配置克隆音色 ID"

            val speaker = if (useClone) cloneSpeaker else (voice(sid)?.speaker ?: VOICES.first().speaker)
            val resource = if (useClone) RESOURCE_CLONE else RESOURCE_TTS
            val body = JSONObject().apply {
                put("req_params", JSONObject().apply {
                    put("text", decorate2(text))
                    put("speaker", speaker)
                    put("audio_params", JSONObject().apply {
                        put("format", "mp3")
                        put("sample_rate", 24000)
                    })
                })
            }.toString()

            val t0 = System.currentTimeMillis()
            try {
                val req = Request.Builder()
                    .url(TTS_V2)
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
                    Log.w(TAG, "v2 http=${resp.code} size=${bytes?.size ?: 0} msg=$msg")
                    "豆包2.0失败 http=${resp.code} ${msg.take(60)}"
                } else {
                    val head = String(bytes.copyOf(minOf(200, bytes.size)), Charsets.UTF_8)
                    if (head.trimStart().startsWith("{") && head.contains("\"header\"")) {
                        val code = try {
                            JSONObject(String(bytes, Charsets.UTF_8)).getJSONObject("header").optInt("code")
                        } catch (_: Exception) { -1 }
                        Log.w(TAG, "v2 biz error code=$code body=${head.take(120)}")
                        "豆包2.0错误 code=$code"
                    } else {
                        outFile.writeBytes(bytes)
                        Log.d(TAG, "v2 OK bytes=${bytes.size} in ${System.currentTimeMillis() - t0}ms speaker=$speaker")
                        null
                    }
                }
            } catch (e: Exception) {
                Log.w(TAG, "v2 failed: ${e.message} in ${System.currentTimeMillis() - t0}ms")
                "豆包2.0异常 ${e.message?.take(60)}"
            }
        }

    /**
     * 声音复刻：上传 3 秒参考音频，返回 speaker_id（S_xxx）。
     * 两套控制台都用此接口；需开通「声音复刻」服务。
     */
    suspend fun cloneVoice(audioFile: File): String? = withContext(Dispatchers.IO) {
        val key = settings.doubaoApiKey
        if (key.isBlank()) return@withContext null
        val b64 = Base64.encodeToString(audioFile.readBytes(), Base64.NO_WRAP)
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
                .url(VOICE_CLONE)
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
