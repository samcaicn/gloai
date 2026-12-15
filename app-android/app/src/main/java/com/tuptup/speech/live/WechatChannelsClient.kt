package com.tuptup.speech.live

import android.content.Context
import android.util.Log
import android.webkit.CookieManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.util.UUID
import java.util.concurrent.TimeUnit

/**
 * 视频号（微信 Channels）原生协议评论采集。
 *
 * 协议来源：GitHub liang812/Get-Tencent-Video-Live-Barrage-Gifts（webapi.py，2023）。
 * 关键事实（已实测 2026-12 auth_login_code 仍返回 errCode:0）：
 *  - 弹幕不是 WebSocket，是 HTTP 长轮询 POST /live/msg；
 *  - 无 md5/sha 签名，鉴权靠扫码登录后的 session cookie + X-WECHAT-UIN + finger-print-device-id；
 *  - 游标 liveCookies 每次 msg 返回后更新，下次带上续接。
 *
 * 本类复用 WebView 登录后的 cookie（CookieManager），因此用户只需在登录页扫码一次；
 * 之后评论采集完全走原生 HTTP，WebView 不必后台运行。
 */
class WechatChannelsClient private constructor(private val ctx: Context) {

    data class Chat(val user: String, val text: String, val msgType: Int, val ts: Long = System.currentTimeMillis())

    private val _status = MutableStateFlow("视频号原生采集：未启动")
    val status: StateFlow<String> = _status
    private val _chats = MutableStateFlow<List<Chat>>(emptyList())
    val chats: StateFlow<List<Chat>> = _chats

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(35, TimeUnit.SECONDS)   // 长轮询，服务端可能挂 30s
        .writeTimeout(10, TimeUnit.SECONDS)
        .build()

    private val deviceId = UUID.randomUUID().toString().replace("-", "")
    private var running = false
    private var finderUsername = ""
    private var wxUin = "0000000000"
    private var liveId = ""
    private var liveObjectId = ""
    private var liveCookies = ""
    private var onChat: ((String, String) -> Unit)? = null

    companion object {
        private const val TAG = "VhNative"
        private const val BASE = "https://channels.weixin.qq.com/cgi-bin/mmfinderassistant-bin"
        private const val UA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 " +
                "(KHTML, like Gecko) Chrome/117.0.0.0 Safari/537.36"
        @Volatile private var instance: WechatChannelsClient? = null
        fun get(ctx: Context): WechatChannelsClient =
            instance ?: synchronized(this) {
                instance ?: WechatChannelsClient(ctx.applicationContext).also { instance = it }
            }
    }

    /** 从 WebView CookieManager 取视频号登录 cookie（含 HttpOnly，JS 读不到但原生可读） */
    private fun cookieHeader(): String = try {
        CookieManager.getInstance().getCookie("https://channels.weixin.qq.com/") ?: ""
    } catch (e: Exception) {
        Log.w(TAG, "cookieHeader failed: ${e.message}")
        ""
    }

    private fun ts13() = (System.currentTimeMillis()).toString()

    /** 通用 POST：返回 data 对象；errCode!=0 抛异常交给上层处理 */
    private fun post(path: String, data: JSONObject, referer: String): JSONObject {
        val url = "$BASE/$path"
        val body = data.toString().toRequestBody("application/json; charset=utf-8".toMediaType())
        val ck = cookieHeader()
        val req = Request.Builder().url(url).post(body)
            .header("Accept", "application/json, text/plain, */*")
            .header("Accept-Language", "zh-CN,zh;q=0.9")
            .header("Connection", "keep-alive")
            .header("Content-Type", "application/json")
            .header("Origin", "https://channels.weixin.qq.com")
            .header("Referer", referer)
            .header("Sec-Fetch-Dest", "empty")
            .header("Sec-Fetch-Mode", "cors")
            .header("Sec-Fetch-Site", "same-origin")
            .header("User-Agent", UA)
            .header("X-WECHAT-UIN", wxUin)
            .header("finger-print-device-id", deviceId)
            .header("sec-ch-ua", "\"Google Chrome\";v=\"117\", \"Not;A=Brand\";v=\"8\", \"Chromium\";v=\"117\"")
            .header("sec-ch-ua-mobile", "?0")
            .header("sec-ch-ua-platform", "\"Windows\"")
            .apply { if (ck.isNotBlank()) header("Cookie", ck) }
            .build()
        val resp = client.newCall(req).execute()
        val text = resp.body?.string().orEmpty()
        val json = try { JSONObject(text) } catch (e: Exception) {
            throw IllegalStateException("bad json from $path: ${text.take(120)}")
        }
        val code = json.optInt("errCode", -1)
        if (code != 0) throw IllegalStateException("$path errCode=$code errMsg=${json.optString("errMsg")}")
        return json.optJSONObject("data") ?: JSONObject()
    }

    /** 基础请求体：所有接口都要带这 6 个字段 */
    private fun baseData(logId: String): JSONObject = JSONObject().apply {
        put("timestamp", ts13())
        put("_log_finder_uin", "")
        put("_log_finder_id", logId)
        put("rawKeyBuff", JSONObject.NULL)
        put("pluginSessionId", JSONObject.NULL)
        put("scene", 7)
        put("reqScene", 7)
    }

    /**
     * 启动采集。onChat 回调把 (昵称, 内容) 交给 LiveCommentClient 注入评论流。
     * @return 是否成功拿到直播间上下文（cookie 失效会返回 false）
     */
    fun start(onChat: (String, String) -> Unit) {
        this.onChat = onChat
        if (running) return
        running = true
        _status.value = "视频号原生采集：连接中…"
        scope.launch {
            try {
                val ck = cookieHeader()
                if (ck.isBlank()) {
                    _status.value = "视频号原生采集：无登录 cookie，请先在登录页扫码"
                    running = false; return@launch
                }
                // 1) 账号信息 → finderUsername
                val loginReferer = "https://channels.weixin.qq.com/platform/login"
                val auth = post("auth/auth_data", baseData(""), loginReferer)
                finderUsername = auth.optJSONObject("finderUser")?.optString("finderUsername", "").orEmpty()
                if (finderUsername.isBlank()) throw IllegalStateException("auth_data 无 finderUsername")
                Log.d(TAG, "finderUsername=$finderUsername")

                // 2) 上传参数 → uin（作为 X-WECHAT-UIN）
                val up = post("helper/helper_upload_params", baseData(finderUsername), loginReferer)
                wxUin = up.optString("uin", "0000000000").ifBlank { "0000000000" }
                Log.d(TAG, "wxUin=$wxUin")

                // 3) 直播间状态 → liveId / liveObjectId
                val liveRef = "https://channels.weixin.qq.com/platform/live/home"
                val st = post("live/check_live_status", baseData(finderUsername), liveRef)
                liveId = st.optString("liveId", "")
                liveObjectId = st.optString("liveObjectId", "")
                if (liveId.isBlank() || liveObjectId.isBlank()) {
                    _status.value = "视频号原生采集：当前未开播"
                    running = false; return@launch
                }
                Log.d(TAG, "liveId=$liveId objectId=$liveObjectId status=${st.optInt("status")}")

                // 4) 进入直播 → liveCookies 游标
                val buildRef = "https://channels.weixin.qq.com/platform/live/liveBuild"
                val join = post("live/join_live", baseData(finderUsername).apply {
                    put("objectId", liveObjectId)
                    put("finderUsername", finderUsername)
                    put("liveId", liveId)
                    put("timestamp", ts13())
                }, buildRef)
                liveCookies = join.optString("liveCookies", "")
                Log.d(TAG, "join_live ok liveCookies=${liveCookies.take(40)}")

                // 5) 长轮询循环
                _status.value = "视频号原生采集：已连接（长轮询）"
                var round = 0
                while (running && scope.isActive) {
                    try {
                        val d = post("live/msg", baseData(finderUsername).apply {
                            put("objectId", liveObjectId)
                            put("finderUsername", finderUsername)
                            put("liveCookies", liveCookies)
                            put("liveId", liveId)
                            put("longpollingScene", 0)
                        }, buildRef)
                        liveCookies = d.optString("liveCookies", liveCookies)
                        parseMsg(d)
                        round++
                        if (round % 30 == 0) {
                            // 保活：每 30 轮刷一次直播信息，防止后台被判离线
                            try { post("live/get_live_info", baseData(finderUsername).apply {
                                put("liveObjectId", liveObjectId)
                            }, buildRef) } catch (e: Exception) { Log.w(TAG, "keepalive: ${e.message}") }
                        }
                    } catch (e: Exception) {
                        Log.w(TAG, "msg round failed: ${e.message}")
                        _status.value = "视频号原生采集：重连中… ${e.message?.take(30)}"
                        kotlinx.coroutines.delay(2000)
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "start failed: ${e.message}", e)
                _status.value = "视频号原生采集：失败 ${e.message?.take(40)}"
                running = false
            }
        }
    }

    /** 解析 msgList(1/10005 文本弹幕) + appMsgList(20009 礼物) */
    private fun parseMsg(d: JSONObject) {
        val batch = mutableListOf<Chat>()
        d.optJSONArray("msgList")?.let { arr ->
            for (i in 0 until arr.length()) {
                val m = arr.optJSONObject(i) ?: continue
                val type = m.optInt("type", -1)
                if (type != 1 && type != 10005) continue
                val text = m.optString("content", "").trim()
                if (text.isEmpty()) continue
                val user = m.optString("nickname", "").ifBlank { "宝子们" }
                batch.add(Chat(user, text, type))
            }
        }
        d.optJSONArray("appMsgList")?.let { arr ->
            for (i in 0 until arr.length()) {
                val m = arr.optJSONObject(i) ?: continue
                if (m.optInt("msgType", -1) != 20009) continue
                val from = m.optJSONObject("fromUserContact") ?: continue
                val user = from.optJSONObject("contact")?.optString("nickname", "宝子们").orEmpty().ifBlank { "宝子们" }
                val payload = m.optString("payload", "")
                val gift = try {
                    val s = String(android.util.Base64.decode(payload, android.util.Base64.DEFAULT), Charsets.UTF_8)
                    JSONObject(s).optString("giftName", "礼物")
                } catch (_: Exception) { "礼物" }
                batch.add(Chat(user, "送来 $gift", 20009))
            }
        }
        if (batch.isEmpty()) return
        _chats.value = (_chats.value + batch).takeLast(200)
        batch.forEach { onChat?.invoke(it.user, it.text) }
        Log.d(TAG, "got ${batch.size} chats, last=${batch.last().text.take(30)}")
    }

    fun stop() {
        running = false
        _status.value = "视频号原生采集：已停止"
    }

    fun isRunning(): Boolean = running
}
