package com.lvmu.matting

import android.graphics.Bitmap

enum class BgMode { ORIGINAL, GREEN, BLUE, BLACK, ALPHA }

object Matting {

    // 256->帧宽高 的最近邻映射缓存（尺寸不变则零成本）
    @Volatile private var mapW = 0
    @Volatile private var mapH = 0
    private var mapX = IntArray(0)
    private var mapY = IntArray(0)
    private val maskHard = FloatArray(256 * 256)

    /**
     * 合成：mask 硬化后上采样，按模式填充背景，ALPHA 模式 alpha 通道写前景概率（供导出透明 PNG）。
     * @param src 原始帧（任意尺寸）
     * @param mask 256x256 前景概率
     * @param invert 类别假设反了时由用户切换
     */
    fun composite(src: Bitmap, mask: FloatArray, mode: BgMode, invert: Boolean): Bitmap {
        if (mode == BgMode.ORIGINAL) return src   // 原图模式零合成开销

        val w = src.width
        val h = src.height

        ensureMaps(w, h)
        for (i in maskHard.indices) {
            var f = mask[i]
            if (invert) f = 1f - f
            maskHard[i] = if (f < 0.02f) 0f else if (f > 0.98f) 1f else f
        }

        val bgR: Int
        val bgG: Int
        val bgB: Int
        when (mode) {
            BgMode.ORIGINAL -> { bgR = 0; bgG = 0; bgB = 0 }
            BgMode.GREEN -> { bgR = 0x00; bgG = 0xB1; bgB = 0x40 }
            BgMode.BLUE -> { bgR = 0x1E; bgG = 0x88; bgB = 0xE5 }
            BgMode.BLACK -> { bgR = 0x10; bgG = 0x10; bgB = 0x10 }
            BgMode.ALPHA -> { bgR = 0; bgG = 0; bgB = 0 }
        }
        val opaqueBg = (0xFF shl 24) or (bgR shl 16) or (bgG shl 8) or bgB
        val isAlpha = mode == BgMode.ALPHA
        val isOriginal = mode == BgMode.ORIGINAL

        val out = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        val srcPx = IntArray(w * h)
        src.getPixels(srcPx, 0, w, 0, 0, w, h)
        val outPx = IntArray(w * h)

        var i = 0
        for (y in 0 until h) {
            val base = mapY[y] shl 8      // mapY[y] * 256
            for (x in 0 until w) {
                val f = maskHard[base + mapX[x]]
                val s = srcPx[i]
                val o = when {
                    isAlpha -> ((f * 255f).toInt() shl 24) or (s and 0x00FFFFFF)
                    isOriginal -> s
                    f >= 0.98f -> (0xFF shl 24) or (s and 0x00FFFFFF)
                    f <= 0.02f -> opaqueBg
                    else -> {
                        val sr = (s shr 16) and 0xFF
                        val sg = (s shr 8) and 0xFF
                        val sb = s and 0xFF
                        val inv = 1f - f
                        (0xFF shl 24) or
                            (((sr * f + bgR * inv).toInt()) shl 16) or
                            (((sg * f + bgG * inv).toInt()) shl 8) or
                            (sb * f + bgB * inv).toInt()
                    }
                }
                outPx[i] = o
                i++
            }
        }
        out.setPixels(outPx, 0, w, 0, 0, w, h)
        return out
    }

    @Synchronized
    private fun ensureMaps(w: Int, h: Int) {
        if (w == mapW && h == mapH) return
        mapW = w; mapH = h
        mapX = IntArray(w) { x -> ((x.toFloat() / w) * 256f).toInt().coerceAtMost(255) }
        mapY = IntArray(h) { y -> ((y.toFloat() / h) * 256f).toInt().coerceAtMost(255) }
    }
}
