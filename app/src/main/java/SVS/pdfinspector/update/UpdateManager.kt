package SVS.pdfinspector.update

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.io.File
import java.io.InputStream
import java.net.HttpURLConnection
import java.net.URL
import java.util.zip.ZipFile
import SVS.pdfinspector.BuildConfig

/**
 * Auto-update channel (mirror-first, fallback chain).
 *
 * 大陆设备直连 api.github.com / github.com release asset 会超时（实测 000/20s），
 * 因此参照同账号 speech/mika 项目的多源兜底思路：
 *   1) 元数据接口与 APK 下载都先走公共 GitHub 中转镜像（ghfast.top / gh-proxy.com …），
 *      这些镜像等价于别人搭好的下载 worker，大陆可达（实测 206）。
 *   2) 每个源失败自动切下一个，最后才试官方直连（海外/无墙环境可直连）。
 *   3) 成功判据不依赖 content-length（Cloudflare chunked/gzip 时不可靠，照 speech 版经验），
 *      用「字节数 > 1MB + ZIP 中央目录能解析出 classes.dex」双重校验，避免把截断页当 APK。
 *
 * CI 每次构建发布公开 Release：tag `pdfedit-v<versionCode>` + asset `pdfedit-arm64.apk`。
 * 固定签名，装包时系统按同签名覆盖安装、保留数据。
 */
object UpdateManager {

    private const val TAG_PREFIX = "pdfedit-v"
    private const val ASSET_NAME = "pdfedit-arm64.apk"
    private const val CONNECT_TIMEOUT = 12_000
    private const val READ_TIMEOUT = 60_000
    private const val MIN_APK_BYTES = 1_000_000L

    // 待安装标记：下载成功后记录到本地，下次启动时由 App 自动拉起安装器替换。
    private const val PREFS_NAME = "pdfedit_update"
    private const val KEY_PENDING_CODE = "pending_version_code"
    private const val KEY_PENDING_PATH = "pending_apk_path"
    private const val CHECK_INTERVAL_MS = 6 * 3600_000L
    private const val KEY_LAST_CHECK = "last_auto_check"

    private fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    /**
     * api.github.com releases feed 的中转前缀（按优先级）。空串=官方直连。
     * 实测(2026-12)：ghfast.top / ghproxy.net 对 API 请求回 403「Invalid input」，
     * 只有 gh-proxy.com 能转发 JSON；官方直连在国内时通时不通，放其后兜底。
     */
    private val API_MIRRORS = listOf(
        "https://gh-proxy.com/",
        "", // 官方直连兜底
    )

    /** release asset 下载的中转前缀，按实测速度排序；空串=官方兜底。 */
    private val DOWNLOAD_MIRRORS = listOf(
        "https://ghfast.top/",
        "https://gh-proxy.com/",
        "https://ghproxy.net/",
        "",
    )

    private const val RELEASES_PATH =
        "https://api.github.com/repos/samcaicn/gloai/releases?per_page=100"
    private const val BROWSER_UA =
        "Mozilla/5.0 (Linux; Android 12; Pixel 5) AppleWebKit/537.36 " +
            "(KHTML, like Gecko) Chrome/131.0.0.0 Mobile Safari/537.36"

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

    /** 把官方 URL 套上镜像前缀；prefix 为空返回原 URL。 */
    private fun withMirror(prefix: String, official: String): String =
        if (prefix.isEmpty()) official else prefix.trimEnd('/') + "/" + official

    /** 通用 GET，返回 (code, body)；异常返回 null。 */
    private fun httpGet(url: String, accept: String?, readTimeout: Int = READ_TIMEOUT): Pair<Int, String>? {
        var conn: HttpURLConnection? = null
        try {
            conn = (URL(url).openConnection() as HttpURLConnection).apply {
                connectTimeout = CONNECT_TIMEOUT
                this.readTimeout = readTimeout
                setRequestProperty("User-Agent", BROWSER_UA)
                if (accept != null) setRequestProperty("Accept", accept)
                instanceFollowRedirects = true
            }
            val code = conn.responseCode
            val stream = if (code in 200..299) conn.inputStream else conn.errorStream
            val body = stream?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }.orEmpty()
            return code to body
        } catch (t: Throwable) {
            return null
        } finally {
            conn?.disconnect()
        }
    }

    /** 依次尝试各元数据镜像，取最高版本号的 pdfedit release。 */
    suspend fun check(): CheckResult = withContext(Dispatchers.IO) {
        for (prefix in API_MIRRORS) {
            val resp = httpGet(
                withMirror(prefix, RELEASES_PATH),
                "application/vnd.github+json",
                readTimeout = 20_000,
            ) ?: continue
            if (resp.first !in 200..299) continue
            val parsed = parseReleases(resp.second) ?: continue
            return@withContext if (parsed.versionCode > BuildConfig.VERSION_CODE) {
                CheckResult.Available(parsed)
            } else {
                CheckResult.UpToDate
            }
        }
        // 有响应但没解析出目标 release，仍算失败（UI 层统一提示检查失败）。
        CheckResult.Failed
    }

    /** 从 releases JSON 里挑 tag=pdfedit-v<num> 且带 asset 的最新一条。 */
    private fun parseReleases(body: String): Release? {
        val releases = try {
            JSONArray(body)
        } catch (t: Throwable) {
            return null
        }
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
        return best
    }

    /**
     * 下载 APK：镜像链逐个尝试，每个源单轮下载 + 完整性校验。
     * onProgress 收到 0..100（单轮内），切源时回到 0。
     */
    suspend fun download(
        context: Context,
        release: Release,
        onProgress: (Int) -> Unit,
    ): File? = withContext(Dispatchers.IO) {
        // 必须落在 file_paths.xml 授权的 cache/updates/ 下，否则 FileProvider.getUriForFile
        // 抛「Failed to find configured root」——APK 下好了却在拉起安装器时失败。
        val outDir = File(context.cacheDir, "updates").apply { mkdirs() }
        val out = File(outDir, "update-${release.versionCode}.apk")
        for (prefix in DOWNLOAD_MIRRORS) {
            val url = withMirror(prefix, release.apkUrl)
            val ok = tryDownload(url, out, release.apkSize, onProgress)
            if (ok) return@withContext out
        }
        if (out.exists()) out.delete()
        null
    }

    /** 单源下载 + 校验；成功 true，任何失败 false（删除半成品）。 */
    private suspend fun tryDownload(
        url: String,
        out: File,
        expectedSize: Long,
        onProgress: (Int) -> Unit,
    ): Boolean {
        var conn: HttpURLConnection? = null
        if (out.exists()) out.delete()
        try {
            conn = (URL(url).openConnection() as HttpURLConnection).apply {
                connectTimeout = CONNECT_TIMEOUT
                readTimeout = READ_TIMEOUT
                setRequestProperty("User-Agent", BROWSER_UA)
                instanceFollowRedirects = true
            }
            val code = conn.responseCode
            if (code !in 200..299) return false
            val total = if (expectedSize > 0) expectedSize else conn.contentLengthLong
            var downloaded = 0L
            var lastPct = -1
            conn.inputStream.use { input: InputStream ->
                out.outputStream().use { output ->
                    val buf = ByteArray(64 * 1024)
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
            if (!isPlausibleApk(out)) {
                out.delete()
                return false
            }
            return true
        } catch (t: Throwable) {
            if (out.exists()) out.delete()
            return false
        } finally {
            conn?.disconnect()
        }
    }

    /**
     * 不依赖 content-length 的完整性判据：
     *   1) 体积 > 1MB；2) ZIP 中央目录能打开且含 classes.dex（APK 都满足）。
     * 镜像偶尔回「错误 HTML 页」或被截断，这条能挡住。
     */
    private fun isPlausibleApk(file: File): Boolean {
        if (!file.exists() || file.length() < MIN_APK_BYTES) return false
        return try {
            ZipFile(file).use { zf ->
                val names = zf.entries().toList().map { it.name }
                names.any { it == "classes.dex" || it.startsWith("classes") && it.endsWith(".dex") }
            }
        } catch (t: Throwable) {
            false
        }
    }

    // ---------------------------------------------------------------------
    // 自动热更新调度：启动时后台静默检查+下载，下载好记 pending；
    // 下次启动时 consumePending() 交出 APK，由 App 拉起安装器替换。
    // ---------------------------------------------------------------------

    data class Pending(val versionCode: Int, val apk: File)

    /**
     * 应用启动时调用：后台限频检查更新，发现新版本就静默下载并标记待安装。
     * 全程无 UI、无通知；任何失败都吞掉，绝不影响主功能。
     * 6 小时内只真正检查一次，避免每次冷启动都打网络。
     */
    suspend fun autoUpdateIfDue(context: Context) = withContext(Dispatchers.IO) {
        try {
            val p = prefs(context)
            val now = System.currentTimeMillis()
            val last = p.getLong(KEY_LAST_CHECK, 0L)
            if (last > 0 && now - last < CHECK_INTERVAL_MS) return@withContext
            p.edit().putLong(KEY_LAST_CHECK, now).apply()

            // 已有更高版本的待安装包就不再重复下载。
            val existing = pendingInstall(context)
            if (existing != null) return@withContext

            when (val result = check()) {
                is CheckResult.Available -> {
                    val apk = download(context, result.release) { /* 后台静默，不报进度 */ }
                    if (apk != null) markPending(context, result.release.versionCode, apk)
                }
                else -> Unit
            }
        } catch (t: Throwable) {
            // 热更新绝不影响主功能
        }
    }

    /** 记录待安装包，供下次启动替换。 */
    fun markPending(context: Context, versionCode: Int, apk: File) {
        prefs(context).edit()
            .putInt(KEY_PENDING_CODE, versionCode)
            .putString(KEY_PENDING_PATH, apk.absolutePath)
            .apply()
    }

    /**
     * 取出待安装包。仅当标记的版本仍高于当前安装版本、且文件仍是合法 APK 时返回；
     * 否则判定已失效（已经装上 / 文件被清），清除标记并返回 null。
     */
    fun pendingInstall(context: Context): Pending? {
        val p = prefs(context)
        val code = p.getInt(KEY_PENDING_CODE, 0)
        val path = p.getString(KEY_PENDING_PATH, null)
        if (code <= BuildConfig.VERSION_CODE || path.isNullOrBlank()) {
            clearPending(context)
            return null
        }
        val apk = File(path)
        if (!isPlausibleApk(apk)) {
            clearPending(context)
            return null
        }
        return Pending(code, apk)
    }

    fun clearPending(context: Context) {
        prefs(context).edit()
            .remove(KEY_PENDING_CODE)
            .remove(KEY_PENDING_PATH)
            .apply()
    }

    /** Android 8+ 安装未知来源 APK 需要用户授权；未授权时拉起系统设置页引导。 */
    fun canInstall(context: Context): Boolean =
        android.os.Build.VERSION.SDK_INT < android.os.Build.VERSION_CODES.O ||
            context.packageManager.canRequestPackageInstalls()

    fun openInstallPermSettings(context: Context) {
        val i = Intent(android.provider.Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES).apply {
            data = Uri.parse("package:${context.packageName}")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(i)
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
