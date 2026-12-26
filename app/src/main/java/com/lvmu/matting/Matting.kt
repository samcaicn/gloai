package com.lvmu.matting

import android.graphics.Bitmap
import android.graphics.Color

enum class BgMode { ORIGINAL, GREEN, BLUE, BLACK, ALPHA }

object Matting {

    /**
     * 合成：把 mask 上采样到目标尺寸，按模式填充背景，alpha 通道保留 mask（供导出透明 PNG）。
     * @param src 原始帧（任意尺寸）
     * @param mask 256x256 前景概率
     * @param invert 类别假设反了时由用户切换
     */
    fun composite(src: Bitmap, mask: FloatArray, mode: BgMode, invert: Boolean): Bitmap {
        val w = src.width
        val h = src.height
        val mSize = 256
        val mScale = mSize.toFloat()

        val bg = when (mode) {
            BgMode.ORIGINAL -> null
            BgMode.GREEN -> intArrayOf(0x00, 0xB1, 0x40)
            BgMode.BLUE -> intArrayOf(0x1E, 0x88, 0xE5)
            BgMode.BLACK -> intArrayOf(0x10, 0x10, 0x10)
            BgMode.ALPHA -> intArrayOf(0, 0, 0)
        }

        val out = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val srcPx = IntArray(w * h)
        src.getPixels(srcPx, 0, w, 0, 0, w, h)
        val outPx = IntArray(w * h)

        for (y in 0 until h) {
            val my = ((y.toFloat() / h) * mSize).toInt().coerceIn(0, mSize - 1)
            for (x in 0 until w) {
                val mx = ((x.toFloat() / w) * mSize).toInt().coerceIn(0, mSize - 1)
                var f = mask[my * mSize + mx]
                if (invert) f = 1f - f
                if (f < 0.02f) f = 0f
                if (f > 0.98f) f = 1f

                val i = y * w + x
                val s = srcPx[i]
                val sr = (s shr 16) and 0xFF
                val sg = (s shr 8) and 0xFF
                val sb = s and 0xFF

                val o = when {
                    bg == null -> s
                    f >= 0.98f -> (0xFF shl 24) or (sr shl 16) or (sg shl 8) or sb
                    f <= 0.02f -> (0xFF shl 24) or (bg[0] shl 16) or (bg[1] shl 8) or bg[2]
                    else -> {
                        val inv = 1f - f
                        val r = (sr * f + bg[0] * inv).toInt()
                        val g = (sg * f + bg[1] * inv).toInt()
                        val b = (sb * f + bg[2] * inv).toInt()
                        (0xFF shl 24) or (r shl 16) or (g shl 8) or b
                    }
                }
                outPx[i] = if (mode == BgMode.ALPHA) {
                    // 透明背景导出：alpha = 前景概率
                    ((f * 255).toInt().coerceIn(0, 255) shl 24) or (sr shl 16) or (sg shl 8) or sb
                } else o
            }
        }
        out.setPixels(outPx, 0, w, 0, 0, w, h)
        return out
    }

    /** 最近邻取 mask 值（供外部查看边缘等，可选）。 */
    fun sample(mask: FloatArray, x: Float, y: Float): Float {
        val mSize = Math.sqrt(mask.size.toDouble()).toInt()
        val ix = (x * mSize).toInt().coerceIn(0, mSize - 1)
        val iy = (y * mSize).toInt().coerceIn(0, mSize - 1)
        return mask[iy * mSize + ix]
    }
}
