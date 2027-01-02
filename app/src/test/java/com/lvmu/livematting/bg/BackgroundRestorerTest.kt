package com.lvmu.livematting.bg

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * BackgroundRestorer 核心不变量的 JVM 单测（不需要设备）。
 *
 * 合成场景：W×H 画面，真实「背景」是一幅确定性的伪随机纹理（保证平移可被投影区分），
 * 「人像」是一条随帧移动/停驻的红色竖条（mask=1）。各帧可整体平移 (tx,ty) 模拟手持微抖。
 *
 * 断言目标：
 *  1. 全程无遮挡的像素：样本数满格，背景板精确还原真实背景；
 *  2. 被遮挡后又露出的像素：同样恢复（holes 不残留）；
 *  3. 窗口内一直被遮的像素：计为 hole，且 holes 只落在「当前仍被遮挡」的区域；
 *  4. 帧间平移抖动经对齐后被补偿：背景板与无抖动基线一致（不错位、不重影）；
 *  5. reset 清空窗口。
 */
class BackgroundRestorerTest {

    private val W = 24
    private val H = 16
    private val BAR_W = 3          // 竖条宽度
    private val RED = 0xFFFF0000.toInt()

    /** 确定性伪随机背景纹理（对 x/y 均敏感，避免线性斜坡的平移二义性）。 */
    private fun sceneRgb(x: Int, y: Int, ww: Int = W, hh: Int = H): Int {
        if (x < 0 || y < 0 || x >= ww || y >= hh) return 0xFF000000.toInt()
        var hh = (x * 73856093) xor (y * 19349663)
        hh = (hh xor (hh shr 13)) * 1274126177
        val r = (hh shr 8) and 0xFF
        val g = (hh shr 16) and 0xFF
        val b = (hh shr 24) and 0xFF
        return (0xFF shl 24) or (r shl 16) or (g shl 8) or b
    }

    /**
     * 生成第 j 帧（帧坐标系）：
     *  - 竖条中心 [barCenter]（场景坐标）；
     *  - 整帧内容相对场景平移 ([tx],[ty])。
     * 返回 (rgb ARGB packed, mask 前景概率)。
     */
    private fun makeFrame(
        barCenter: Int,
        tx: Int,
        ty: Int,
        ww: Int = W,
        hh: Int = H,
    ): Pair<IntArray, FloatArray> {
        val rgb = IntArray(ww * hh)
        val mask = FloatArray(ww * hh)
        for (y in 0 until hh) {
            for (x in 0 until ww) {
                val sx = x - tx
                val sy = y - ty
                val person = sx in (barCenter - BAR_W / 2)..(barCenter + BAR_W / 2) &&
                        sx in 0 until ww && sy in 0 until hh
                rgb[y * ww + x] = if (person) RED else sceneRgb(sx, sy, ww, hh)
                mask[y * ww + x] = if (person) 1f else 0f
            }
        }
        return rgb to mask
    }

    /** 摆动竖条：在中部 12..16 之间往复，画面左半永不出现。 */
    private fun swayBar(j: Int) = 12 + (j % 5)

    @Test
    fun unoccludedPixelsRestoreExactBackground() {
        val r = BackgroundRestorer(W, H, windowSize = 8)
        repeat(16) { j ->
            val (f, m) = makeFrame(barCenter = swayBar(j), tx = 1, ty = 1)
            r.push(f, m)
        }
        assertEquals("窗口应满格", 8, r.bufferedFrames)

        // 像素 (2,3)：场景坐标 (1,2)，全程无人经过 → 8 帧全部计入样本
        val p = 3 * W + 2
        assertEquals("无遮挡像素样本数应满格", 8, r.sampleCount[p])
        // 平移恒为 (1,1)：帧间链式位移为 0，采样坐标即帧坐标 → 内容 = 场景(1,2)
        assertEquals(
            "背景板应精确还原真实背景",
            sceneRgb(1, 2), r.background[p],
        )
    }

    @Test
    fun occludedThenExposedPixelRecoversAndPersistentOcclusionBecomesHole() {
        val r = BackgroundRestorer(W, H, windowSize = 8)
        // 竖条先在左侧扫过（j<4，中心 2+j），随后长期停驻右侧中心 17（j>=4）
        val bar: (Int) -> Int = { j -> if (j < 4) 2 + j else 17 }
        repeat(16) { j ->
            val (f, m) = makeFrame(barCenter = bar(j), tx = 0, ty = 0)
            r.push(f, m)
        }

        // x=1 仅在第 0 帧被扫到过，窗口（j=8..15）内全程露出 → 完整恢复
        val left = 3 * W + 1
        assertEquals("曾被遮挡后露出的像素应恢复满格样本", 8, r.sampleCount[left])
        assertEquals(sceneRgb(1, 3), r.background[left])

        // x=17 自第 4 帧起一直被遮（窗口 8 帧内零样本）→ hole
        val right = 3 * W + 17
        assertEquals("持续遮挡像素应为零样本(hole)", 0, r.sampleCount[right])
        assertTrue("存在 hole 时占比应大于 0", r.holeRatio > 0f)

        // holes 不应出现在「当前帧已露出」的像素上：最后帧 mask 之外的位置样本数应 > 0
        val lastMask = makeFrame(barCenter = bar(15), tx = 0, ty = 0).second
        var strayHoles = 0
        for (i in 0 until W * H) {
            if (lastMask[i] < 0.5f && r.sampleCount[i] == 0) strayHoles++
        }
        assertEquals("holes 只能落在当前仍被遮挡的区域", 0, strayHoles)
    }

    @Test
    fun jitterIsAlignedNotGhosted() {
        val r = BackgroundRestorer(W, H, windowSize = 8)
        // 帧间平移在 0/2 之间交替（相对位移 ±2），链式对齐应完全补偿
        repeat(20) { j ->
            val (f, m) = makeFrame(barCenter = swayBar(j), tx = (j % 2) * 2, ty = 0)
            r.push(f, m)
        }
        // 对齐后：采样坐标 = 帧坐标 + 链式位移 = 场景坐标 → 与无抖动基线一致
        val p = 3 * W + 2
        assertEquals(
            "平移对齐后背景应与无抖动基线一致（无错位重影）",
            sceneRgb(2, 3), r.background[p],
        )
    }

    @Test
    fun flatFrameDoesNotDriftOrReset() {
        // 纯色画面：投影各列完全相等，任何位移的 L1 代价都是 0。
        // 若门控不拦住「零代价伪匹配」，每帧都会估出非零位移并逐步 rebase。
        val r = BackgroundRestorer(W, H, windowSize = 8)
        val gray = 0xFF808080.toInt()
        repeat(20) { j ->
            val f = IntArray(W * H) { gray }
            val m = FloatArray(W * H)
            r.push(f, m)
        }
        assertEquals("纯色画面不应误触发 rebase（窗口应满格）", 8, r.bufferedFrames)
        assertTrue("纯色画面不应留下空洞", r.holeRatio < 1f)
        var black = 0
        for (v in r.background) if (v == 0xFF000000.toInt()) black++
        assertEquals("纯色画面的背景板不应混入视场外黑色", 0, black)
    }

    @Test
    fun longJitterRunStaysAlignedAcrossAnchorWraps() {
        // 60 帧 ±2px 抖动：跨越多次锚帧校验与环形槽回绕，基准不得漂移
        val r = BackgroundRestorer(W, H, windowSize = 8)
        repeat(60) { j ->
            val (f, m) = makeFrame(barCenter = swayBar(j), tx = (j % 2) * 2, ty = 0)
            r.push(f, m)
        }
        val p = 3 * W + 2
        assertEquals(
            "长跑抖动下背景板应与无抖动基线一致",
            sceneRgb(2, 3), r.background[p],
        )
    }

    @Test
    fun overshootDriftRebasesAndWindowStaysUsable() {
        // 大网格（96x64，比例同生产 240x180）：小网格上 8px 位移的重叠列太少，
        // 投影代价被噪声淹没而无法通过 SHIFT_GATE——那不是 rebase 逻辑的行为。
        val ww = 96
        val hh = 64
        val r = BackgroundRestorer(ww, hh, windowSize = 8)
        // 帧间平移 8px/帧（= TRACK_RADIUS），链式累计必在数帧内 > MAX_SHIFT(40)；
        // 噪声 ±1px 只影响触发帧号，不影响「16 帧内至少重建一次」的确定性。
        var resetAt = -1
        repeat(16) { j ->
            val (f, m) = makeFrame(barCenter = 24, tx = j * 8, ty = 0, ww = ww, hh = hh)
            r.push(f, m)
            if (j > 0 && r.bufferedFrames == 1) resetAt = j
        }
        assertTrue("持续漂移应触发超限 rebase（窗口重建为单帧）", resetAt > 0)
        // resetAt 记的是最后一次重建：当帧即新窗口第 1 帧，之后每帧 +1（封顶 windowSize）且未再被重置
        assertEquals("rebase 后窗口应从头继续累积", minOf(16 - resetAt, 8), r.bufferedFrames)
    }

    @Test
    fun resetThenNextPushStartsFreshWindow() {
        val r = BackgroundRestorer(W, H, windowSize = 8)
        repeat(8) { j ->
            val (f, m) = makeFrame(barCenter = swayBar(j), tx = 0, ty = 0)
            r.push(f, m)
        }
        assertEquals(8, r.bufferedFrames)

        r.reset()
        val (f, m) = makeFrame(barCenter = 12, tx = 3, ty = 0)
        r.push(f, m)
        // rebase 语义：首帧即锚，窗口从零开始，背景板复原为当前帧
        assertEquals("reset 后一帧即为全新窗口", 1, r.bufferedFrames)
        assertEquals("未刷新前保持全洞", 1f, r.holeRatio)
        assertEquals(0, r.sampleCount.sum())
        assertEquals("背景板应复现为新首帧内容", f[3 * W + 6], r.background[3 * W + 6])
    }

    @Test
    fun resetClearsWindow() {
        val r = BackgroundRestorer(W, H, windowSize = 8)
        repeat(8) { j ->
            val (f, m) = makeFrame(barCenter = swayBar(j), tx = 0, ty = 0)
            r.push(f, m)
        }
        assertTrue(r.bufferedFrames == 8)
        r.reset()
        assertEquals(0, r.bufferedFrames)
        assertEquals(1f, r.holeRatio)
        assertEquals(0, r.sampleCount.sum())
    }
}
