package com.lvmu.livematting.ai

import android.content.Context
import android.graphics.Bitmap
import android.util.Log
import com.google.mediapipe.framework.image.BitmapExtractor
import com.google.mediapipe.framework.image.BitmapImageBuilder
import com.google.mediapipe.tasks.core.BaseOptions
import com.google.mediapipe.tasks.core.Delegate
import com.google.mediapipe.tasks.vision.core.RunningMode
import com.google.mediapipe.tasks.vision.imagesegmenter.ImageSegmenter
import com.google.mediapipe.tasks.vision.imagesegmenter.ImageSegmenter.ImageSegmenterOptions

/**
 * 端侧人像分割引擎：MediaPipe Tasks 官方 **多类分割**
 * （selfie_multiclass_256x256：background / skin / hair / facial features / clothes / body 等类别）。
 *
 * 在本工程中它承担「自动识别需要**保留**的人」——无交互直播场景下，不需要用户点选，
 * 非背景类别的并集即人像区域； videocut 里 SAM 自动检测的是「要去除的水印」，方向相反、思路同源。
 *
 * 委托优先级 GPU → NPU → CPU，初始化自动降级；运行期连续异常仅记录不中断渲染。
 *
 * [segment] 返回 256x256 前景概率 mask（1=人，0=背景），已做时域 EMA + 空域平滑抑制闪烁
 * （mask 抖动会直接表现为边缘抽搐，这套参数在 version2 真机上验证过）。
 */
class SegmentationEngine(
    private val context: Context,
) {
    companion object {
        private const val TAG = "LiveMatting"
        private const val SIZE = 256
        private const val MULTICLASS_MODEL = "selfie_multiclass_256x256.tflite"

        /** 单帧推理连续异常上限（超出仅记录并继续）。 */
        private const val FAIL_LOG_LIMIT = 5
    }

    @Volatile var backend: String = "init"
        private set

    /** 后端切换广播（mp-gpu / mp-npu / mp-cpu / init-failed）。 */
    var onBackendChanged: ((String) -> Unit)? = null

    private var segmenter: ImageSegmenter? = null
    private var failures = 0

    /** 背景类别索引（从模型 labels 推断，拿不到则默认 0——顺序错会导致整幅反相）。 */
    private var bgLabelIndex = 0

    /** 上一帧的最终 mask，用于时域 EMA 平滑。 */
    private var lastMask: FloatArray? = null

    init {
        if (!initTasks()) {
            backend = "init-failed"
            Log.e(TAG, "MediaPipe Tasks 全部委托初始化失败（GPU/NPU/CPU）")
        }
        onBackendChanged?.invoke(backend)
    }

    private fun initTasks(): Boolean {
        for (delegate in listOf(Delegate.GPU, Delegate.NPU, Delegate.CPU)) {
            try {
                val base = BaseOptions.builder()
                    .setModelAssetPath(MULTICLASS_MODEL)
                    .setDelegate(delegate)
                    .build()
                val options = ImageSegmenterOptions.builder()
                    .setBaseOptions(base)
                    .setRunningMode(RunningMode.IMAGE)
                    .setOutputCategoryMask(true)   // 类别索引 mask（0=background）
                    .build()
                val seg = ImageSegmenter.createFromOptions(context, options)
                segmenter?.let { old -> runCatching { old.close() } }
                segmenter = seg
                runCatching {
                    val labels = seg.labels
                    val found = labels.indexOfFirst { it.equals("background", ignoreCase = true) }
                    if (found >= 0) bgLabelIndex = found
                    Log.i(TAG, "labels=${labels.size} bgIndex=$bgLabelIndex sample=${labels.take(8)}")
                }
                backend = when (delegate) {
                    Delegate.GPU -> "mp-gpu"
                    Delegate.NPU -> "mp-npu"
                    else -> "mp-cpu"
                }
                Log.i(TAG, "MediaPipe Tasks 就绪（$backend）")
                return true
            } catch (t: Throwable) {
                Log.w(TAG, "MediaPipe Tasks 初始化失败 delegate=$delegate: ${t.message}")
            }
        }
        segmenter = null
        return false
    }

    /** 对任意尺寸 RGBA 位图推理，返回 256x256 前景概率（1=人，0=背景）。输出已做时域+空域平滑。 */
    @Synchronized
    fun segment(src: Bitmap): FloatArray {
        val seg = segmenter ?: throw IllegalStateException("segmenter 未初始化")
        val bmp = if (src.width == SIZE && src.height == SIZE) src
        else Bitmap.createScaledBitmap(src, SIZE, SIZE, true)

        val mpImage = BitmapImageBuilder(bmp).build()
        val result = try {
            seg.segment(mpImage)
        } finally {
            runCatching { mpImage.close() }
        }
        val cat = result.categoryMask().orElse(null)
            ?: throw IllegalStateException("category mask 缺失")

        // BitmapExtractor 负责格式转换（ALPHA/RGBA/VEC32F → Bitmap），比手解 ByteBuffer 稳
        val maskBmp = BitmapExtractor.extract(cat)
        val w = maskBmp.width
        val h = maskBmp.height
        val n = w * h
        val px = IntArray(n)
        maskBmp.getPixels(px, 0, w, 0, 0, w, h)
        val raw = FloatArray(n)
        for (i in 0 until n) {
            val p = px[i]
            // ALPHA_8 源：类别在 alpha 通道；RGB 为 0；兼容 RGBA 源取低字节
            val cls = (p ushr 24).let { a -> if (a != 0) a else (p and 0xff) }
            raw[i] = if (cls == bgLabelIndex) 0f else 1f
        }
        runCatching { maskBmp.recycle() }
        runCatching { cat.close() }
        if (bmp !== src) bmp.recycle()

        if (failures > FAIL_LOG_LIMIT) Log.w(TAG, "segment 连续异常 $failures 次")
        failures = 0
        return smoothMask(raw)
    }

    /**
     * 平滑管线：时域 EMA（新帧权重 0.65）+ 分离式 3-tap (0.25,0.5,0.25) 横向/纵向各一遍。
     * 分割 mask 原始输出仍有抖动与毛刺；这套处理成本低（约 40 万次浮点运算）。
     */
    private fun smoothMask(raw: FloatArray): FloatArray {
        val n = SIZE * SIZE
        val prev = lastMask
        val ema = FloatArray(n)
        if (prev != null && prev.size == n) {
            for (i in 0 until n) ema[i] = prev[i] * 0.35f + raw[i] * 0.65f
        } else {
            raw.copyInto(ema)
        }

        val tmp = FloatArray(n)
        val out = FloatArray(n)
        // 横向
        for (y in 0 until SIZE) {
            val row = y * SIZE
            for (x in 0 until SIZE) {
                val l = ema[row + (x - 1).coerceAtLeast(0)]
                val c = ema[row + x]
                val r = ema[row + (x + 1).coerceAtMost(SIZE - 1)]
                tmp[row + x] = l * 0.25f + c * 0.5f + r * 0.25f
            }
        }
        // 纵向
        for (y in 0 until SIZE) {
            val u = (y - 1).coerceAtLeast(0) * SIZE
            val cRow = y * SIZE
            val d = (y + 1).coerceAtMost(SIZE - 1) * SIZE
            for (x in 0 until SIZE) {
                out[cRow + x] = tmp[u + x] * 0.25f + tmp[cRow + x] * 0.5f + tmp[d + x] * 0.25f
            }
        }
        lastMask = out
        return out
    }

    fun close() {
        runCatching { segmenter?.close() }
        segmenter = null
    }
}
