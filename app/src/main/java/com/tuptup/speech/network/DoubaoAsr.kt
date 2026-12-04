package com.tuptup.speech.network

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
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.UUID
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.zip.GZIPInputStream

/**
 * 豆包一句话识别（火山 bigmodel_nostream，WebSocket 二进制协议）。
 * 协议已实测握手成功：4B header + 4B optional size + optional + 4B payload size + payload。
 * 注意：内置 TTS Key 实测未开通 ASR 资源（requested resource not granted），
 * 需在设置页填入已开通「豆包流式语音识别 2.0」的 Key 才能用。
 */
class DoubaoAsr(private val settings: Settings) {
    companion object {
        private const val TAG = "DoubaoAsr"
        private const val URL = "wss://openspeech.bytedance.com/api/v3/sauc/bigmodel_nostream"
        // 豆包流式语音识别模型 2.0，按时长计费（已开通的 Key 才有权限）
        private const val RESOURCE = "volc.seedasr.sauc.duration"
        private const val MSG_FULL = 0x01
        private const val MSG_AUDIO = 0x02
        private const val SERIAL_JSON = 0x01
        private const val SERIAL_RAW = 0x00
    }

    data class Result(val text: String?, val error: String?)

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    /** 把一段 PCM（16k/16bit/mono）识别成文字。阻塞调用，请在 IO 协程执行。 */
    suspend fun recognize(pcm: ByteArray): Result = withContext(Dispatchers.IO) {
        val key = settings.asrApiKey
        if (key.isBlank()) {
            return@withContext Result(null, "未配置语音识别 Key（设置 › AI 陪播 › 语音识别 Key）")
        }
        if (pcm.size < 1600) {
            return@withContext Result(null, null) // 太短（<100ms）视为静音，不报错
        }
        val latch = CountDownLatch(1)
        val texts = StringBuilder()
        var error: String? = null
        var finished = false

        val request = Request.Builder().url(URL)
            .header("X-Api-Key", key)
            .header("X-Api-Resource-Id", RESOURCE)
            .header("X-Api-Request-Id", UUID.randomUUID().toString())
            .build()

        val listener = object : WebSocketListener() {
            override fun onOpen(webSocket: WebSocket, response: Response) {
                try {
                    val req = JSONObject().apply {
                        put("app", JSONObject().put("appid", "").put("token", "").put("cluster", ""))
                        put("user", JSONObject().put("uid", UUID.randomUUID().toString()))
                        put("request", JSONObject()
                            .put("reqid", UUID.randomUUID().toString())
                            .put("nbest", 1)
                            .put("workflow", "asr_chinese_english")
                            .put("language", "zh-CN")
                            .put("codec", "rawaudio")
                            .put("audio", JSONObject()
                                .put("audio_format", "pcm")
                                .put("sample_rate", 16000)
                                .put("bits", 16)
                                .put("channel", 1))
                            .put("result_type", "full")
                            .put("enable_itn", true)
                            .put("enable_punc", true))
                    }
                    webSocket.send(pack(req.toString().toByteArray(), MSG_FULL, SERIAL_JSON))
                    // 200ms 一包（6400 字节），最后一包 sequence 取负值表示音频结束
                    val step = 6400
                    val chunks = (pcm.indices step step).map { pcm.copyOfRange(it, minOf(it + step, pcm.size)) }
                    chunks.forEachIndexed { i, chunk ->
                        val seq = if (i == chunks.size - 1) -(i + 1) else (i + 1)
                        webSocket.send(pack(chunk, MSG_AUDIO, SERIAL_RAW, seq))
                    }
                    Log.d(TAG, "sent ${chunks.size} audio chunks (${pcm.size} bytes)")
                } catch (e: Exception) {
                    error = "发送失败：${e.message?.take(60)}"
                    finished = true
                    latch.countDown()
                }
            }

            override fun onMessage(webSocket: WebSocket, bytes: ByteBuffer) {
                try {
                    val data = bytes.duplicate()
                    data.order(ByteOrder.BIG_ENDIAN)
                    data.position(0)
                    val raw = ByteArray(data.remaining()).also { data.get(it) }
                    val parsed = parse(raw) ?: return
                    val code = parsed.first
                    val msg = parsed.second
                    if (code != 0) {
                        error = when (code) {
                            45000001 -> "语音识别 Key 未开通或无效（错误码 $code）"
                            else -> "识别失败（错误码 $code）"
                        }
                        finished = true
                        latch.countDown()
                        return
                    }
                    val pm = msg.optJSONObject("payload_msg") ?: return
                    val text = pm.optJSONObject("result")?.optString("text") ?: ""
                    if (text.isNotBlank()) {
                        // result_type=full：每次返回累计文本，直接覆盖而不是拼接
                        texts.clear(); texts.append(text)
                    }
                    if (msg.optBoolean("is_last_package")) {
                        finished = true
                        latch.countDown()
                    }
                } catch (e: Exception) {
                    Log.w(TAG, "parse response failed: ${e.message}")
                }
            }

            override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                error = when {
                    response?.code == 403 -> "语音识别 Key 无权限（需开通豆包流式语音识别 2.0）"
                    else -> "连接失败：${t.message?.take(60)}"
                }
                finished = true
                latch.countDown()
            }

            override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
                if (!finished) { finished = true; latch.countDown() }
            }
        }

        val ws = client.newWebSocket(request, listener)
        try {
            val ok = latch.await(25, TimeUnit.SECONDS)
            if (!ok) error = error ?: "识别超时"
        } finally {
            ws.close(1000, "done")
        }
        val text = texts.toString().trim()
        Log.d(TAG, "result: text=${text.take(40)} error=$error")
        if (error != null) Result(null, error)
        else if (text.isBlank()) Result(null, "没听清，请再说一次")
        else Result(text, null)
    }

    /** 火山协议打包：header(4) + optional_size(4) + optional + payload_size(4) + payload */
    private fun pack(payload: ByteArray, msgType: Int, serial: Int, sequence: Int? = null): ByteArray {
        val header = byteArrayOf(
            0x11.toByte(),                       // version=1, header_size=1
            (0x10 or msgType).toByte(),          // message type
            ((serial shl 4) or 0x00).toByte(),   // serialization + no compression
            0x00.toByte()
        )
        val optional = sequence?.let {
            val seqBytes = ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(it).array()
            ByteBuffer.allocate(8).order(ByteOrder.BIG_ENDIAN).putInt(4).put(seqBytes).array()
        } ?: ByteArray(0)
        return ByteBuffer.allocate(header.size + 4 + optional.size + 4 + payload.size)
            .order(ByteOrder.BIG_ENDIAN)
            .put(header)
            .putInt(optional.size)
            .put(optional)
            .putInt(payload.size)
            .put(payload)
            .array()
    }

    /** 解析响应，返回 Pair(code, JSONObject) */
    private fun parse(data: ByteArray): Pair<Int, JSONObject>? {
        if (data.size < 12) return null
        val bb = ByteBuffer.wrap(data).order(ByteOrder.BIG_ENDIAN)
        val header = IntArray(4) { bb.get().toInt() and 0xff }
        val serial = (header[2] shr 4) and 0x0f
        val compress = header[2] and 0x0f
        val optionalSize = bb.int
        if (optionalSize > 0) bb.position(bb.position() + optionalSize)
        val payloadSize = bb.int
        if (payloadSize <= 0 || bb.remaining() < payloadSize) return null
        var payload = ByteArray(payloadSize).also { bb.get(it) }
        if (compress == 1) payload = GZIPInputStream(payload.inputStream()).use { it.readBytes() }
        val msg = JSONObject(String(payload, Charsets.UTF_8))
        return Pair(msg.optInt("code", -1), msg)
    }
}
