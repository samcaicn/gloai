package com.tuptup.speech.audio

import android.content.Context
import android.util.Log
import com.k2fsa.sherpa.onnx.FeatureConfig
import com.k2fsa.sherpa.onnx.OfflineModelConfig
import com.k2fsa.sherpa.onnx.OfflineRecognizer
import com.k2fsa.sherpa.onnx.OfflineRecognizerConfig
import com.k2fsa.sherpa.onnx.OfflineSenseVoiceModelConfig
import com.tuptup.speech.network.ModelCatalog
import com.tuptup.speech.network.ModelDownloader
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

/**
 * 端侧语音识别（第三条链路，零 Key、零流量）。
 *
 * 模型：SenseVoice Small int8（228MB，中英日韩粤），sherpa-onnx 原生。
 * 下载走大文件下载铁律：ModelCatalog 四层源（Azure/HF/魔搭/R2/GitHub）
 * → ModelDownloader 断点续传 + size/sha256 双校验。
 *
 * 识别为非流式整段：适合“长按说话松手出字”；持续模式由调用方用 VAD/能量门限切片后逐段送。
 * 输出带情绪/事件标签（<|NEUTRAL|> 等），喂 LLM 前必须剥掉，否则干扰角色回复
 * —— 与 TTS 不注入 [happy] 是同一类问题。
 */
class SenseVoiceAsr(private val ctx: Context) {

    companion object {
        private const val TAG = "SenseVoiceAsr"
        const val MODEL_DIR = "sense-voice"
        const val SAMPLE_RATE = 16000
        private const val MODEL_FILE = "model.int8.onnx"
        private const val TOKENS_FILE = "tokens.txt"

        /** 剥掉 SenseVoice 的情绪/事件标签，如 <|NEUTRAL|><|Speech|>、<|zh|> 等 */
        fun clean(text: String): String =
            text.replace(Regex("<\\|[^|]*\\|>"), "").trim()
    }

    private val downloader = ModelDownloader(ctx)

    /** 模型目录：外部私有目录优先（可 adb push 预置 228MB，免去慢速下载） */
    private val dir: File
        get() {
            val ext = try { ctx.getExternalFilesDir(null) } catch (_: Exception) { null }
            val target = if (ext != null) File(ext, MODEL_DIR) else File(ctx.filesDir, MODEL_DIR)
            if (!target.exists()) target.mkdirs()
            return target
        }

    val modelDir: File get() = dir

    @Volatile private var recognizer: OfflineRecognizer? = null
    private val initLock = Any()

    val isDownloaded: Boolean
        get() = File(dir, MODEL_FILE).length() > 200_000_000 && File(dir, TOKENS_FILE).length() > 100_000

    val isReady: Boolean get() = recognizer != null

    /** 下载模型；onProgress(done, total, name)。优先用在线 manifest，失败回退内置源。 */
    suspend fun download(onProgress: (Int, Int, String) -> Unit): Boolean = withContext(Dispatchers.IO) {
        val specs = ModelCatalog.loadCachedManifest(ctx)
            ?: ModelCatalog.fetchManifest(downloader)
            ?: ModelCatalog.senseVoiceSpecs()
        try {
            specs.forEachIndexed { i, spec ->
                onProgress(i, specs.size, spec.name)
                val r = downloader.ensure(spec, dir) { done, total, name ->
                    if (total > 0) onProgress(i, specs.size, "$name ${done * 100 / total}%")
                }
                if (r is ModelDownloader.Result.Fail) throw IllegalStateException(r.reason)
            }
            onProgress(specs.size, specs.size, "完成")
            true
        } catch (e: Exception) {
            Log.w(TAG, "download failed: ${e.message}")
            false
        }
    }

    /** 初始化 OfflineRecognizer（首次较慢，加载 228MB 模型） */
    suspend fun init(): Boolean = withContext(Dispatchers.Default) { initBlocking() }

    private fun initBlocking(): Boolean {
        if (recognizer != null) return true
        synchronized(initLock) {
            if (recognizer != null) return true
            if (!isDownloaded) {
                Log.w(TAG, "model not complete in ${dir.absolutePath}")
                return false
            }
            return try {
                val d = dir.absolutePath
                val config = OfflineRecognizerConfig(
                    featConfig = FeatureConfig(sampleRate = SAMPLE_RATE, featureDim = 80),
                    modelConfig = OfflineModelConfig(
                        senseVoice = OfflineSenseVoiceModelConfig(
                            model = "$d/$MODEL_FILE",
                            language = "auto",       // 中英日韩粤自动识别
                            useInverseTextNormalization = true  // 数字/标点规范化
                        ),
                        tokens = "$d/$TOKENS_FILE",
                        numThreads = 4,
                        provider = "cpu"
                    )
                )
                recognizer = OfflineRecognizer(config = config)
                Log.d(TAG, "SenseVoice init OK")
                true
            } catch (e: Exception) {
                Log.w(TAG, "SenseVoice init failed: ${e.message}")
                false
            }
        }
    }

    /**
     * 识别一段 16k 单声道归一化浮点采样（sherpa-onnx 2.0.3 的 acceptWaveform 要 FloatArray，非 ShortArray）。
     * @return 干净文本（已剥标签）；失败返回 null。
     */
    suspend fun recognize(samples: FloatArray): String? = withContext(Dispatchers.Default) {
        if (!init()) return@withContext null
        if (samples.isEmpty()) return@withContext null
        try {
            val stream = recognizer!!.createStream()
            try {
                stream.acceptWaveform(samples, SAMPLE_RATE)
                recognizer!!.decode(stream)
                val raw = recognizer!!.getResult(stream).text
                val text = clean(raw)
                Log.d(TAG, "recognized(raw=$raw -> clean=$text)")
                text.ifBlank { null }
            } finally {
                stream.release()
            }
        } catch (e: Exception) {
            Log.w(TAG, "recognize failed: ${e.message}")
            null
        }
    }

    /** Byte 数组（MicCapture 输出的 16bit PCM 小端）转归一化 FloatArray（/32768，[-1,1]） */
    fun bytesToFloats(bytes: ByteArray): FloatArray {
        val n = bytes.size / 2
        val out = FloatArray(n)
        for (i in 0 until n) {
            val s = ((bytes[i * 2].toInt() and 0xFF) or
                    ((bytes[i * 2 + 1].toInt() and 0xFF) shl 8)).toShort()
            out[i] = s / 32768f
        }
        return out
    }

    fun release() {
        synchronized(initLock) {
            try { recognizer?.release() } catch (_: Exception) {}
            recognizer = null
        }
    }
}
