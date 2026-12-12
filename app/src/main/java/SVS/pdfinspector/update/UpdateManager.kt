package SVS.pdfinspector.update

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.io.File
import java.io.InputStream
import java.net.HttpURLConnection
import java.net.URL
import SVS.pdfinspector.BuildConfig

/**
 * Auto-update channel.
 *
 * Update source is a PUBLIC GitHub Releases feed: every CI build on the
 * pdfedit-apk branch publishes a release tagged `pdfedit-v<versionCode>` with
 * the signed arm64 APK attached. The app reads the feed anonymously (no token,
 * no login), picks the highest versionCode, downloads the asset to its own
 * cache and hands it to the system installer. Because CI always signs with the
 * same keystore, the system treats it as an in-place update and keeps app data.
 */
object UpdateManager {

    const val RELEASES_API = "https://api.github.com/repos/samcaicn/gloai/releases?per_page=100"
    private const val TAG_PREFIX = "pdfedit-v"
    private const val ASSET_NAME = "pdfedit-arm64.apk"
    private const val CONNECT_TIMEOUT = 12_000
    private const val READ_TIMEOUT = 20_000

    data class Release(
        val versionCode: Int,
        val versionLabel: String,
        val apkUrl: String,
        val apkSize: Long,
        val notes: String,
    )

    sealed class CheckResult {
        data class Available(val release: Release) : CheckResult()
        data object UpToDate : CheckResult()
        data object Failed : CheckResult()
    }

    /** Query the release feed and return the newest build, if any. */
    suspend fun check(): CheckResult = withContext(Dispatchers.IO) {
        try {
            val conn = URL(RELEASES_API).openConnection() as HttpURLConnection
            conn.connectTimeout = CONNECT_TIMEOUT
            conn.readTimeout = READ_TIMEOUT
            conn.setRequestProperty("Accept", "application/vnd.github+json")
            conn.setRequestProperty("User-Agent", "pdfedit-updater")
            val code = conn.responseCode
            if (code !in 200..299) return@withContext CheckResult.Failed
            val body = conn.inputStream.use { it.readBytes().toString(Charsets.UTF_8) }
            val releases = JSONArray(body)
            var best: Release? = null
            for (i in 0 until releases.length()) {
                val rel = releases.optJSONObject(i) ?: continue
                val tag = rel.optString("tag_name", "")
                if (!tag.startsWith(TAG_PREFIX)) continue
                val vc = tag.removePrefix(TAG_PREFIX).toIntOrNull() ?: continue
                var apkUrl = ""
                var apkSize = 0L
                val assets = rel.optJSONArray("assets")
                if (assets != null) {
                    for (j in 0 until assets.length()) {
                        val a = assets.optJSONObject(j) ?: continue
                        if (a.optString("name", "") == ASSET_NAME) {
                            apkUrl = a.optString("browser_download_url", "")
                            apkSize = a.optLong("size", 0L)
                            break
                        }
                    }
                }
                if (apkUrl.isEmpty()) continue
                if (best == null || vc > best!!.versionCode) {
                    best = Release(
                        versionCode = vc,
                        versionLabel = rel.optString("name", tag).ifBlank { tag },
                        apkUrl = apkUrl,
                        apkSize = apkSize,
                        notes = rel.optString("body", ""),
                    )
                }
            }
            val latest = best ?: return@withContext CheckResult.Failed
            if (latest.versionCode > BuildConfig.VERSION_CODE) {
                CheckResult.Available(latest)
            } else {
                CheckResult.UpToDate
            }
        } catch (t: Throwable) {
            CheckResult.Failed
        }
    }

    /**
     * Download the APK into the app's own cache and return the file.
     * onProgress receives 0..100.
     */
    suspend fun download(
        context: Context,
        release: Release,
        onProgress: (Int) -> Unit,
    ): File? = withContext(Dispatchers.IO) {
        try {
            val out = File(context.cacheDir, "update-${release.versionCode}.apk")
            if (out.exists()) out.delete()
            val conn = URL(release.apkUrl).openConnection() as HttpURLConnection
            conn.connectTimeout = CONNECT_TIMEOUT
            conn.readTimeout = 60_000
            conn.setRequestProperty("User-Agent", "pdfedit-updater")
            val code = conn.responseCode
            if (code !in 200..299) return@withContext null
            val total = if (release.apkSize > 0) release.apkSize else conn.contentLengthLong
            var downloaded = 0L
            var lastPct = -1
            conn.inputStream.use { input: InputStream ->
                out.outputStream().use { output ->
                    val buf = ByteArray(16 * 1024)
                    while (true) {
                        val n = input.read(buf)
                        if (n <= 0) break
                        output.write(buf, 0, n)
                        downloaded += n
                        if (total > 0) {
                            val pct = (downloaded * 100 / total).toInt().coerceIn(0, 100)
                            if (pct != lastPct) {
                                lastPct = pct
                                withContext(Dispatchers.Main) { onProgress(pct) }
                            }
                        }
                    }
                }
            }
            if (out.length() < 1024 * 1024) return@withContext null // sanity: APKs are >1MB
            out
        } catch (t: Throwable) {
            null
        }
    }

    /** Build an ACTION_VIEW intent that opens the system package installer. */
    fun installIntent(context: Context, apk: File): Intent {
        val uri: Uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            apk,
        )
        return Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
    }
}
