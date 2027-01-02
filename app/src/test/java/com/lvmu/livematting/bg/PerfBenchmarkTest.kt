package com.lvmu.livematting.bg

import org.junit.Test

/**
 * JVM 基准（桌面量级参考，**非真机**数值）：量化 [BackgroundRestorer.push] 的
 * 普通帧与刷新帧（含 recompute + blurBox）耗时分布。
 *
 * 场景模拟相机真实特征：240x180 伪随机纹理背景 + 宽约 9px 的移动竖条（≈15% 画幅的人），
 * 帧间 ±2px 抖动。只打印不设失败断言——数字用于优化前后对比与劣化感知。
 */
class PerfBenchmarkTest {
    private val W = 240
    private val H = 180
    private val WIN = 24
    private val RED = 0xFFFF0000.toInt()

    private fun scene(x: Int, y: Int): Int {
        if (x < 0 || y < 0 || x >= W || y >= H) return 0xFF000000.toInt()
        // 纯函数 hash：无查找表，避免周期纹理造成平移二义性
        var hh = (x * 73856093) xor (y * 19349663)
        hh = (hh xor (hh shr 13)) * 1274126177
        val r = (hh shr 8) and 0xFF
        val g = (hh shr 16) and 0xFF
        val b = (hh shr 24) and 0xFF
        return (0xFF shl 24) or (r shl 16) or (g shl 8) or b
    }

    @Test
    fun benchmarkPushAndRecompute() {
        val totalFrames = 48 /* 预热 */ + 256 /* 测量 */
        val r = BackgroundRestorer(W, H, WIN)

        // 注意：isReturnDefaultValues=true 把 SystemClock 桩为 0，lastRefreshMs 不可用作判据；
        // 按固定节奏判定——第 j 次 push 后 frameIndex=j+1，刷新帧满足 (j+1)%REFRESH_EVERY==0。
        val every = BackgroundRestorer.REFRESH_EVERY
        val normal = ArrayList<Long>(128)
        val refresh = ArrayList<Long>(32)
        val t0 = System.nanoTime()
        repeat(totalFrames) { j ->
            val tx = (j % 2) * 2
            val ty = ((j / 2) % 2)
            // 竖条缓慢漂移（每帧 <=1px）：贴近真人小幅度移动，不像每帧 9px 那样把投影对齐打爆
            val bar = 118 + (j % 12)
            val f = IntArray(W * H)
            val m = FloatArray(W * H)
            for (y in 0 until H) {
                for (x in 0 until W) {
                    val sx = x - tx
                    val sy = y - ty
                    val p = y * W + x
                    val person = sx in (bar - 4)..(bar + 4) && sx in 0 until W && sy in 0 until H
                    f[p] = if (person) RED else scene(sx, sy)
                    m[p] = if (person) 1f else 0f
                }
            }
            val t1 = System.nanoTime()
            r.push(f, m)
            val dt = System.nanoTime() - t1
            if (j >= 48) {
                if ((j + 1) % every == 0) refresh.add(dt / 1000) else normal.add(dt / 1000)
            }
        }
        val genMs = (System.nanoTime() - t0) / 1_000_000
        println(
            "bench: 生成+总耗时 ${genMs}ms；normal=${normal.size} refresh=${refresh.size}；" +
                    "普通帧 push min/P50/P90/max = ${minOf(normal)}/${median(normal)}/${p90(normal)}/${maxOf(normal)} us；" +
                    "刷新帧(含 recompute+blurBox) min/P50/P90/max = ${minOf(refresh)}/${median(refresh)}/${p90(refresh)}/${maxOf(refresh)} us",
        )
    }

    private fun median(v: List<Long>): Long = if (v.isEmpty()) -1L else v.sorted()[v.size / 2]
    private fun p90(v: List<Long>): Long =
        if (v.isEmpty()) -1L else v.sorted()[(v.size * 9 / 10).coerceAtMost(v.size - 1)]
    private fun minOf(v: List<Long>): Long = if (v.isEmpty()) -1L else v.min()
    private fun maxOf(v: List<Long>): Long = if (v.isEmpty()) -1L else v.max()
}
