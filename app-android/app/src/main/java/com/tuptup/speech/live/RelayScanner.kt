package com.tuptup.speech.live

import android.content.Context
import android.net.wifi.WifiManager
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.net.InetAddress
import java.util.concurrent.TimeUnit

/**
 * 局域网中继服务扫描。
 *
 * 服务没有实现任何发现协议（mDNS/SSDP），因此采用最直接的办法：
 * 取本机 WiFi 所在 /24 网段，并发探测每个 IP 的 18765 端口 /status，
 * 谁先应答且 JSON 里带 ok=true 就作为候选地址回填。
 *
 * 超时压到 600ms、并发 254 个任务，实测约 1~2 秒出结果；
 * 找不到时提示手动填写（例如 PC 端绑定了具体网卡或跨网段）。
 */
object RelayScanner {
    private const val TAG = "RelayScanner"
    private const val PORT = 18765
    private const val TIMEOUT_MS = 600L

    private val probeClient = OkHttpClient.Builder()
        .connectTimeout(TIMEOUT_MS, TimeUnit.MILLISECONDS)
        .readTimeout(TIMEOUT_MS, TimeUnit.MILLISECONDS)
        .build()

    /** 本机 IPv4；拿不到时回退到 192.168.1.1 段 */
    fun localSubnetPrefix(ctx: Context): String {
        return try {
            val wm = ctx.applicationContext.getSystemService(Context.WIFI_SERVICE) as? WifiManager
            @Suppress("DEPRECATION")
            val ip = wm?.connectionInfo?.ipAddress ?: 0
            if (ip != 0) {
                val a = ip and 0xff
                val b = (ip shr 8) and 0xff
                val c = (ip shr 16) and 0xff
                "$a.$b.$c."
            } else "192.168.1."
        } catch (e: Exception) {
            Log.d(TAG, "subnet failed: ${e.message}")
            "192.168.1."
        }
    }

    /**
     * 扫描一个 C 段，返回第一个应答的 "ip:port"；无结果返回 null。
     * @param onProgress 每找到 N 个候选回调一次（可选）
     */
    suspend fun scan(ctx: Context, password: String = "123456", prefix: String = localSubnetPrefix(ctx))
        : String? = withContext(Dispatchers.IO) {
        coroutineScope {
            val tasks = (1..254).map { i ->
                async {
                    val host = prefix + i
                    runCatching {
                        val req = Request.Builder()
                            .url("http://$host:$PORT/status")
                            .header("Authorization", "Bearer $password")
                            .build()
                        probeClient.newCall(req).execute().use { r ->
                            if (!r.isSuccessful) return@runCatching null
                            val body = r.body?.string().orEmpty()
                            // 服务端 status 返回 {ok:true,...}；只要 ok 即认定是中继
                            if (body.contains("\"ok\"") && body.contains("true")) host else null
                        }
                    }.getOrNull()
                }
            }
            val found = tasks.awaitAll().filterNotNull()
            found.firstOrNull()?.let { "$it:$PORT" }
        }
    }
}
