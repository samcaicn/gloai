package com.lvmu.matting

import android.graphics.Bitmap
import kotlin.math.floor

enum class BgMode { ORIGINAL, GREEN, BLUE, BLACK, ALPHA }

/**
 * 合成器的工作缓冲（每个调用方一个实例，避免并发调用时互相踩尺寸，也避免每帧重新分配大数组）。
 * 用法：预览链路持有一个专用实例，导出（主线程）持有另一个实例。
 */
class MattingScratch {
    @Volatile var bilW = 0
    @Volatile var bilH = 0
    var gxArr = FloatArray(0)
    var x0Arr = IntArray(0)
    var wxArr = FloatArray(0)
    var gyArr = FloatArray(0)
    var y0Arr = IntArray(0)
    var wyArr = FloatArray(0)
    var soft = FloatArray(0)     // 预处理后的 256x256 前景概率
    var srcPx = IntArray(0)
    var outPx = IntArray(0)

    fun ensureBilinear(w: Int, h: Int, mSize: Int) {
        if (w == bilW && h == bilH) return
        gxArr = FloatArray(w); x0Arr = IntArray(w); wxArr = FloatArray(w)
        for (x in 0 until w) {
            val gx = ((x + 0.5f) / w) * mSize - 0.5f
            val x0 = floor(gx).toInt().coerceIn(0, mSize - 2)
            gxArr[x] = gx; x0Arr[x] = x0; wxArr[x] = (gx - x0).coerceIn(0f, 1f)
        }
        gyArr = FloatArray(h); y0Arr = IntArray(h); wyArr = FloatArray(h)
        for (y in 0 until h) {
            val gy = ((y + 0.5f) / h) * mSize - 0.5f
            val y0 = floor(gy).toInt().coerceIn(0, mSize - 2)
            gyArr[y] = gy; y0Arr[y] = y0; wyArr[y] = (gy - y0).coerceIn(0f, 1f)
        }
        bilW = w; bilH = h
    }

    fun ensurePixels(w: Int, h: Int, mSize: Int) {
        if (srcPx.size < w * h) srcPx = IntArray(w * h)
        if (outPx.size < w * h) outPx = IntArray(w * h)
        if (soft.size < mSize * mSize) soft = FloatArray(mSize * mSize)
    }
}

object Matting {

    private const val M_SIZE = 256

    // 无参调用时的兜底缓冲（本工程内 composite 均由调用方显式传入专用 Scratch）
    private val defaultScratch = MattingScratch()

    /**
     * 合成：把 256x256 的 mask 双线性上采样到目标尺寸，按模式填充背景，
     * alpha 通道保留 mask（供导出透明 PNG）。不做阈值硬截断，边缘靠双线性自然过渡。
     * @param src 原始帧（任意尺寸）
     * @param mask 256x256 前景概率
     * @param invert 类别假设反了时可切换
     * @param scratch 工作缓冲（预览/导出各持一个，避免并发与每帧分配）
     */
    fun composite(src: Bitmap, mask: FloatArray, mode: BgMode, invert: Boolean,
                  scratch: MattingScratch = defaultScratch): Bitmap {
        if (mode == BgMode.ORIGINAL) return src   // 实景模式零开销

        val w = src.width
        val h = src.height
        scratch.ensureBilinear(w, h, M_SIZE)
        scratch.ensurePixels(w, h, M_SIZE)

        val bg = when (mode) {
            BgMode.GREEN -> intArrayOf(0x00, 0xB1, 0x40)
            BgMode.BLUE -> intArrayOf(0x1E, 0x88, 0xE5)
            BgMode.BLACK -> intArrayOf(0x10, 0x10, 0x10)
            else -> intArrayOf(0, 0, 0)            // ALPHA
        }

        // 预处理一次：invert（不截断），内层循环纯查表
        val soft = scratch.soft
        if (invert) {
            for (i in soft.indices) soft[i] = 1f - mask[i]
        } else {
            mask.copyInto(soft)
        }

        val out = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val srcPx = scratch.srcPx
        src.getPixels(srcPx, 0, w, 0, 0, w, h)
        val outPx = scratch.outPx
        val gx0 = scratch.x0Arr; val wx = scratch.wxArr
        val gy0 = scratch.y0Arr; val wy = scratch.wyArr

        val b0 = bg[0]; val b1 = bg[1]; val b2 = bg[2]
        val alphaMode = mode == BgMode.ALPHA

        for (y in 0 until h) {
            val y0 = gy0[y]
            val wyv = wy[y]
            val rowTop = y0 shl 8
            val rowBot = (y0 + 1) shl 8
            val row = y * w
            for (x in 0 until w) {
                val x0 = gx0[x]
                val wxv = wx[x]
                val i00 = rowTop + x0
                val top = soft[i00] * (1f - wxv) + soft[i00 + 1] * wxv
                val bot = soft[rowBot + x0] * (1f - wxv) + soft[rowBot + x0 + 1] * wxv
                val f = top * (1f - wyv) + bot * wyv

                val s = srcPx[row + x]
                val sr = (s shr 16) and 0xFF
                val sg = (s shr 8) and 0xFF
                val sb = s and 0xFF

                if (alphaMode) {
                    // 透明背景导出：alpha = 前景概率
                    outPx[row + x] = ((f * 255f).toInt().coerceIn(0, 255) shl 24) or
                                      (sr shl 16) or (sg shl 8) or sb
                } else {
                    val inv = 1f - f
                    val r = (sr * f + b0 * inv).toInt()
                    val g = (sg * f + b1 * inv).toInt()
                    val b = (sb * f + b2 * inv).toInt()
                    outPx[row + x] = (0xFF shl 24) or (r shl 16) or (g shl 8) or b
                }
            }
        }
        out.setPixels(outPx, 0, w, 0, 0, w, h)
        return out
    }
}
