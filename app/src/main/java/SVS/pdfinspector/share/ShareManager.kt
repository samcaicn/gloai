package SVS.pdfinspector.share

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import java.io.InputStream
import java.io.OutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.util.UUID

/**
 * Online sharing client for ppt.tuptup.top.
 *
 * The site's upload chain (all endpoints are anonymous-capable):
 *   1. POST https://ppt.tuptup.top/api/token  {ext,size,name}
 *        -> {token, key, uploadUrl}
 *   2. POST <uploadUrl>   multipart form: token, key, file  (Qiniu direct upload)
 *   3. POST https://ppt.tuptup.top/api/share  {t:"pdf", k:key, n:name, s:size}
 *        -> {code}
 *   Share link = https://ppt.tuptup.top/share.html?code=<code>
 *
 * Implemented with plain HttpURLConnection + org.json — no new dependency,
 * keeping the CI build lean and reliable.
 */
object ShareManager {

    private const val SITE = "https://ppt.tuptup.top"
    private const val TOKEN_URL = "$SITE/api/token"
    private const val SHARE_URL = "$SITE/api/share"
    const val SHARE_PAGE = "$SITE/share.html"
    const val HOME_URL = "$SITE/"

    private const val CONNECT_TIMEOUT = 15_000
    private const val READ_TIMEOUT = 30_000

    data class Cred(val token: String, val key: String, val uploadUrl: String)
    sealed class UploadResult {
        data class Success(val code: String, val link: String) : UploadResult()
        data object Failed : UploadResult()
    }

    /** Full pipeline: issue token -> Qiniu upload -> register short code. */
    suspend fun uploadPdf(
        file: File,
        displayName: String,
        onProgress: (Int) -> Unit,
    ): UploadResult = withContext(Dispatchers.IO) {
        try {
            val size = file.length()
            if (size == 0L) return@withContext UploadResult.Failed
            val cred = requestToken("pdf", size, displayName)
                ?: return@withContext UploadResult.Failed
            if (!uploadToQiniu(cred, file, onProgress)) return@withContext UploadResult.Failed
            val code = registerShare(cred.key, displayName, size)
                ?: return@withContext UploadResult.Failed
            UploadResult.Success(code, "$SHARE_PAGE?code=$code")
        } catch (t: Throwable) {
            UploadResult.Failed
        }
    }

    private fun requestToken(ext: String, size: Long, name: String): Cred? {
        val conn = URL(TOKEN_URL).openConnection() as HttpURLConnection
        conn.connectTimeout = CONNECT_TIMEOUT
        conn.readTimeout = READ_TIMEOUT
        conn.requestMethod = "POST"
        conn.setRequestProperty("Content-Type", "application/json; charset=utf-8")
        conn.doOutput = true
        val body = JSONObject().apply {
            put("ext", ext)
            put("size", size)
            put("name", name)
        }.toString()
        conn.outputStream.use { it.write(body.toByteArray(Charsets.UTF_8)) }
        if (conn.responseCode !in 200..299) return null
        val json = JSONObject(conn.inputStream.use { it.readBytes().toString(Charsets.UTF_8) })
        val token = json.optString("token", "")
        val key = json.optString("key", "")
        val uploadUrl = json.optString("uploadUrl", "https://upload-z2.qiniup.com")
        if (token.isBlank() || key.isBlank()) return null
        return Cred(token, key, uploadUrl)
    }

    /** Qiniu multipart/form-data upload with progress callback (0..100). */
    private fun uploadToQiniu(cred: Cred, file: File, onProgress: (Int) -> Unit): Boolean {
        val boundary = "----pdfedit" + UUID.randomUUID().toString().replace("-", "")
        val conn = URL(cred.uploadUrl).openConnection() as HttpURLConnection
        conn.connectTimeout = CONNECT_TIMEOUT
        conn.readTimeout = 60_000
        conn.requestMethod = "POST"
        conn.doOutput = true
        conn.setRequestProperty("Content-Type", "multipart/form-data; boundary=$boundary")
        conn.setFixedLengthStreamingMode(calcBodyLength(cred, file, boundary))

        val out: OutputStream = conn.outputStream
        out.use { os ->
            writeField(os, boundary, "token", cred.token)
            writeField(os, boundary, "key", cred.key)
            // file field: Qiniu reads the file content from the "file" part
            val head = StringBuilder()
            head.append("--$boundary\r\n")
            head.append("Content-Disposition: form-data; name=\"file\"; filename=\"upload.pdf\"\r\n")
            head.append("Content-Type: application/pdf\r\n\r\n")
            os.write(head.toString().toByteArray(Charsets.UTF_8))
            val input: InputStream = file.inputStream()
            input.use { ins ->
                val buf = ByteArray(16 * 1024)
                var total = 0L
                var lastPct = -1
                while (true) {
                    val n = ins.read(buf)
                    if (n <= 0) break
                    os.write(buf, 0, n)
                    total += n
                    val pct = (total * 100 / file.length()).toInt().coerceIn(0, 100)
                    if (pct != lastPct) {
                        lastPct = pct
                        // progress callback may be called from IO thread; caller routes to Main
                        onProgress(pct)
                    }
                }
            }
            os.write("\r\n--$boundary--\r\n".toByteArray(Charsets.UTF_8))
        }
        val code = conn.responseCode
        if (code !in 200..299) return false
        // Qiniu returns {"key":..., "hash":...}; presence of key means success.
        val resp = conn.inputStream.use { it.readBytes().toString(Charsets.UTF_8) }
        return try {
            JSONObject(resp).optString("key", "").isNotBlank()
        } catch (t: Throwable) {
            code in 200..299
        }
    }

    private fun registerShare(key: String, name: String, size: Long): String? {
        val conn = URL(SHARE_URL).openConnection() as HttpURLConnection
        conn.connectTimeout = CONNECT_TIMEOUT
        conn.readTimeout = READ_TIMEOUT
        conn.requestMethod = "POST"
        conn.setRequestProperty("Content-Type", "application/json; charset=utf-8")
        conn.doOutput = true
        val body = JSONObject().apply {
            put("t", "pdf")
            put("k", key)
            put("n", name)
            put("s", size)
        }.toString()
        conn.outputStream.use { it.write(body.toByteArray(Charsets.UTF_8)) }
        if (conn.responseCode !in 200..299) return null
        val json = JSONObject(conn.inputStream.use { it.readBytes().toString(Charsets.UTF_8) })
        return json.optString("code", "").takeIf { it.matches(Regex("\\d{8}")) }
    }

    private fun writeField(os: OutputStream, boundary: String, name: String, value: String) {
        val part = "--$boundary\r\n" +
            "Content-Disposition: form-data; name=\"$name\"\r\n\r\n" +
            "$value\r\n"
        os.write(part.toByteArray(Charsets.UTF_8))
    }

    private fun calcBodyLength(cred: Cred, file: File, boundary: String): Long {
        val fieldToken = ("--$boundary\r\nContent-Disposition: form-data; name=\"token\"\r\n\r\n" +
            "${cred.token}\r\n").toByteArray(Charsets.UTF_8).size
        val fieldKey = ("--$boundary\r\nContent-Disposition: form-data; name=\"key\"\r\n\r\n" +
            "${cred.key}\r\n").toByteArray(Charsets.UTF_8).size
        val fileHead = ("--$boundary\r\n" +
            "Content-Disposition: form-data; name=\"file\"; filename=\"upload.pdf\"\r\n" +
            "Content-Type: application/pdf\r\n\r\n").toByteArray(Charsets.UTF_8).size
        val tail = "\r\n--$boundary--\r\n".toByteArray(Charsets.UTF_8).size
        return (fieldToken + fieldKey + fileHead + file.length() + tail).toLong()
    }
}
