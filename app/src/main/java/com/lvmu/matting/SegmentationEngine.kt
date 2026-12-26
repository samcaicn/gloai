package com.lvmu.matting

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.util.Log
import org.tensorflow.lite.Interpreter
import org.tensorflow.lite.gpu.GpuDelegate
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.concurrent.atomic.AtomicBoolean

/**
 * 端侧 AI 抠图推理（TensorFlow Lite 直推 MediaPipe selfie_multiclass 模型）。
 *
 * 模型：selfie_multiclass_256x256.tflite（MediaPipe selfie_multiclass），输入 [1,256,256,3]
 * float32（mean=0,std=255），输出 [1,256,256,N]：N=1 时直接是前景概率；N>1 时假设 ch0 为背景，
 * 前景 = 1 - ch0（可由 composite 的 invert 兜底）。
 *
 * 后端优先级：GPU delegate（GpuDelegate）→ NNAPI（NPU/DSP/GPU）→ CPU 多线程。
 * GPU 初始化/运行失败、或输出明显无效（全 0/NaN）时自动降级，事件经 [onDegraded] 上抛。
 */
class SegmentationEngine(
    context: Context,
    modelAsset: String = "selfie_multiclass_256x256.tflite",
    private val threadCount: Int = 4,
) {
    companion object { private const val TAG = "MattingDemo" }

    private val size = 256
    private val pxBuf = IntArray(size * size)
    private val inFloats = FloatArray(size * size * 3)
    private var outTmp = FloatArray(0)                 // 多类输出缓冲复用（避免每帧 ~1.5MB 分配）
    private var smallBmp: Bitmap? = null                // 256x256 推理输入位图复用
    private var drawCanvas: Canvas? = null
    private val drawPaint = Paint(Paint.FILTER_BITMAP_FLAG)
    private val modelBytes: ByteArray

    private var interpreter: Interpreter
    private var gpuDelegate: GpuDelegate? = null          // 必须持有引用，防止 native 被 GC
    private var inputBuf: ByteBuffer
    private var outputBuf: ByteBuffer
    private var inputFB: java.nio.FloatBuffer
    private var outputFB: java.nio.FloatBuffer
    private var outChannels = 1
    private var multiClass = false
    private val degraded = AtomicBoolean(false)

    @Volatile var backend: String = "cpu"
        private set

    /** 后端发生降级时通知界面（参数为说明文案）。 */
    var onDegraded: ((String) -> Unit)? = null

    init {
        modelBytes = context.assets.open(modelAsset).use { it.readBytes() }
        interpreter = buildInterpreter(preferGpu = true)
        inputBuf = newInput()
        outputBuf = newOutput()
        inputFB = inputBuf.asFloatBuffer()
        outputFB = outputBuf.asFloatBuffer()

        // 形状自检：多类模型必须逐像素取 ch0，二分类模型直接读单通道。
        try {
            val inShape = interpreter.getInputTensor(0).shape()
            require(inShape.size == 4 && inShape[1] == size && inShape[2] == size) {
                "unexpected input shape: ${inShape.joinToString()}"
            }
            val outShape = interpreter.getOutputTensor(0).shape()
            val n = outShape.fold(1) { a, b -> a * b }
            if (n > size * size) {
                multiClass = true
                outChannels = n / (size * size)
            }
            Log.i(TAG, "SegmentationEngine ready: backend=$backend, outShape=${outShape.joinToString()}, multiClass=$multiClass")
        } catch (t: Throwable) {
            Log.w(TAG, "tensor shape check failed: ${t.message}")
        }
    }

    private fun modelBuffer(): ByteBuffer {
        val m = ByteBuffer.allocateDirect(modelBytes.size).order(ByteOrder.nativeOrder())
        m.put(modelBytes); m.rewind()
        return m
    }

    private fun buildInterpreter(preferGpu: Boolean): Interpreter {
        val opts = Interpreter.Options().apply { numThreads = threadCount }
        if (preferGpu && !degraded.get()) {
            try {
                val gpu = GpuDelegate()
                opts.addDelegate(gpu)
                gpuDelegate = gpu
                backend = "gpu"
                return Interpreter(modelBuffer(), opts)
            } catch (t: Throwable) {
                Log.w(TAG, "GPU delegate 初始化失败，回退 NNAPI/CPU: ${t.message}")
                onDegraded?.invoke("GPU 不可用，已切换 NNAPI/CPU")
            }
        }
        try {
            opts.setUseNNAPI(true)
            backend = "nnapi"
        } catch (_: Throwable) {
            backend = "cpu"
        }
        return Interpreter(modelBuffer(), opts)
    }

    private fun newInput(): ByteBuffer =
        ByteBuffer.allocateDirect(size * size * 3 * 4).order(ByteOrder.nativeOrder())

    private fun newOutput(): ByteBuffer {
        val n = interpreter.getOutputTensor(0).shape().fold(1) { a, b -> a * b }
        return ByteBuffer.allocateDirect(n * 4).order(ByteOrder.nativeOrder())
    }

    /** GPU 运行期失败（算子不支持、输出无效等）时重建为纯 CPU 解释器，仅一次。 */
    private fun rebuildCpu() {
        try { interpreter.close() } catch (_: Throwable) {}
        try { gpuDelegate?.close() } catch (_: Throwable) {}
        gpuDelegate = null
        degraded.set(true)
        backend = "cpu"
        interpreter = Interpreter(modelBuffer(), Interpreter.Options().apply { numThreads = threadCount })
        inputBuf = newInput()
        outputBuf = newOutput()
        inputFB = inputBuf.asFloatBuffer()
        outputFB = outputBuf.asFloatBuffer()
        onDegraded?.invoke("推理异常，已切换 CPU")
        Log.i(TAG, "SegmentationEngine rebuilt on CPU")
    }

    /**
     * 对任意尺寸 RGBA 位图推理，返回 256x256 的前景概率（1=人，0=背景）。
     * 入口加锁：复用的输入位图/缓冲为实例级，预览（分析线程）与导出（主线程）可能并发调用，串行化避免互踩。
     */
    @Synchronized
    fun segment(src: Bitmap): FloatArray {
        runOnce(src)?.let { return it }
        if (!degraded.get()) {
            Log.w(TAG, "推理运行失败（$backend），降级 CPU 重试")
            rebuildCpu()
            runOnce(src)?.let { return it }
        }
        throw IllegalStateException("segmentation failed on all backends")
    }

    private fun runOnce(src: Bitmap): FloatArray? {
        return try {
        val small = if (src.width == size && src.height == size) src
                    else {
                        // 复用上采样画布：Canvas 直接画缩放到固定 256x256 位图，避免每帧 createScaledBitmap 分配
                        val b = smallBmp ?: Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888).also { smallBmp = it }
                        val c = drawCanvas ?: Canvas(b).also { drawCanvas = it }
                        c.drawBitmap(src, null, RectF(0f, 0f, size.toFloat(), size.toFloat()), drawPaint)
                        b
                    }
        small.getPixels(pxBuf, 0, size, 0, 0, size, size)

        var j = 0
        for (p in pxBuf) {
            inFloats[j++] = ((p shr 16) and 0xFF) * (1f / 255f)
            inFloats[j++] = ((p shr 8) and 0xFF) * (1f / 255f)
            inFloats[j++] = (p and 0xFF) * (1f / 255f)
        }
        inputFB.position(0)
        inputFB.put(inFloats)
        inputBuf.rewind()

        outputBuf.rewind()
        interpreter.run(inputBuf, outputBuf)      // TFLite 只接受 ByteBuffer 直传
        outputBuf.rewind()

        val out = FloatArray(size * size)
        outputFB.position(0)
        if (!multiClass) {
            outputFB.get(out)
        } else {
            if (outTmp.size < size * size * outChannels) outTmp = FloatArray(size * size * outChannels)
            val tmp = outTmp
            outputFB.get(tmp)
            for (i in 0 until size * size) out[i] = 1f - tmp[i * outChannels]
        }

        // 输出有效性校验：全 0 / 含 NaN 视为无效（典型如 GPU 输出拷贝失败），触发降级链。
        var nonzero = 0
        for (v in out) {
            if (v.isNaN()) return null
            if (v != 0f && ++nonzero > 8) break
        }
        if (nonzero == 0) {
            Log.w(TAG, "runOnce: 输出全 0，视为无效 ($backend)")
            null
        } else out
        } catch (t: Throwable) {
            Log.w(TAG, "runOnce failed (${backend}): ${t.message}")
            null
        }
    }

    fun close() {
        try { interpreter.close() } catch (_: Throwable) {}
        try { gpuDelegate?.close() } catch (_: Throwable) {}
    }
}
