package com.lvmu.matting

import android.graphics.Bitmap

enum class BgMode { ORIGINAL, GREEN, BLUE, BLACK, ALPHA }

object Matting {

    private const val M_SIZE = 256

    // 上采样坐标映射表缓存（按目标尺寸复用，避免每帧逐像素浮点换算）
    @Volatile private var mapW = 0
    @Volatile private var mapH = 0
    private var mapX = IntArray(0)
    private var mapY = IntArray(0)

    @Synchronized
    private fun ensureMaps(w: Int, h: Int) {
        if (w == mapW && h == mapH) return
        mapX = IntArray(w) { x -> ((x.toFloat() / w) * M_SIZE).toInt().coerceIn(0, M_SIZE - 1) }
        mapY = IntArray(h) { y -> ((y.toFloat() / h) * M_SIZE).toInt().coerceIn(0, M_SIZE - 1) }
        mapW = w; mapH = h
    }

    /**
     * 合成：把 mask 上采样到目标尺寸，按模式填充背景，alpha 通道保留 mask（供导出透明 PNG）。
     * @param src 原始帧（任意尺寸）
     * @param mask 256x256 前景概率
     * @param invert 类别假设反了时由用户切换
     */
    fun composite(src: Bitmap, mask: FloatArray, mode: BgMode, invert: Boolean): Bitmap {
        val w = src.width
        val h = src.height

        val bg = when (mode) {
            BgMode.ORIGINAL -> null
            BgMode.GREEN -> intArrayOf(0x00, 0xB1, 0x40)
            BgMode.BLUE -> intArrayOf(0x1E, 0x88, 0xE5)
            BgMode.BLACK -> intArrayOf(0x10, 0x10, 0x10)
            BgMode.ALPHA -> intArrayOf(0, 0, 0)
        }

        if (bg == null) return src   // 实景模式零开销

        ensureMaps(w, h)

        // 预硬化 mask：只做一次 invert + 阈值截断，内层循环纯查表
        val hard = FloatArray(M_SIZE * M_SIZE)
        for (i in hard.indices) {
            var v = mask[i]
            if (invert) v = 1f - v
            if (v < 0.02f) v = 0f
            if (v > 0.98f) v = 1f
            hard[i] = v
        }

        val out = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val srcPx = IntArray(w * h)
        src.getPixels(srcPx, 0, w, 0, 0, w, h)
        val outPx = IntArray(w * h)

        val b0 = bg[0]; val b1 = bg[1]; val b2 = bg[2]
        val alphaMode = mode == BgMode.ALPHA

        for (y in 0 until h) {
            val base = mapY[y] shl 8
            val row = y * w
            for (x in 0 until w) {
                val f = hard[base + mapX[x]]
                val s = srcPx[row + x]
                val sr = (s shr 16) and 0xFF
                val sg = (s shr 8) and 0xFF
                val sb = s and 0xFF

                if (f >= 0.98f) {
                    outPx[row + x] = if (alphaMode) {
                        0xFF000000.toInt() or (sr shl 16) or (sg shl 8) or sb
                    } else (0xFF shl 24) or (sr shl 16) or (sg shl 8) or sb
                } else if (f <= 0.02f) {
                    outPx[row + x] = if (alphaMode) {
                        (sr shl 16) or (sg shl 8) or sb          // 全透明（alpha=0）
                    } else (0xFF shl 24) or (b0 shl 16) or (b1 shl 8) or b2
                } else {
                    val inv = 1f - f
                    val r = (sr * f + b0 * inv).toInt()
                    val g = (sg * f + b1 * inv).toInt()
                    val b = (sb * f + b2 * inv).toInt()
                    outPx[row + x] = if (alphaMode) {
                        ((f * 255f).toInt().coerceIn(0, 255) shl 24) or (sr shl 16) or (sg shl 8) or sb
                    } else (0xFF shl 24) or (r shl 16) or (g shl 8) or b
                }
            }
        }
        out.setPixels(outPx, 0, w, 0, 0, w, h)
        return out
    }
}
