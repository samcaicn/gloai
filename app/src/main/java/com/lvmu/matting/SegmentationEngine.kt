package com.lvmu.matting

import android.content.Context
import android.graphics.Bitmap
import android.util.Log
import org.tensorflow.lite.Interpreter
import org.tensorflow.lite.gpu.GpuDelegate
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.concurrent.atomic.AtomicBoolean

/**
 * 端侧 AI 抠图推理（TensorFlow Lite 直推 MediaPipe selfie_multiclass 模型）。
 *
 * 模型：selfie_multiclass_256x256.tflite，输入 [1,256,256,3] float32（mean=0,std=255），
 * 输出 [1,256,256,N]，类别 0 视为背景（可用界面「反转」开关兜底类别顺序假设）。
 *
 * 后端优先级：GPU delegate（GpuDelegate）→ NNAPI（NPU/DSP/GPU）→ CPU 多线程。
 * GPU 初始化或运行失败时自动降级，结果记入 [backend] 供界面显示。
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

    init {
        modelBytes = context.assets.open(modelAsset).use { it.readBytes() }
        interpreter = buildInterpreter(preferGpu = true)
        inputBuf = newInput()
        outputBuf = newOutput()
        inputFB = inputBuf.asFloatBuffer()
        outputFB = outputBuf.asFloatBuffer()
        Log.i(TAG, "SegmentationEngine ready: backend=$backend")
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

    /** GPU 运行期失败（算子不支持等）时重建为纯 CPU 解释器，仅一次。 */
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
        Log.i(TAG, "SegmentationEngine rebuilt on CPU")
    }

    /** 对任意尺寸 RGBA 位图推理，返回 256x256 的前景概率（1=人，0=背景）。 */
    fun segment(src: Bitmap): FloatArray {
        runOnce(src)?.let { return it }
        if (!degraded.get()) {
            Log.w(TAG, "推理运行失败（$backend），降级 CPU 重试")
            rebuildCpu()
            runOnce(src)?.let { return it }
        }
        throw IllegalStateException("segmentation failed on all backends")
    }

    private fun runOnce(src: Bitmap): FloatArray? = try {
        val small = if (src.width == size && src.height == size) src
                    else Bitmap.createScaledBitmap(src, size, size, true)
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
            val tmp = FloatArray(size * size * outChannels)
            outputFB.get(tmp)
            for (i in 0 until size * size) out[i] = 1f - tmp[i * outChannels]
        }
        out
    } catch (t: Throwable) {
        Log.w(TAG, "runOnce failed (${backend}): ${t.message}")
        null
    }

    fun close() {
        try { interpreter.close() } catch (_: Throwable) {}
        try { gpuDelegate?.close() } catch (_: Throwable) {}
    }
}
