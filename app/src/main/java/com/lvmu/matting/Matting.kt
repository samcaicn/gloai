package com.lvmu.matting

import android.graphics.Bitmap
import kotlin.math.floor

enum class BgMode { ORIGINAL, GREEN, BLUE, BLACK, ALPHA }

object Matting {

    private const val M_SIZE = 256

    // 双线性上采样查找表缓存（按目标尺寸复用）
    @Volatile private var bilW = 0
    @Volatile private var bilH = 0
    private var gxArr = FloatArray(0)
    private var x0Arr = IntArray(0)
    private var wxArr = FloatArray(0)
    private var gyArr = FloatArray(0)
    private var y0Arr = IntArray(0)
    private var wyArr = FloatArray(0)

    @Synchronized
    private fun ensureBilinear(w: Int, h: Int) {
        if (w == bilW && h == bilH) return
        gxArr = FloatArray(w); x0Arr = IntArray(w); wxArr = FloatArray(w)
        for (x in 0 until w) {
            val gx = ((x + 0.5f) / w) * M_SIZE - 0.5f
            val x0 = floor(gx).toInt().coerceIn(0, M_SIZE - 2)
            gxArr[x] = gx; x0Arr[x] = x0; wxArr[x] = (gx - x0).coerceIn(0f, 1f)
        }
        gyArr = FloatArray(h); y0Arr = IntArray(h); wyArr = FloatArray(h)
        for (y in 0 until h) {
            val gy = ((y + 0.5f) / h) * M_SIZE - 0.5f
            val y0 = floor(gy).toInt().coerceIn(0, M_SIZE - 2)
            gyArr[y] = gy; y0Arr[y] = y0; wyArr[y] = (gy - y0).coerceIn(0f, 1f)
        }
        bilW = w; bilH = h
    }

    /**
     * 合成：把 256x256 的 mask 双线性上采样到目标尺寸，按模式填充背景，
     * alpha 通道保留 mask（供导出透明 PNG）。不做阈值硬截断，边缘靠双线性自然过渡。
     * @param src 原始帧（任意尺寸）
     * @param mask 256x256 前景概率
     * @param invert 类别假设反了时可切换
     */
    fun composite(src: Bitmap, mask: FloatArray, mode: BgMode, invert: Boolean): Bitmap {
        if (mode == BgMode.ORIGINAL) return src   // 实景模式零开销

        val w = src.width
        val h = src.height
        ensureBilinear(w, h)

        val bg = when (mode) {
            BgMode.GREEN -> intArrayOf(0x00, 0xB1, 0x40)
            BgMode.BLUE -> intArrayOf(0x1E, 0x88, 0xE5)
            BgMode.BLACK -> intArrayOf(0x10, 0x10, 0x10)
            else -> intArrayOf(0, 0, 0)            // ALPHA
        }

        // 预处理一次：invert（不截断），内层循环纯查表
        val soft = FloatArray(M_SIZE * M_SIZE)
        if (invert) {
            for (i in soft.indices) soft[i] = 1f - mask[i]
        } else {
            mask.copyInto(soft)
        }

        val out = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val srcPx = IntArray(w * h)
        src.getPixels(srcPx, 0, w, 0, 0, w, h)
        val outPx = IntArray(w * h)

        val b0 = bg[0]; val b1 = bg[1]; val b2 = bg[2]
        val alphaMode = mode == BgMode.ALPHA

        for (y in 0 until h) {
            val y0 = y0Arr[y]
            val wy = wyArr[y]
            val rowTop = y0 shl 8
            val rowBot = (y0 + 1) shl 8
            val row = y * w
            for (x in 0 until w) {
                val x0 = x0Arr[x]
                val wx = wxArr[x]
                val i00 = rowTop + x0
                val top = soft[i00] * (1f - wx) + soft[i00 + 1] * wx
                val bot = soft[rowBot + x0] * (1f - wx) + soft[rowBot + x0 + 1] * wx
                val f = top * (1f - wy) + bot * wy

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
