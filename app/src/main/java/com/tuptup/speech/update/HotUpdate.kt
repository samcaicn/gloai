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
import java.util.zip.ZipInputStream

/**
 * 快直播 APK 热更新（照搬 WeAuto 模式，服务端为独立 Pages Worker kuaizhibo-update）。
 *
 * 服务端用只读 GITHUB_TOKEN 查 samcaicn/gloai 的 speech-apk-* artifact 并流式回包 zip，
 * 客户端零密钥。版本口径 = artifact 名尾号 = CI 注入的 versionCode（100 + run_number）。
 *
 * 原则：热更新绝不能影响主功能——任何异常都返回 null / 抛出给 UI 层提示，不崩溃。
 */
object HotUpdate {
    private const val TAG = "HotUpdate"
    private const val CHECK_INTERVAL_MS = 6 * 3600_000L

    data class Info(val versionCode: Int, val sizeBytes: Long, val artifact: String)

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
            val req = Request.Builder().url("$base/api/update-android").build()
            val resp = client.newCall(req).execute().use { it.body?.string() ?: "" }
            val json = JSONObject(resp)
            if (!json.optBoolean("ok")) return null
            val info = Info(
                versionCode = json.optInt("version_code", 0),
                sizeBytes = json.optLong("size_in_bytes", 0),
                artifact = json.optString("artifact", "")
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
     *  逐轮校验 content-length、失败重试，解压时打印 entry 便于定位。 */
    @Throws(Exception::class)
    fun downloadApk(context: Context): File {
        val dir = File(context.cacheDir, "updates").apply { mkdirs() }
        val zip = File(dir, "update.zip")
        val base = Settings.HOT_UPDATE_BASE.trimEnd('/')
        val req = Request.Builder().url("$base/api/update-android/download").build()
        var lastError: Exception? = null
        var ok = false
        for (attempt in 1..3) {
            try {
                zip.delete()
                client.newCall(req).execute().use { resp ->
                    if (!resp.isSuccessful) throw Exception("更新包下载失败 HTTP ${resp.code}")
                    val body = resp.body ?: throw Exception("更新包为空")
                    val expect = body.contentLength()
                    body.byteStream().use { input -> zip.outputStream().use { input.copyTo(it, 64 * 1024) } }
                    if (expect > 0 && zip.length() != expect) {
                        throw Exception("更新包不完整 ${zip.length()}/$expect")
                    }
                    Log.i(TAG, "zip downloaded: ${zip.length()} bytes (attempt $attempt)")
                }
                lastError = null
                ok = true
                break
            } catch (e: Exception) {
                lastError = e
                Log.w(TAG, "zip download attempt $attempt failed: ${e.message}")
            }
        }
        if (!ok) throw lastError ?: Exception("更新包下载失败")
        // artifact zip 里只有 app-arm64.apk 一个文件
        val apk = File(dir, "app-arm64.apk")
        var found = false
        ZipInputStream(zip.inputStream().buffered()).use { zin ->
            var entry = zin.nextEntry
            while (entry != null) {
                Log.d(TAG, "zip entry: ${entry.name} dir=${entry.isDirectory} size=${entry.size}")
                if (!entry.isDirectory && entry.name.endsWith(".apk")) {
                    apk.outputStream().use { zin.copyTo(it) }
                    found = true
                    break
                }
                entry = zin.nextEntry
            }
        }
        if (!found || !apk.exists() || apk.length() == 0L) {
            zip.delete()
            throw Exception("压缩包里没有找到安装包 (size=${zip.length()})")
        }
        Log.i(TAG, "apk extracted: ${apk.length()} bytes")
        zip.delete()
        return apk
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
