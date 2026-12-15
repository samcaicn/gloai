package com.tuptup.speech.network

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.os.Handler
import android.os.Looper
import android.util.Base64
import android.util.Log
import com.tuptup.speech.data.Settings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import org.json.JSONObject
import java.util.UUID
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean

/**
 * 阶段二：豆包端到端实时语音（Seeduplex 3.0 / 全双工 Realtime）。
 * 麦克风 PCM 直接进模型，模型语音直接出喇叭——不经过本地 LLM 和豆包 TTS。
 *
 * 协议（实测 2026-12-05）：
 * - URL: wss://openspeech.bytedance.com/api/v3/duplex/realtime/dialogue
 * - 鉴权: X-Api-Key=<火山语音控制台 UUID Key> + X-Api-Resource-Id=volc.speech.dialog
 *   （实测 X-Api-Key 鉴权方式正确，返回业务层 45000030 resource not granted，
 *   说明和 TTS/ASR 是同一个 Key、只需开通「豆包端到端实时语音」资源，无需 AppID/AccessToken）
 * - 纯 JSON 文本帧：一帧一事件，type 字段路由；音频 base64 内嵌在 audio/delta 字段
 * - 上行: session.create → input_audio_buffer.append(640B/20ms) → input_audio_buffer.commit
 * - 下行: session.created → ...transcription.delta → response.output_audio.delta → response.done
 *
 * 与阶段一互斥：本类工作时喇叭走独立 AudioTrack，需外部暂停播讲队列（tts.pause()）。
 */
class SeeduplexClient(
    private val settings: Settings,
    private val onState: (String) -> Unit = {},
    private val onHeard: (String) -> Unit = {},
    private val onReply: (String) -> Unit = {}
) {
    companion object {
        private const val TAG = "Seeduplex"
        private const val URL = "wss://openspeech.bytedance.com/api/v3/duplex/realtime/dialogue"
        private const val RESOURCE = "volc.speech.dialog"
        private const val MODEL = "1.2.6.1"           // 全双工版本固定值
        private const val OUT_RATE = 24000            // 服务端输出 24kHz
        private const val CHUNK_BYTES = 640           // 20ms @16k/int16
    }

    data class Result(val ok: Boolean, val error: String? = null)

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(0, TimeUnit.MILLISECONDS)        // 长连接，不因空闲断开
        .build()

    private var ws: WebSocket? = null
    private val connected = AtomicBoolean(false)
    private val sessionReady = AtomicBoolean(false)
    private var sessionId = ""
    private var currentReply = StringBuilder()
    private var currentHeard = StringBuilder()
    private val mainHandler = Handler(Looper.getMainLooper())

    // 24kHz / mono / 16bit AudioTrack，流式播放模型返回的 PCM
    private var audioTrack: AudioTrack? = null

    /** 建立会话。instructions = 角色 system prompt。阻塞直到 session.created 或失败。 */
    suspend fun connect(instructions: String, voice: String): Result = withContext(Dispatchers.IO) {
        if (connected.get()) return@withContext Result(true)
        val key = settings.doubaoApiKey
        if (key.isBlank()) return@withContext Result(false, "未配置语音 Key")

        val latch = CountDownLatch(1)
        var err: String? = null
        sessionId = UUID.randomUUID().toString()

        val req = Request.Builder().url(URL)
            .header("X-Api-Key", key)
            .header("X-Api-Resource-Id", RESOURCE)
            .header("X-Api-Request-Id", UUID.randomUUID().toString())
            .header("X-Api-Connect-Id", UUID.randomUUID().toString())
            .header("Origin", "https://volcengine.com")
            .build()

        val listener = object : WebSocketListener() {
            override fun onOpen(webSocket: WebSocket, response: Response) {
                Log.d(TAG, "ws opened")
                val evt = JSONObject().apply {
                    put("type", "session.create")
                    put("event_id", "e_" + UUID.randomUUID().toString().take(8))
                    put("session", JSONObject().apply {
                        put("id", sessionId)
                        put("model", MODEL)
                        put("instructions", instructions)
                        put("audio", JSONObject().apply {
                            put("input", JSONObject().put("format", JSONObject()
                                .put("type", "pcm").put("rate", 16000)))
                            put("output", JSONObject()
                                .put("format", JSONObject()
                                    .put("type", "pcm_s16le").put("rate", OUT_RATE))
                                .put("voice", voice)
                                .put("speed", 0)
                                .put("loudness", 0))
                        })
                    })
                }
                webSocket.send(evt.toString())
                Log.d(TAG, "sent session.create")
            }

            override fun onMessage(webSocket: WebSocket, text: String) {
                handleEvent(text, onError = { code, msg ->
                    err = when (code) {
                        45000030 -> "端到端语音未开通：请在火山控制台开通「豆包端到端实时语音」资源"
                        45000010 -> "语音 Key 无效"
                        else -> msg.ifBlank { "实时语音错误 $code" }
                    }
                    connected.set(false); sessionReady.set(false)
                    latch.countDown()
                }, onSessionCreated = {
                    connected.set(true); sessionReady.set(true)
                    Log.d(TAG, "session.created: $sessionId")
                    latch.countDown()
                })
            }

            override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                err = when {
                    response?.code == 403 -> "端到端语音 Key 无权限（需开通 volc.speech.dialog 资源）"
                    else -> "连接失败：${t.message?.take(60)}"
                }
                connected.set(false); sessionReady.set(false)
                latch.countDown()
            }

            override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
                Log.d(TAG, "ws closed: $code $reason")
                connected.set(false); sessionReady.set(false)
                latch.countDown()
            }
        }

        ws = client.newWebSocket(req, listener)
        val ok = latch.await(20, TimeUnit.SECONDS)
        if (!ok && err == null) err = "连接超时"
        if (err != null) Result(false, err) else Result(connected.get())
    }

    /** 逐块推麦克风 PCM（16k/16bit/mono），内部按 640B 分片发送。 */
    fun sendAudio(pcm: ByteArray) {
        if (!sessionReady.get()) return
        var off = 0
        while (off < pcm.size) {
            val len = minOf(CHUNK_BYTES, pcm.size - off)
            val chunk = pcm.copyOfRange(off, off + len)
            val evt = JSONObject().apply {
                put("type", "input_audio_buffer.append")
                put("audio", Base64.encodeToString(chunk, Base64.NO_WRAP))
            }
            ws?.send(evt.toString())
            off += len
        }
    }

    /** push 模式：松开按键，提交音频缓冲区，触发模型开始回答。 */
    fun commitAudio() {
        if (!sessionReady.get()) return
        ws?.send(JSONObject().put("type", "input_audio_buffer.commit").toString())
        mainHandler.post { onState("thinking") }
    }

    /** 持续监听静音时保活（不发静音会触发服务端超时）。 */
    fun mute() {
        if (!sessionReady.get()) return
        ws?.send(JSONObject().put("type", "input_audio_mute.commit").toString())
    }

    fun unmute() {
        if (!sessionReady.get()) return
        ws?.send(JSONObject().put("type", "input_audio_unmute.commit").toString())
    }

    /** 客户端打断（店主要插话时停掉模型播报）。 */
    fun cancel() {
        ws?.send(JSONObject().put("type", "response.cancel").toString())
    }

    /** 优雅关闭：先 session.close 等回包，再关 WebSocket。 */
    fun close() {
        if (sessionReady.get()) {
            ws?.send(JSONObject().put("type", "session.close").toString())
        }
        sessionReady.set(false)
        connected.set(false)
        ws?.close(1000, "done")
        ws = null
        releaseAudioTrack()
    }

    val isConnected: Boolean get() = connected.get()

    private fun handleEvent(
        text: String,
        onError: (Int, String) -> Unit,
        onSessionCreated: () -> Unit
    ) {
        try {
            val ev = JSONObject(text)
            when (ev.optString("type")) {
                "session.created" -> onSessionCreated()
                "error" -> {
                    val e = ev.optJSONObject("error") ?: JSONObject()
                    val code = e.optInt("code", -1)
                    Log.w(TAG, "error event: $code ${e.optString("message")}")
                    onError(code, e.optString("message"))
                }
                "conversation.item.input_audio_transcription.delta" -> {
                    val d = ev.optString("delta", "")
                    if (d.isNotBlank()) {
                        currentHeard.append(d)
                        mainHandler.post { onHeard(currentHeard.toString()) }
                    }
                }
                "conversation.item.input_audio_transcription.completed" -> {
                    val d = ev.optString("text", "")
                    if (d.isNotBlank()) {
                        currentHeard.clear().append(d)
                        mainHandler.post { onHeard(d) }
                    }
                }
                "response.output_text.delta" -> {
                    val d = ev.optString("delta", "")
                    if (d.isNotBlank()) {
                        currentReply.append(d)
                        mainHandler.post { onReply(currentReply.toString()) }
                    }
                }
                "response.output_audio.delta" -> {
                    val b64 = ev.optString("delta", "")
                    if (b64.isNotBlank()) {
                        val pcm = try { Base64.decode(b64, Base64.NO_WRAP) } catch (_: Exception) { null }
                        if (pcm != null) playPcm(pcm)
                    }
                }
                "response.output_audio.started" -> {
                    mainHandler.post { onState("responding") }
                }
                "response.done" -> {
                    currentReply.clear()
                    mainHandler.post { onState(if (sessionReady.get()) "listening" else "idle") }
                }
            }
        } catch (e: Exception) {
            Log.w(TAG, "handle event failed: ${e.message}")
        }
    }

    // ---- 音频播放 ----

    private fun ensureAudioTrack() {
        if (audioTrack != null) return
        val minBuf = AudioTrack.getMinBufferSize(
            OUT_RATE, AudioFormat.CHANNEL_OUT_MONO, AudioFormat.ENCODING_PCM_16BIT)
        val bufSize = maxOf(minBuf, OUT_RATE / 10 * 2) // 至少 100ms
        audioTrack = AudioTrack.Builder()
            .setAudioAttributes(AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                .build())
            .setAudioFormat(AudioFormat.Builder()
                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                .setSampleRate(OUT_RATE)
                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                .build())
            .setBufferSizeInBytes(bufSize)
            .setTransferMode(AudioTrack.MODE_STREAM)
            .build()
        audioTrack?.play()
        Log.d(TAG, "AudioTrack started: rate=$OUT_RATE buf=$bufSize")
    }

    private fun playPcm(pcm: ByteArray) {
        try {
            ensureAudioTrack()
            val at = audioTrack ?: return
            var off = 0
            while (off < pcm.size) {
                val n = at.write(pcm, off, pcm.size - off)
                if (n <= 0) break
                off += n
            }
        } catch (e: Exception) {
            Log.w(TAG, "play pcm failed: ${e.message}")
        }
    }

    private fun releaseAudioTrack() {
        try {
            audioTrack?.stop()
            audioTrack?.release()
        } catch (_: Exception) {}
        audioTrack = null
    }
}
