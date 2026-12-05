package com.tuptup.speech.network

import android.content.Context
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import java.io.File
import java.io.FileOutputStream
import java.io.RandomAccessFile
import java.security.MessageDigest
import java.util.concurrent.TimeUnit

/**
 * ============================================================================
 * 大文件下载铁律（所有项目通用）—— 多源 fallback 下载器
 * ============================================================================
 *
 * 【源优先级】构建时由 GitHub Action 写入 manifest，运行时按顺序逐个尝试，
 * 任一源成功即停；全部失败才抛错。顺序按“国内可达性 + 速度”排序：
 *
 *   ① AZURE     GitHub Release asset 的 302 直链（release-assets.githubusercontent.com，
 *               国内快）。签名 1 小时过期 → 构建时翻译写入，运行时过期自动 fallback。
 *   ② HF        hf-mirror.com 镜像（国内稳定，作为首选在线源）
 *   ③ MODELSCOPE 魔搭 modelscope.cn（国内源，HF 挂了顶上）
 *   ④ R2        自建 R2 静态资源桶（ *.r2.dev，最终兜底，永不失效）
 *   ⑤ GITHUB    github.com 中转链接（永久但国内慢，最后兜底；OkHttp 自动跟 302）
 *
 * 【可靠性】
 *   - Range 断点续传：网络中断后从 .part 已下字节续传（同源才续，切源重置）
 *   - 完整性校验：size 下限 + 可选 sha256（强校验，防止半包/串源）
 *   - 原子落盘：先写 .part，校验通过再 renameTo 目标，绝不留下坏文件
 *   - 失败切换：某源异常立即记日志并切下一源，不让单源失败拖垮整体
 *
 * 【用法】
 *   val spec = FileSpec("model.int8.onnx", listOf(
 *       ModelSource.AZURE to "...", ModelSource.HF to "...", ...
 *   ), minBytes = 200_000_000, sha256 = "abc...")
 *   downloader.ensure(spec, dir) { done, total, name -> ... }
 *
 * 本类不依赖任何业务代码，可整文件复制到其他项目复用。
 */
class ModelDownloader(private val ctx: Context) {

    companion object {
        private const val TAG = "ModelDownloader"
        private const val BUF = 1 shl 16 // 64KB
    }

    /** 源类型：决定 fallback 顺序与日志标识 */
    enum class Source(val label: String) {
        AZURE("Azure直链"), HF("HF镜像"), MODELSCOPE("魔搭"), R2("R2兜底"), GITHUB("GitHub中转");

        companion object {
            /** 铁律规定顺序 */
            val ORDER = listOf(AZURE, HF, MODELSCOPE, R2, GITHUB)
        }
    }

    data class ModelSource(val kind: Source, val url: String)

    /** 单个大文件的下载规格 */
    data class FileSpec(
        val name: String,
        val sources: List<ModelSource>,
        val minBytes: Long = 1_000,
        val sha256: String? = null
    ) {
        /** 按铁律顺序排列源（忽略调用方给的顺序，保证全局一致） */
        fun orderedSources(): List<ModelSource> =
            sources.sortedBy { Source.ORDER.indexOf(it.kind) }
    }

    /** 下载结果 */
    sealed class Result {
        data class Ok(val file: File, val via: Source) : Result()
        data class Fail(val reason: String) : Result()
    }

    private val client: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(120, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .followRedirects(true)          // GitHub 中转 → Azure 直链自动跟随
        .followSslRedirects(true)
        .retryOnConnectionFailure(true)
        .build()

    /**
     * 确保文件就绪：已存在且校验通过直接返回；否则按源顺序下载。
     * onProgress(已下载字节, 总字节[-1未知], 文件名)
     */
    suspend fun ensure(
        spec: FileSpec,
        dir: File,
        onProgress: (Long, Long, String) -> Unit = { _, _, _ -> }
    ): Result = withContext(Dispatchers.IO) {
        if (!dir.exists()) dir.mkdirs()
        val out = File(dir, spec.name)

        // 已有成品 → 校验后直接复用
        if (out.exists() && out.length() >= spec.minBytes && hashOk(out, spec.sha256)) {
            Log.d(TAG, "${spec.name} 已就绪 (${out.length()}B)，跳过下载")
            return@withContext Result.Ok(out, Source.HF) // via 仅占位，实际本地命中
        }

        var lastErr = "无可用源"
        for (src in spec.orderedSources()) {
            if (src.url.isBlank()) continue
            try {
                Log.d(TAG, "try ${src.kind.label}: ${src.url.take(120)}")
                downloadOne(src.url, out, spec, onProgress)
                onProgress(out.length(), out.length(), spec.name)
                Log.d(TAG, "OK ${spec.name} ${out.length()}B via ${src.kind.label}")
                return@withContext Result.Ok(out, src.kind)
            } catch (e: Exception) {
                lastErr = "${src.kind.label}: ${e.message}"
                Log.w(TAG, "source failed ${src.kind.label}: ${e.message}")
            }
        }
        Result.Fail(lastErr)
    }

    /** 批量确保多个文件，onProgress(完成数, 总数, 当前名) */
    suspend fun ensureAll(
        specs: List<FileSpec>,
        dir: File,
        onProgress: (Int, Int, String) -> Unit = { _, _, _ -> }
    ): List<Result> = withContext(Dispatchers.IO) {
        specs.mapIndexed { i, spec ->
            onProgress(i, specs.size, spec.name)
            val r = ensure(spec, dir) { done, total, name ->
                if (total > 0) onProgress(i + (done.toFloat() / total).coerceIn(0f, 1f).toInt(), specs.size, name)
                else onProgress(i, specs.size, name)
            }
            r
        }.also { onProgress(specs.size, specs.size, "完成") }
    }

    /** 单源下载：同源断点续传 + 原子落盘 + 校验 */
    private fun downloadOne(
        url: String,
        out: File,
        spec: FileSpec,
        onProgress: (Long, Long, String) -> Unit
    ) {
        val part = File(dirOf(out), out.name + ".part")
        val srcMark = File(dirOf(out), out.name + ".part.src")

        // 断点续传仅在“同一 URL”时有效：切源必须从头下，避免内容串味
        var resumeFrom = 0L
        if (part.exists()) {
            val prev = try { srcMark.readText() } catch (_: Exception) { "" }
            if (prev == url) resumeFrom = part.length() else {
                part.delete(); srcMark.delete()
            }
        }

        val builder = Request.Builder().url(url)
        if (resumeFrom > 0) builder.header("Range", "bytes=$resumeFrom-")
        val req = builder.build()

        client.newCall(req).execute().use { resp ->
            if (!resp.isSuccessful && resp.code != 206) {
                throw IllegalStateException("HTTP ${resp.code}")
            }
            val isPartial = resp.code == 206
            val append = isPartial && resumeFrom > 0
            if (append) {
                srcMark.writeText(url)
            } else {
                part.delete()
                srcMark.writeText(url)
            }

            val total = resp.body?.contentLength()?.takeIf { it > 0 }?.let {
                if (append) it + resumeFrom else it
            } ?: -1L

            val body = resp.body ?: throw IllegalStateException("空响应体")
            FileOutputStream(part, append).use { fos ->
                body.byteStream().use { input ->
                    val buf = ByteArray(BUF)
                    var written = if (append) resumeFrom else 0L
                    while (true) {
                        val n = input.read(buf)
                        if (n < 0) break
                        fos.write(buf, 0, n)
                        written += n
                        onProgress(written, total, spec.name)
                    }
                    fos.flush()
                }
            }

            // 校验：大小下限 + sha256
            if (part.length() < spec.minBytes) {
                throw IllegalStateException("文件过小 ${part.length()}B < ${spec.minBytes}B")
            }
            if (!hashOk(part, spec.sha256)) {
                throw IllegalStateException("sha256 校验失败（可能下到错误页/串源）")
            }

            // 原子落盘：删旧 + rename
            if (out.exists()) out.delete()
            if (!part.renameTo(out)) {
                // 跨目录 rename 可能失败，退化为复制
                val raf = RandomAccessFile(part, "r")
                FileOutputStream(out).use { o ->
                    val buf = ByteArray(BUF)
                    var n: Int
                    while (raf.read(buf).also { n = it } > 0) o.write(buf, 0, n)
                }
                raf.close()
                part.delete()
            }
            srcMark.delete()
        }
    }

    private fun dirOf(f: File): File = f.parentFile ?: File(".")

    /** sha256 校验；spec 未给 sha256 时只返回 true */
    private fun hashOk(f: File, sha256: String?): Boolean {
        if (sha256.isNullOrBlank()) return true
        try {
            val md = MessageDigest.getInstance("SHA-256")
            f.inputStream().use { input ->
                val buf = ByteArray(1 shl 20)
                while (true) {
                    val n = input.read(buf)
                    if (n < 0) break
                    md.update(buf, 0, n)
                }
            }
            val hex = md.digest().joinToString("") { "%02x".format(it) }
            return hex.equals(sha256, ignoreCase = true)
        } catch (e: Exception) {
            Log.w(TAG, "hash failed: ${e.message}")
            return false
        }
    }

    /**
     * GitHub Release asset URL → Azure 直链翻译。
     * 注意：需在能访问 github.com 的环境（CI/境外 Worker）调用；国内客户端直连
     * 通常拿不到 302。返回的直链带签名约 1 小时过期，务必运行时翻译或及时下载。
     */
    fun resolveAzure(githubReleaseUrl: String): String? {
        return try {
            val req = Request.Builder().url(githubReleaseUrl).head().build()
            client.newCall(req).execute().use { resp: Response ->
                if (resp.code in 300..399) resp.header("Location") else null
            }
        } catch (e: Exception) {
            Log.w(TAG, "resolveAzure failed: ${e.message}")
            null
        }
    }
}
