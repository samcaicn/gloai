package com.tuptup.speech.tts

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Base64
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.concurrent.TimeUnit

/**
 * 真实声音复刻：Fish Audio API。
 * - 持久化克隆：上传 10~30s 干净 WAV → 得到 reference_id（voice_id），后续 TTS 复用
 * - 即时克隆：把样本 base64 随请求发送，不训练、一次生效（试听用）
 * 免费模型 s2.1-pro-free 可用于开发和低并发测试；生产可切 s2.1-pro。
 * 克隆他人声音须取得本人授权。
 */
class VoiceCloneEngine(private val ctx: Context) {
    companion object {
        private const val BASE = "https://api.fish.audio"
        private const val JSON = "application/json; charset=utf-8"

        /** PCM16 单声道 → 标准 WAV（Fish 接受 wav/mp3/m4a/opus） */
        fun writeWav(pcm: ShortArray, sampleRate: Int, out: File) {
            val bytes = pcm.size * 2
            val header = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN)
            header.put("RIFF".toByteArray(Charsets.US_ASCII))
            header.putInt(36 + bytes)
            header.put("WAVE".toByteArray(Charsets.US_ASCII))
            header.put("fmt ".toByteArray(Charsets.US_ASCII))
            header.putInt(16)
            header.putShort(1.toShort())
            header.putShort(1.toShort())
            header.putInt(sampleRate)
            header.putInt(sampleRate * 2)
            header.putShort(2.toShort())
            header.putShort(16.toShort())
            header.put("data".toByteArray(Charsets.US_ASCII))
            header.putInt(bytes)
            FileOutputStream(out).use { fos ->
                fos.write(header.array())
                val bb = ByteBuffer.allocate(bytes).order(ByteOrder.LITTLE_ENDIAN)
                for (s in pcm) bb.putShort(s)
                fos.write(bb.array())
            }
        }
    }

    private val main = Handler(Looper.getMainLooper())
    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .callTimeout(120, TimeUnit.SECONDS)
        .build()

    fun sampleFile(): File = File(ctx.filesDir, "voice_sample.wav")

    private fun auth(key: String) = "Bearer $key"

    private fun post(url: String, key: String, body: RequestBody, model: String? = null): Response {
        val b = Request.Builder()
            .url(url)
            .header("Authorization", auth(key))
            .post(body)
        if (model != null) b.header("model", model)
        return client.newCall(b.build()).execute()
    }

    private fun errorText(resp: Response): String = try {
        val s = resp.body?.string().orEmpty()
        when {
            s.contains("detail") -> JSONObject(s).optString("detail", s)
            s.contains("message") -> JSONObject(s).optString("message", s)
            else -> s.take(180)
        }.ifBlank { "HTTP ${resp.code}" }
    } catch (_: Exception) { "HTTP ${resp.code}" }

    /** 上传样本，创建可复用音色，返回 voice_id */
    fun clone(
        key: String, sample: File, transcript: String, title: String,
        onOk: (voiceId: String, state: String) -> Unit,
        onErr: (String) -> Unit
    ) {
        Thread {
            try {
                val body = MultipartBody.Builder().setType(MultipartBody.FORM)
                    .addFormDataPart("type", "tts")
                    .addFormDataPart("title", title)
                    .addFormDataPart("description", "Tuptup 直播间声音复刻")
                    .addFormDataPart("visibility", "private")
                    .addFormDataPart("train_mode", "fast")
                    .addFormDataPart("texts", transcript)
                    .addFormDataPart(
                        "voices", sample.name,
                        sample.asRequestBody("audio/wav".toMediaType())
                    )
                    .build()
                post("$BASE/model", key, body).use { resp ->
                    if (!resp.isSuccessful) throw IllegalStateException(errorText(resp))
                    val text = resp.body?.string().orEmpty()
                    val o = JSONObject(text)
                    val id = o.optString("_id", o.optString("id", ""))
                    val state = o.optString("state", "created")
                    if (id.isBlank()) throw IllegalStateException("返回缺少 voice_id：$text".take(180))
                    main.post { onOk(id, state) }
                }
            } catch (e: Exception) {
                val msg = e.message?.take(180) ?: "未知错误"
                main.post { onErr(msg) }
            }
        }.start()
    }

    /** 用已保存的 voice_id 合成语音，返回 mp3 文件 */
    fun synthesize(
        key: String, model: String, voiceId: String, text: String, speed: Float,
        onOk: (File) -> Unit, onErr: (String) -> Unit
    ) {
        Thread {
            try {
                val json = JSONObject().apply {
                    put("text", text)
                    put("reference_id", voiceId)
                    put("format", "mp3")
                    put("prosody", JSONObject().put("speed", speed.toDouble()))
                }.toString().toRequestBody(JSON.toMediaType())
                post("$BASE/v1/tts", key, json, model).use { resp ->
                    if (!resp.isSuccessful) throw IllegalStateException(errorText(resp))
                    val bytes = resp.body?.bytes() ?: throw IllegalStateException("空音频")
                    if (bytes.size < 100) throw IllegalStateException("音频过短 ${bytes.size}B")
                    val out = File(ctx.cacheDir, "fish_clone.mp3")
                    out.writeBytes(bytes)
                    main.post { onOk(out) }
                }
            } catch (e: Exception) {
                main.post { onErr(e.message?.take(180) ?: "合成失败") }
            }
        }.start()
    }

    /** 即时复刻：样本随请求发送，适合训练前试听 */
    fun synthesizeInstant(
        key: String, model: String, sample: File, transcript: String, text: String, speed: Float,
        onOk: (File) -> Unit, onErr: (String) -> Unit
    ) {
        Thread {
            try {
                val audio = Base64.encodeToString(sample.readBytes(), Base64.NO_WRAP)
                val ref = JSONObject().apply {
                    put("audio", audio)
                    put("text", transcript)
                }
                val json = JSONObject().apply {
                    put("text", text)
                    put("references", JSONArray().put(ref))
                    put("format", "mp3")
                    put("prosody", JSONObject().put("speed", speed.toDouble()))
                }.toString().toRequestBody(JSON.toMediaType())
                post("$BASE/v1/tts", key, json, model).use { resp ->
                    if (!resp.isSuccessful) throw IllegalStateException(errorText(resp))
                    val bytes = resp.body?.bytes() ?: throw IllegalStateException("空音频")
                    if (bytes.size < 100) throw IllegalStateException("音频过短 ${bytes.size}B")
                    val out = File(ctx.cacheDir, "fish_instant.mp3")
                    out.writeBytes(bytes)
                    main.post { onOk(out) }
                }
            } catch (e: Exception) {
                main.post { onErr(e.message?.take(180) ?: "即时复刻失败") }
            }
        }.start()
    }
}
