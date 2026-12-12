// 热更新（照 zhibo/mobile 通道：壳内静默检查 → 后台下载 → 提示安装）。
// 版本口径：APK versionCode = 100 + CI run_number，与 artifact 名 zleap-shell-* 对齐。
// 检查端点：热更新 Worker（Cloudflare Pages，大陆直连稳定），Worker 回源 GitHub API 取最新 artifact。
package com.zleap.app

import android.app.DownloadManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.database.Cursor
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Toast
import androidx.core.content.FileProvider
import org.json.JSONObject
import java.io.File
import java.util.zip.ZipFile

object ZleapUpdater {

    private const val TAG = "zleap-updater"
    private const val UPDATE_API = "https://zleap-update.pages.dev/api/update-android"
    private const val CHECK_DELAY_MS = 4000L // 等首屏渲染完再查，不抢带宽

    fun startCheck(context: Context, currentVersionCode: Int) {
        Handler(Looper.getMainLooper()).postDelayed({
            Thread {
                try {
                    val url = java.net.URL(UPDATE_API)
                    val conn = url.openConnection() as java.net.HttpURLConnection
                    conn.connectTimeout = 8000
                    conn.readTimeout = 8000
                    conn.setRequestProperty("User-Agent", "zleap-shell-checker/1.0")
                    if (conn.responseCode != 200) {
                        Log.w(TAG, "update api ${conn.responseCode}, skip")
                        return@Thread
                    }
                    val body = conn.inputStream.bufferedReader().use { it.readText() }
                    val json = JSONObject(body)
                    if (!json.optBoolean("ok", false)) {
                        Log.w(TAG, "update api ok=false: ${json.optString("error")}")
                        return@Thread
                    }
                    val latest = json.optInt("version_code", 0)
                    if (latest <= currentVersionCode) {
                        Log.i(TAG, "up to date ($currentVersionCode)")
                        return@Thread
                    }
                    var apkUrl = json.optString("download_proxy", "")
                    if (apkUrl.isEmpty()) apkUrl = json.optString("url", "")
                    Log.i(TAG, "new version $latest > $currentVersionCode, downloading")
                    downloadAndInstall(context, apkUrl, latest)
                } catch (e: Exception) {
                    Log.w(TAG, "check failed: ${e.message}")
                }
            }.start()
        }, CHECK_DELAY_MS)
    }

    private fun downloadAndInstall(context: Context, apkUrl: String, version: Int) {
        val dm = context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
        val req = DownloadManager.Request(Uri.parse(apkUrl))
            .setTitle("Zleap 更新 $version")
            .setDescription("后台下载中…")
            .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE)
            .setAllowedOverMetered(true)
            .setAllowedOverRoaming(true)
        val id = dm.enqueue(req)

        val receiver = object : BroadcastReceiver() {
            override fun onReceive(c: Context, intent: Intent) {
                val idToCheck = intent.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1L)
                if (idToCheck != id) return
                c.unregisterReceiver(this)
                val cursor: Cursor = dm.query(DownloadManager.Query().setFilterById(id)) ?: return
                if (!cursor.moveToFirst()) {
                    cursor.close()
                    return
                }
                val status = cursor.getInt(cursor.getColumnIndexOrThrow(DownloadManager.COLUMN_STATUS))
                if (status != DownloadManager.STATUS_SUCCESSFUL) {
                    Log.w(TAG, "download failed status=$status")
                    cursor.close()
                    return
                }
                val localUriStr = cursor.getString(
                    cursor.getColumnIndexOrThrow(DownloadManager.COLUMN_LOCAL_URI))
                cursor.close()
                installIfNewer(c, localUriStr, version)
            }
        }
        context.registerReceiver(receiver, IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE))
    }

    private fun installIfNewer(context: Context, localUriStr: String, newVersion: Int) {
        val localUri = Uri.parse(localUriStr)
        val path = localUri.lastPathSegment ?: return
        val zipFile = File(path)
        if (!zipFile.exists()) return

        // GitHub artifact zip：里面是 zleap-shell-N.apk，取第一个 .apk 条目
        val apkFile = File(context.cacheDir, "zleap-update-${newVersion}.apk")
        try {
            ZipFile(zipFile).use { zf ->
                val entry = zf.entries().asSequence()
                    .firstOrNull { it.name.endsWith(".apk", true) }
                    ?: throw IllegalStateException("no apk in artifact zip")
                zf.getInputStream(entry).use { input ->
                    apkFile.outputStream().use { output -> input.copyTo(output) }
                }
            }
            zipFile.delete()
        } catch (e: Exception) {
            Log.w(TAG, "unzip failed: ${e.message}")
            return
        }

        val pm = context.packageManager
        val installed = pm.getPackageInfo(context.packageName, 0).longVersionCode.toInt()
        if (newVersion <= installed) {
            Log.i(TAG, "downloaded not newer ($newVersion vs $installed), discard")
            apkFile.delete()
            return
        }
        val installUri = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N)
            FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", apkFile)
        else Uri.fromFile(apkFile)
        val intent = Intent(Intent.ACTION_VIEW).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_GRANT_READ_URI_PERMISSION
            setDataAndType(installUri, "application/vnd.android.package-archive")
        }
        Toast.makeText(context, "发现新版本 $newVersion，点击通知安装", Toast.LENGTH_LONG).show()
        context.startActivity(intent)
    }
}