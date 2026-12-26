package com.lvmu.matting

import android.content.Context
import android.graphics.Bitmap
import org.tensorflow.lite.Interpreter
import java.nio.ByteBuffer
import java.nio.ByteOrder

/**
 * 端侧 AI 抠图推理（TensorFlow Lite 直推 MediaPipe selfie_multiclass 模型）。
 *
 * 模型：selfie_multiclass_256x256.tflite，输入 [1,256,256,3] float32（mean=0,std=255），
 * 输出 [1,256,256,N]，类别 0 视为背景（可用界面「反转」开关兜底类别顺序假设）。
 *
 * @return Pair(前景概率数组[256*256], 边长256)
 */
class SegmentationEngine(
    context: Context,
    modelAsset: String = "selfie_multiclass_256x256.tflite",
    threads: Int = 4,
) {
    private val interpreter: Interpreter
    private val size = 256
    private val inputBuf: ByteBuffer
    private val outputBuf: ByteBuffer
    private val multiClass: Boolean

    init {
        val bytes = context.assets.open(modelAsset).use { it.readBytes() }
        val model = ByteBuffer.allocateDirect(bytes.size).order(ByteOrder.nativeOrder())
        model.put(bytes)
        model.rewind()
        val opts = Interpreter.Options().apply { numThreads = threads }
        interpreter = Interpreter(model, opts)

        val inShape = interpreter.getInputTensor(0).shape()          // [1,256,256,3]
        val outShape = interpreter.getOutputTensor(0).shape()         // [1,256,256,N]
        require(inShape.size == 4 && inShape[1] == size && inShape[2] == size) {
            "unexpected model input shape: ${inShape.joinToString()}"
        }
        multiClass = outShape.last() > 1
        inputBuf = ByteBuffer.allocateDirect(size * size * 3 * 4).order(ByteOrder.nativeOrder())
        outputBuf = ByteBuffer.allocateDirect(outShape.fold(1) { a, b -> a * b } * 4)
            .order(ByteOrder.nativeOrder())
    }

    /** 对任意尺寸 RGBA 位图推理，返回 256x256 的前景概率（1=人，0=背景）。 */
    fun segment(src: Bitmap): FloatArray {
        val small = Bitmap.createScaledBitmap(src, size, size, true)
        val px = IntArray(size * size)
        small.getPixels(px, 0, size, 0, 0, size, size)

        inputBuf.rewind()
        for (p in px) {
            val r = (p shr 16) and 0xFF
            val g = (p shr 8) and 0xFF
            val b = p and 0xFF
            inputBuf.putFloat(r / 255f)
            inputBuf.putFloat(g / 255f)
            inputBuf.putFloat(b / 255f)
        }
        inputBuf.rewind()

        outputBuf.rewind()
        interpreter.run(inputBuf, outputBuf)
        outputBuf.rewind()

        val out = FloatArray(size * size)
        if (!multiClass) {
            for (i in 0 until size * size) out[i] = outputBuf.float
        } else {
            val ch = interpreter.getOutputTensor(0).shape().last()
            for (i in 0 until size * size) {
                val bg = outputBuf.getFloat((i * ch) * 4)   // 类别0 = 背景
                out[i] = 1f - bg
            }
        }
        return out
    }

    fun close() = interpreter.close()
}
