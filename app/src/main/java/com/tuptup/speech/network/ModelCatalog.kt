package com.tuptup.speech.network

import android.content.Context
import android.util.Log
import org.json.JSONObject
import java.io.File

/**
 * 模型清单 = 大文件下载铁律的“单一事实源”。
 *
 * 每个模型文件集中定义四层源（AZURE/HF/MODELSCOPE/R2/GITHUB），下载器按铁律
 * 顺序 fallback。运行时优先读在线 manifest（由 GitHub Action 构建时翻译 Azure
 * 直链生成），读不到就用本文件内置兜底。
 *
 * ── 为什么 Azure 直链要构建时翻译 ──
 * GitHub Release asset 的直链（release-assets.githubusercontent.com，Azure CDN）
 * 带 1 小时签名，无法固化在客户端。GitHub Action 在上传 asset 后立即解析 302
 * 生成新鲜直链写入 manifest；客户端拉取 manifest 即用。过期则自动 fallback 到
 * HF 镜像 / 魔搭 / R2，永远有路可走。
 *
 * ── 魔搭 / R2 为什么可配置 ──
 * 官方 SenseVoice 在魔搭无对应 sherpa-onnx 镜像，R2 桶地址因人而异。二者留
 * 可配置 base，由 manifest 或用户填入自己的镜像地址；不硬编码不存在的仓库。
 */
object ModelCatalog {

    private const val TAG = "ModelCatalog"

    /** 在线 manifest：GitHub Action 生成后推到 R2/ Pages；客户端启动拉一次 */
    const val MANIFEST_URL = "https://kuaizhibo-update.pages.dev/model-manifest.json"
    private const val MANIFEST_FILE = "model-manifest.json"

    // ── 各源 base（内置兜底；manifest 可覆盖）────────────────────────
    private const val HF_SHERPA = "https://hf-mirror.com/csukuangfj/sherpa-onnx-sense-voice-zh-en-ja-ko-yue-2024-07-17/resolve/main"

    /** GitHub Release tag（Action 把散文件上传到这个 release，Azure 直链由此翻译） */
    private const val GH_RELEASE = "https://github.com/samcaicn/gloai/releases/download/asr-models"

    /** 魔搭：置空=未配置；填自己的镜像 base 如 https://www.modelscope.cn/models/<ns>/<repo>/resolve/master */
    private const val MODELSCOPE_BASE = ""

    /** R2 兜底桶：置空=未配置；填 https://<bucket>.r2.dev/sense-voice */
    private const val R2_BASE = ""

    /** SenseVoice int8 模型文件（本地固定文件名） */
    val SENSE_VOICE_FILES = listOf("model.int8.onnx", "tokens.txt")

    /** 内置最小字节数（防止下到 HTML 错误页当成功） */
    private val MIN_BYTES = mapOf(
        "model.int8.onnx" to 200_000_000L,
        "tokens.txt" to 100_000L
    )

    /** sha256 由 manifest 提供；内置为空（靠 size 下限兜底） */
    private val BUILTIN_SHA256 = mapOf<String, String>()

    /** 生成内置 FileSpec（无 manifest 时用） */
    fun senseVoiceSpec(name: String): ModelDownloader.FileSpec {
        val sources = mutableListOf<ModelDownloader.ModelSource>()
        // Azure：内置没有新鲜直链，留空由 manifest 注入
        sources += ModelDownloader.ModelSource(ModelDownloader.Source.AZURE, "")
        sources += ModelDownloader.ModelSource(ModelDownloader.Source.HF, "$HF_SHERPA/$name")
        if (MODELSCOPE_BASE.isNotBlank())
            sources += ModelDownloader.ModelSource(ModelDownloader.Source.MODELSCOPE, "$MODELSCOPE_BASE/$name")
        if (R2_BASE.isNotBlank())
            sources += ModelDownloader.ModelSource(ModelDownloader.Source.R2, "$R2_BASE/$name")
        sources += ModelDownloader.ModelSource(ModelDownloader.Source.GITHUB, "$GH_RELEASE/$name")
        return ModelDownloader.FileSpec(
            name = name,
            sources = sources,
            minBytes = MIN_BYTES[name] ?: 1_000L,
            sha256 = BUILTIN_SHA256[name]
        )
    }

    fun senseVoiceSpecs(): List<ModelDownloader.FileSpec> = SENSE_VOICE_FILES.map { senseVoiceSpec(it) }

    /**
     * 从在线 manifest 解析 FileSpec 列表，覆盖内置源。
     * manifest 格式（GitHub Action 生成）：
     * {
     *   "version": 1, "model": "sense-voice-int8",
     *   "generatedAt": "...",
     *   "files": {
     *     "model.int8.onnx": {
     *        "size": 239123456, "sha256": "...",
     *        "urls": { "AZURE": "https://release-assets...", "HF": "...",
     *                  "MODELSCOPE": "...", "R2": "...", "GITHUB": "..." }
     *     }, ...
     *   }
     * }
     */
    fun parseManifest(json: String): List<ModelDownloader.FileSpec>? = try {
        val root = JSONObject(json)
        val files = root.optJSONObject("files") ?: return null
        val result = mutableListOf<ModelDownloader.FileSpec>()
        for (name in SENSE_VOICE_FILES) {
            val obj = files.optJSONObject(name) ?: continue
            val urls = obj.optJSONObject("urls") ?: continue
            val sources = mutableListOf<ModelDownloader.ModelSource>()
            for (kind in ModelDownloader.Source.ORDER) {
                val u = urls.optString(kind.name, "")
                if (u.isNotBlank()) sources += ModelDownloader.ModelSource(kind, u)
            }
            // 用 manifest 的 size 做校验（留 5% 余量容纳统计口径差异）
            val size = obj.optLong("size", 0L)
            val minBytes = if (size > 0) (size * 0.95).toLong() else (MIN_BYTES[name] ?: 1_000L)
            result += ModelDownloader.FileSpec(
                name = name, sources = sources, minBytes = minBytes,
                sha256 = obj.optString("sha256", "").ifBlank { null }
            )
        }
        if (result.size == SENSE_VOICE_FILES.size) result else null
    } catch (e: Exception) {
        Log.w(TAG, "parseManifest failed: ${e.message}")
        null
    }

    /** 拉取在线 manifest；失败返回 null（调用方回退内置 spec） */
    fun fetchManifest(downloader: ModelDownloader): List<ModelDownloader.FileSpec>? {
        return try {
            val url = java.net.URL(MANIFEST_URL)
            val conn = url.openConnection() as java.net.HttpURLConnection
            conn.connectTimeout = 10_000
            conn.readTimeout = 15_000
            val text = conn.inputStream.bufferedReader().use { it.readText() }
            conn.disconnect()
            parseManifest(text)
        } catch (e: Exception) {
            Log.w(TAG, "fetchManifest failed (use builtin): ${e.message}")
            null
        }
    }

    /** 把 manifest 缓存到本地，供离线启动读取 */
    fun saveManifest(ctx: Context, text: String) {
        try { File(ctx.filesDir, MANIFEST_FILE).writeText(text) } catch (_: Exception) {}
    }

    fun loadCachedManifest(ctx: Context): List<ModelDownloader.FileSpec>? {
        return try {
            val f = File(ctx.filesDir, MANIFEST_FILE)
            if (f.exists()) parseManifest(f.readText()) else null
        } catch (_: Exception) { null }
    }
}
