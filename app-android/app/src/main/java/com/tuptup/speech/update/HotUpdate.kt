package com.tuptup.speech.update

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.core.content.FileProvider
import com.tuptup.speech.data.Settings
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.io.File
import java.util.concurrent.TimeUnit
import java.util.zip.ZipFile

/**
 * 快直播 APK 热更新（照搬 WeAuto 模式，服务端为 kuai-zhibo.pages.dev 统一服务的 /update 路由）。
 *
 * 服务端用只读 GITHUB_TOKEN 查 samcaicn/gloai 的 speech-apk-* artifact 并流式回包 zip，
 * 客户端零密钥。版本口径 = artifact 名尾号 = CI 注入的 versionCode（100 + run_number）。
 *
 * 原则：热更新绝不能影响主功能——任何异常都返回 null / 抛出给 UI 层提示，不崩溃。
 */
object HotUpdate {
    private const val TAG = "HotUpdate"
    private const val CHECK_INTERVAL_MS = 6 * 3600_000L

    data class Info(
        val versionCode: Int,
        val sizeBytes: Long,
        val artifact: String,
        val downloadProxy: String = "",
    )

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(120, TimeUnit.SECONDS) // 44MB 走云中转
        .build()

    /** 查询最新构建；无更新/网络失败/异常都返回 null。 */
    fun check(context: Context, force: Boolean = false): Info? {
        val settings = Settings(context)
        val now = System.currentTimeMillis()
        if (!force) {
            val last = settings.hotUpdateLastCheck
            if (last > 0 && now - last < CHECK_INTERVAL_MS) return null
        }
        settings.hotUpdateLastCheck = now
        return try {
            val cur = context.packageManager.getPackageInfo(context.packageName, 0).versionCode
            val base = Settings.HOT_UPDATE_BASE.trimEnd('/')
            val req = Request.Builder().url("$base/update").build()
            val resp = client.newCall(req).execute().use { it.body?.string() ?: "" }
            val json = JSONObject(resp)
            if (!json.optBoolean("ok")) return null
            val info = Info(
                versionCode = json.optInt("version_code", 0),
                sizeBytes = json.optLong("size_in_bytes", 0),
                artifact = json.optString("artifact", ""),
                downloadProxy = json.optString("download_proxy", ""),
            )
            if (info.versionCode <= 0 || info.versionCode <= cur) {
                Log.i(TAG, "up to date: cur=$cur latest=${info.versionCode}")
                null
            } else {
                Log.i(TAG, "update available: cur=$cur latest=${info.versionCode} artifact=${info.artifact}")
                info
            }
        } catch (e: Exception) {
            Log.w(TAG, "check failed: ${e.message}")
            null
        }
    }

    /** 下载最新 artifact zip 并解出 APK；失败抛异常给 UI 层提示。
     *  Pages 代理是限速流（实测 44MB / 27s），手机网络抖动可能截断：
     *  逐轮下载并把「实际字节数 + 能否解出 APK」当作成功判据（不依赖
     *  content-length，Cloudflare chunked / gzip 时它不可靠），失败重试。 */
    @Throws(Exception::class)
    fun downloadApk(context: Context, proxy: String = ""): File {
        val dir = File(context.filesDir, "updates").apply { mkdirs() }
        val zip = File(dir, "update.zip")
        val apk = File(dir, "app-arm64.apk")
        val base = Settings.HOT_UPDATE_BASE.trimEnd('/')
        // 优先用 check 返回的服务端下发地址（download_proxy）；缺省兜底统一服务 /update/download
        val url = proxy.ifBlank { "$base/update/download" }
        val req = Request.Builder().url(url).build()
        var lastError: Exception? = null
        for (attempt in 1..3) {
            try {
                zip.delete(); apk.delete()
                var bytes = 0L
                client.newCall(req).execute().use { resp ->
                    if (!resp.isSuccessful) throw Exception("下载失败 HTTP ${resp.code}")
                    val body = resp.body ?: throw Exception("更新包为空")
                    body.byteStream().use { input ->
                        zip.outputStream().use { out ->
                            val buf = ByteArray(64 * 1024)
                            while (true) {
                                val n = input.read(buf)
                                if (n < 0) break
                                out.write(buf, 0, n); bytes += n
                            }
                        }
                    }
                }
                // ZIP 至少有本地头+中央目录；小于 1MB 基本可判为截断/错误响应
                if (bytes < 1_000_000L) throw Exception("更新包只有 ${bytes}B，可能已截断")
                // GitHub artifact 的 zip 用 data-descriptor 标志(0x8)：本地头 size=0，
                // ZipInputStream 读不出内容(apk=0B)。ZipFile 走中央目录，size 正确。
                ZipFile(zip).use { zf ->
                    val entry = zf.entries().toList().firstOrNull {
                        !it.isDirectory && it.name.endsWith(".apk")
                    } ?: throw Exception("压缩包里没有 APK 条目")
                    zf.getInputStream(entry).use { input ->
                        apk.outputStream().use { out -> input.copyTo(out, 64 * 1024) }
                    }
                }
                if (!apk.exists() || apk.length() < 1_000_000L) {
                    throw Exception("解包失败(zip=${bytes}B,apk=${if (apk.exists()) apk.length() else 0}B)")
                }
                Log.i(TAG, "update ready: zip=$bytes apk=${apk.length()} (attempt $attempt)")
                zip.delete()
                return apk
            } catch (e: Exception) {
                lastError = e
                Log.w(TAG, "update attempt $attempt failed: ${e.message}")
            }
        }
        throw lastError ?: Exception("更新包下载失败")
    }

    /** 拉起系统安装器（FileProvider 暴露 APK；安装确认仍由系统与用户完成）。 */
    fun install(context: Context, apk: File) {
        val uri: Uri = FileProvider.getUriForFile(context, context.packageName + ".fileprovider", apk)
        val i = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(i)
    }

    fun canInstall(context: Context): Boolean = context.packageManager.canRequestPackageInstalls()

    fun installPermIntent(context: Context): Intent =
        Intent(android.provider.Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES).apply {
            data = Uri.parse("package:" + context.packageName)
        }

    fun openInstallPermSettings(context: Context) {
        context.startActivity(installPermIntent(context).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }
}
