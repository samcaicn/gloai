package com.lvmuzhibo.app.live

import android.content.Context
import android.util.Log
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean

/**
 * 局域网评论中继客户端。
 *
 * 服务端协议（本机/局域网 HTTP 服务，默认端口 18765）：
 *  - SSE 实时推送：GET /comment/stream?since=<seq>  → event: ready / event: comment + data:{...}
 *  - 拉取兜底：    GET /comments?since=<seq>&limit=200 → {ok,latest,count,comments:[...]}
 *  - 状态：        GET /status
 *
 * 两种通道都实现了，由 [Settings.relayMode] 选择：
 *  - "sse"  ：主用，低延迟；断线自动退避重连，并用 since 游标续传，不丢不重。
 *  - "poll" ：定时拉取（默认 2s），适合不支持 SSE 的环境。
 *
 * 鉴权：所有请求带 Authorization: Bearer <密码>；SSE 的 URL 额外附 token=<密码>
 * （兼容只认 query 的服务端实现）。密码在设置页可改，默认 123456。
 */
class RelayCommentClient private constructor(
    private val appCtx: Context,
    private val settings: com.lvmuzhibo.app.data.Settings
) {
    companion object {
        private const val TAG = "RelayClient"
        private const val DEFAULT_PORT = 18765
        @Volatile private var instance: RelayCommentClient? = null
        fun get(ctx: Context): RelayCommentClient =
            instance ?: synchronized(this) {
                instance ?: RelayCommentClient(
                    ctx.applicationContext,
                    com.lvmuzhibo.app.data.Settings(ctx.applicationContext)
                ).also { instance = it }
            }
    }

    /** 每条评论回调到上层（最终注入 LiveCommentClient 复用播讲/AI 回复链路）*/
    var onComment: ((user: String, text: String, ts: Long) -> Unit)? = null

    private val _status = MutableStateFlow("未连接")
    val status: StateFlow<String> = _status

    private val _connected = MutableStateFlow(false)
    val connected: StateFlow<Boolean> = _connected

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var job: Job? = null
    private val running = AtomicBoolean(false)

    /** 已消费到的最大 seq；断线重连时用它续传 */
    private var lastSeq = 0L
    /** 已见过的 msg_id，跨重连去重 */
    private val seenMsgIds = HashSet<String>()

    private val http: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(5, TimeUnit.SECONDS)
        .readTimeout(0, TimeUnit.MILLISECONDS) // SSE 长连接不能超时
        .build()

    private val pollHttp: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(5, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .build()

    /** 基地址：补全端口与协议头 */
    private fun base(): String {
        var h = settings.relayHost.trim().removePrefix("http://").removePrefix("https://").trimEnd('/')
        if (h.isBlank()) return ""
        if (!h.contains(':')) h += ":$DEFAULT_PORT"
        return "http://$h"
    }

    private fun auth(req: Request.Builder): Request.Builder {
        val pw = settings.relayPassword.ifBlank { "123456" }
        req.header("Authorization", "Bearer $pw")
        req.header("X-Auth-Token", pw)
        return req
    }

    /** 启动：按配置的模式进入 SSE 或轮询循环 */
    fun start() {
        if (running.getAndSet(true)) return
        _status.value = "连接中…"
        job = scope.launch {
            // 先对账补齐「建立连接之前」的窗口，再进主通道（SSE 失败也会被内部重连兜住）
            reconcile()
            if (settings.relayMode == "poll") runPoll() else runSse()
        }
    }

    fun stop() {
        running.set(false)
        job?.cancel()
        job = null
        _connected.value = false
        _status.value = "未连接"
    }

    /** 重连复位：清游标让下次 start 从 since=0 回放全部 */
    fun resetSeq() {
        lastSeq = 0L
        seenMsgIds.clear()
    }

    // ---------------- SSE 主通道 ----------------

    private suspend fun runSse() {
        var backoff = 1_000L
        while (running.get() && scope.isActive) {
            val url = base()
            if (url.isBlank()) {
                _status.value = "未填写中继地址"
                delay(3000); continue
            }
            val full = "$url/comment/stream?since=$lastSeq" +
                "&token=" + java.net.URLEncoder.encode(settings.relayPassword.ifBlank { "123456" }, "UTF-8")
            try {
                val req = auth(Request.Builder().url(full)).build()
                http.newCall(req).execute().use { resp ->
                    if (!resp.isSuccessful) {
                        _status.value = "HTTP ${resp.code}"
                        delay(backoff); backoff = (backoff * 2).coerceAtMost(15_000); return@use
                    }
                    backoff = 1_000L
                    _connected.value = true
                    _status.value = "已连接·等待推送"
                    parseSseStream(resp)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _connected.value = false
                _status.value = "断开重连(${e.message?.take(24) ?: "错误"})"
            }
            if (running.get()) {
                _status.value = "断开 ${(backoff / 1000)}s 后续传…"
                delay(backoff)
                backoff = (backoff * 2).coerceAtMost(15_000)
            }
        }
    }

    /** 逐行解析 SSE：event: xxx / data: {...}；空行提交一个事件 */
    private fun parseSseStream(resp: Response) {
        val reader: BufferedReader = BufferedReader(InputStreamReader(resp.body?.byteStream() ?: return))
        var event = ""
        val dataSb = StringBuilder()
        reader.useLines { lines ->
            for (line in lines) {
                if (!running.get()) return@useLines
                when {
                    line.startsWith("event:") -> event = line.removePrefix("event:").trim()
                    line.startsWith("data:") -> {
                        if (dataSb.isNotEmpty()) dataSb.append('\n')
                        dataSb.append(line.removePrefix("data:").trim())
                    }
                    line.isEmpty() -> {
                        val ev = event; val data = dataSb.toString(); dataSb.setLength(0); event = ""
                        if (ev.isBlank() || data.isBlank()) continue
                        handleEvent(ev, data)
                    }
                }
            }
        }
    }

    private fun handleEvent(event: String, data: String) {
        when (event) {
            "ready" -> _status.value = "已连接·等待推送"
            "comment", "message", "msg" -> handleCommentJson(data)
            else -> { /* 未知事件忽略 */ }
        }
    }

    /**
     * 启动后先用 /comments 对账一次（补齐 since=0 之后、SSE 建立前的窗口），
     * 再进入 SSE 增量。避免「连上之前推过的评论丢失」。
     */
    suspend fun reconcile() {
        val url = base()
        if (url.isBlank()) return
        runCatching {
            val full = "$url/comments?since=$lastSeq&limit=200"
            val req = auth(Request.Builder().url(full)).build()
            pollHttp.newCall(req).execute().use { r ->
                if (!r.isSuccessful) return
                val body = r.body?.string().orEmpty()
                val o = JSONObject(body)
                val arr = o.optJSONArray("comments") ?: return
                for (i in 0 until arr.length()) {
                    val c = arr.optJSONObject(i) ?: continue
                    dispatch(c)
                }
            }
        }.onFailure { Log.d(TAG, "reconcile failed: ${it.message}") }
    }

    // ---------------- 轮询兜底 ----------------

    private suspend fun runPoll() {
        val url = base()
        if (url.isBlank()) { _status.value = "未填写中继地址"; return }
        _connected.value = true
        _status.value = "已连接·拉取中(2s)"
        while (running.get() && scope.isActive) {
            try {
                val full = "$url/comments?since=$lastSeq&limit=200"
                val req = auth(Request.Builder().url(full)).build()
                pollHttp.newCall(req).execute().use { r ->
                    if (!r.isSuccessful) {
                        _status.value = "拉取失败 HTTP ${r.code}"
                    } else {
                        val o = JSONObject(r.body?.string().orEmpty())
                        val arr = o.optJSONArray("comments")
                        if (arr != null) {
                            for (i in 0 until arr.length()) dispatch(arr.optJSONObject(i) ?: continue)
                        }
                        if (arr != null && arr.length() > 0) _status.value = "已连接·拉取中(2s)"
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _status.value = "拉取异常(${e.message?.take(20) ?: "错误"})"
            }
            delay(2000)
        }
    }

    // ---------------- 统一解析 ----------------

    private fun handleCommentJson(data: String) {
        runCatching { dispatch(JSONObject(data)) }
            .onFailure { Log.d(TAG, "bad comment json: ${it.message}") }
    }

    /** 字段映射 + 去重 + 游标推进；多数据源共用 */
    private fun dispatch(o: JSONObject) {
        // 兼容 {data:{...}} 包一层与平铺两种返回
        val d = o.optJSONObject("data") ?: o
        val user = d.optString("nick_name", d.optString("nickname", d.optString("user", "宝子们")))
        val text = d.optString("content", d.optString("comment", d.optString("text",
            d.optString("msg", ""))))
        if (text.isBlank()) return
        val msgId = d.optString("msg_id", "")
        if (msgId.isNotBlank()) {
            if (!seenMsgIds.add(msgId)) return
        }
        val seq = d.optLong("seq", 0L)
        if (seq > lastSeq) lastSeq = seq
        val ts = d.optLong("time", System.currentTimeMillis())
        val cb = onComment ?: return
        cb(user, text, ts)
    }
}
