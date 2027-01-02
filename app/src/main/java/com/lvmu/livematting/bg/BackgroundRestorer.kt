package com.lvmu.livematting.bg

import android.util.Log
import java.util.Arrays
import kotlin.math.abs

/**
 * 时域背景重建器 —— videocut WMRemover（wm_tfill.py「紧邻帧内容补齐」）原理的**反向操作**移植。
 *
 * ## 原理解剖（wm_tfill 正向：去水印）
 * 被水印遮挡的像素 → 用邻近帧（lag ±1..±N）经光流映射的**真实场景内容**补齐：
 *  - 样本必须落在邻帧自身的非遮挡区（否则等于把水印贴回来）；
 *  - 候选按梯度加权残差排序、共识剔除离群样本后加权平均（单个坏 warp 不能污染结果）；
 *  - 没有任何邻帧能供应的像素（切换镜头/快速运动）标记为 holes，交给修复模型兜底。
 *
 * ## 反向操作（本工程：无绿幕去背景）
 *  - **必须保留的区域** = 人像（分割 mask 覆盖区），整体永不改写；
 *  - **要去除的区域** = 背景。对每个背景像素，收集时间窗内所有「该位置正在露出真实背景」
 *    的样本（即这些帧中该处不是人像），取中值聚合出干净背景板；
 *  - 窗口内从未露出过的像素（新进入画面的物体）保留上一版背景值并计入 holes 统计，
 *    随时间自然被填满 —— 这正是 wm_tfill 中「holes 交给兜底通道」的对应物；
 *  - 输出两路：①干净背景板（可换任意虚拟背景）②前景概率 alpha（1 = 人），供 RGBA 直播合成。
 *
 * ## 移动端取舍（与桌面版的差异，均为刻意降级）
 *  - DIS 稠密光流 → 灰度行/列投影的全局平移对齐（固定机位直播足够；链式估计帧间微抖，
 *    累计偏移过大自动重置参考帧）；
 *  - 梯度加权共识平均 → 按亮度键插入排序取中值（等效的稳健统计，单通道排序保证 RGB 同源）；
 *  - 低频刷新（每 [REFRESH_EVERY] 帧重算一次背景板）：背景变化慢，省下的算力留给分割与渲染。
 *
 * 线程约定：全部方法在单一分析线程调用（CameraController 的 ioExecutor）。
 */
class BackgroundRestorer(
    private val w: Int,
    private val h: Int,
    private val windowSize: Int = DEFAULT_WINDOW,
) {
    companion object {
        private const val TAG = "LiveMatting"

        /** 时间窗帧数（24 帧 ≈ 1 秒 @24fps）。 */
        const val DEFAULT_WINDOW = 24

        /**
         * 背景板刷新间隔（帧）。背景变化慢，无需逐帧重算；
         * 8→12 是基准实测的取舍：刷新帧含全窗重采样（240×180×window），
         * 桌面 JVM 约 4.9ms/次（真机按主频折算更高），拉长间隔直接摊薄峰值开销，
         * 代价是走动后的「擦除」响应从 ~0.33s 降到 ~0.5s（24fps）。
         */
        const val REFRESH_EVERY = 12

        /** 帧间平移搜索半径（像素，降采样坐标系）。 */
        const val TRACK_RADIUS = 8

        /** 相对参考帧的累计偏移上限（像素）；超出说明画面已大幅移动，丢弃旧窗口重新对齐。 */
        const val MAX_SHIFT = 40

        /** mask >= 该阈值视为「被前景遮挡」，其样本不参与背景统计。 */
        const val FG_THRESHOLD = 0.5f

        /**
         * 位移置信门控：非零平移的归一化代价必须低于"不动"代价的该比例才采纳。
         * 垂直/弱纹理方向上投影几乎不可区分，若不设门控会输出随机漂移（实测 ±8px）。
         */
        const val SHIFT_GATE = 0.85

        /** 每隔多少帧与参考帧直接比对一次总位移，用于校正链式积分被单帧误估的污染。 */
        const val ANCHOR_CHECK_EVERY = 8L

        /** 链式累计位移与直接估计相差达到该像素数才执行校正。 */
        const val ANCHOR_GATE_PX = 3
    }

    // ---- 环形缓冲 ----
    private val rgbRing: Array<IntArray> = Array(windowSize) { IntArray(w * h) }
    private val maskRing: Array<FloatArray> = Array(windowSize) { FloatArray(w * h) }
    private val projX: Array<IntArray> = Array(windowSize) { IntArray(w) }
    private val projY: Array<IntArray> = Array(windowSize) { IntArray(h) }
    private val shiftX = IntArray(windowSize)      // 各帧相对参考帧的平移
    private val shiftY = IntArray(windowSize)
    private var head = 0                            // 下一个写入槽位
    private var count = 0                           // 已缓存帧数（<= windowSize）
    private var anchorSlot = -1                     // 参考帧槽位（窗口内最老帧）
    private var frameIndex = 0L

    // ---- 输出（GL 线程经 [consumeDirty] 感知更新）----
    /** 干净背景板（ARGB packed，尺寸 w*h）。 */
    val background = IntArray(w * h)

    /** 背景板的高斯模糊版（隐私模式直接用）。 */
    val blurred = IntArray(w * h)

    /** 每个像素在上一轮统计中的有效样本数（< 最低样本数即 hole）。 */
    val sampleCount = IntArray(w * h)

    @Volatile var holeRatio = 0f
        private set
    @Volatile var bufferedFrames = 0
        private set
    @Volatile var lastRefreshMs = 0L
        private set

    /**
     * 以当前帧为新参考帧：清空窗口、清零累计位移、背景板复原为当前帧，
     * 并**独立缓存其投影**——环形槽会被后续帧覆写，锚帧校验必须用独立副本做长期基准。
     */
    private fun rebase(slot: Int, frame: IntArray, px: IntArray, py: IntArray) {
        reset()
        anchorSlot = slot
        shiftX[slot] = 0
        shiftY[slot] = 0
        System.arraycopy(px, 0, anchorPx, 0, w)
        System.arraycopy(py, 0, anchorPy, 0, h)
        frame.copyInto(background)
    }

    /** 参考帧投影的独立缓存（首帧 / 超限重置时更新）。 */
    private val anchorPx = IntArray(w)
    private val anchorPy = IntArray(h)

    // ---- 复用缓冲（避免每帧 / 每次刷新的分配与 GC）----
    /** 每帧灰度投影（px 需每帧清零，py 全量覆写）。 */
    private val pxBuf = IntArray(w)
    private val pyBuf = IntArray(h)
    /** recompute 采样缓冲与窗口坐标预取表。 */
    private val sampBuf = IntArray(windowSize)
    private val winSlot = IntArray(windowSize)
    private val winSx = IntArray(windowSize)
    private val winSy = IntArray(windowSize)
    /** sortByGray 的灰度键缓存（随样本同步移动，避免比较时重复位运算）。 */
    private val grayKeys = IntArray(windowSize)
    /** blurBox 行缓冲（原实现每次刷新分配 w*h，现复用）。 */
    private val blurTmp = IntArray(w * h)

    private var dirty = true

    /** GL 侧消费背景板更新标记（true 表示需要上传纹理）。 */
    fun consumeDirty(): Boolean {
        if (!dirty) return false
        dirty = false
        return true
    }

    /** 切换镜头 / 画面大幅变化时清空窗口，立即以新一帧为参考帧。 */
    fun reset() {
        head = 0
        count = 0
        anchorSlot = -1
        bufferedFrames = 0
        lastRefreshMs = 0L
        Arrays.fill(sampleCount, 0)
        holeRatio = 1f
        dirty = true
        Log.i(TAG, "restorer reset")
    }

    /**
     * 推入一帧。
     * @param frame ARGB packed 颜色（尺寸 w*h）
     * @param mask  前景概率（尺寸 w*h，1=人；>= FG_THRESHOLD 的样本视为遮挡）
     */
    fun push(frame: IntArray, mask: FloatArray) {
        if (frame.size != w * h || mask.size != w * h) {
            Log.w(TAG, "push: 尺寸不符 frame=${frame.size} mask=${mask.size} need=${w * h}")
            return
        }

        // ---- 1. 灰度行/列投影（用于平移对齐；缓冲复用，px 先清零）----
        val px = pxBuf
        val py = pyBuf
        Arrays.fill(px, 0, w, 0)
        var idx = 0
        for (y in 0 until h) {
            var rowSum = 0
            for (x in 0 until w) {
                val v = frame[idx++]
                val gray = ((v shr 16) and 0xFF) + ((v shr 8) and 0xFF) + (v and 0xFF)
                rowSum += gray
                px[x] += gray
            }
            py[y] = rowSum
        }

        // ---- 2. 帧间平移估计（链式：相对上一帧的微位移，累加到相对参考帧的总位移）----
        var dx = 0
        var dy = 0
        if (count > 0) {
            val prev = (head - 1 + windowSize) % windowSize
            dx = bestShift1D(px, projX[prev], TRACK_RADIUS)
            dy = bestShift1D(py, projY[prev], TRACK_RADIUS)
        }

        val slot = head
        if (anchorSlot < 0) {
            rebase(slot, frame, px, py)
        } else {
            // bestShift1D 定义的 d 满足 cur[i] ≈ ref[i+d]，即 d = -(帧间真实位移)；
            // shiftX/shiftY 语义是「本帧内容相对锚帧的位移」，故链式递推要取负。
            val prev = (head - 1 + windowSize) % windowSize
            var sx = shiftX[prev] - dx
            var sy = shiftY[prev] - dy
            // 锚帧校验：链式积分会被单帧误估永久污染（实测偏移 2px 后再也回不来，
            // 导致后续所有帧采样系统性错位、中值也救不回）。每 8 帧与参考帧投影直接
            // 比对一次总位移，偏差 >= ANCHOR_GATE_PX 时以直接估计为准（direct=0 表示
            // 「直接对比认为没动」，恰是最强的校正证据，不能只在校验非零时采纳）。
            if (frameIndex > 0 && frameIndex % ANCHOR_CHECK_EVERY == 0L) {
                val rawAx = bestShift1D(px, anchorPx, TRACK_RADIUS)
                val rawAy = bestShift1D(py, anchorPy, TRACK_RADIUS)
                val directX = -rawAx
                val directY = -rawAy
                if (abs(directX - sx) >= ANCHOR_GATE_PX || abs(directY - sy) >= ANCHOR_GATE_PX) {
                    if (abs(rawAx) >= TRACK_RADIUS || abs(rawAy) >= TRACK_RADIUS) {
                        // 直接估计贴住搜索边界 = 总位移已超出可信范围（半径只能覆盖 ±8px），
                        // 校正只会用错误值覆盖链式；此时以新帧重建窗口最稳。
                        Log.i(TAG, "锚帧校验: 位移超搜索域(链式($sx,$sy) vs 直接($directX,$directY))，重建参考帧")
                        rebase(slot, frame, px, py)
                    } else {
                        Log.i(TAG, "锚帧校验: 链式($sx,$sy) -> 直接($directX,$directY)，校正")
                        sx = directX
                        sy = directY
                        // 链式已漂 => 环内若干旧帧的 shift 同样被污染，继续用它们采样会把
                        // 「错位后的画面」（含视场外黑边）计入中值，背景板脏掉且要等污染帧
                        // 整个滑出窗口才自愈。这里顺手把环内偏差超阈值的帧按直接估计改写，
                        // 并立即重算一次背景板（异常恢复路径，不受 REFRESH_EVERY 节流）。
                        var fixed = 0
                        for (j in 0 until count) {
                            val s = (head - count + j + windowSize * 2) % windowSize
                            if (s == anchorSlot) continue
                            val ax = bestShift1D(projX[s], anchorPx, TRACK_RADIUS)
                            val ay = bestShift1D(projY[s], anchorPy, TRACK_RADIUS)
                            // 旧帧相对锚的真实位移常常 > 搜索域（窗口 24 帧累计可达 ±40），
                            // 此时直接法必然饱和于边界、不可信——跳过，只修小幅污染帧。
                            if (abs(ax) >= TRACK_RADIUS || abs(ay) >= TRACK_RADIUS) continue
                            val nx = -ax
                            val ny = -ay
                            if (abs(nx - shiftX[s]) >= ANCHOR_GATE_PX ||
                                abs(ny - shiftY[s]) >= ANCHOR_GATE_PX
                            ) {
                                shiftX[s] = nx
                                shiftY[s] = ny
                                fixed++
                            }
                        }
                        if (fixed > 0) {
                            Log.i(TAG, "锚帧校验: 环内 $fixed 帧位移同步修正，立即重算背景板")
                            recompute()
                        }
                    }
                }
            }
            if (sx > MAX_SHIFT || sx < -MAX_SHIFT || sy > MAX_SHIFT || sy < -MAX_SHIFT) {
                // 累计漂移过大：旧窗口参考系已不可靠，以新帧重建窗口（并重设参考帧）
                Log.i(TAG, "restorer: 累计偏移 ($sx,$sy) 超限，重置参考帧")
                rebase(slot, frame, px, py)
            } else {
                shiftX[slot] = sx
                shiftY[slot] = sy
            }
        }

        // ---- 3. 入环 ----
        frame.copyInto(rgbRing[slot])
        mask.copyInto(maskRing[slot])
        System.arraycopy(px, 0, projX[slot], 0, w)
        System.arraycopy(py, 0, projY[slot], 0, h)
        head = (head + 1) % windowSize
        count = minOf(count + 1, windowSize)
        bufferedFrames = count
        frameIndex++

        // ---- 4. 低频刷新背景板 ----
        if (count >= 3 && frameIndex % REFRESH_EVERY == 0L) {
            recompute()
        }
    }

    /**
     * 一维投影的最佳平移：在 ±radius 内最小化重叠区 L1 距离（L1 对异常列更稳健）。
     *  - 代价按重叠长度归一化——否则大位移因求和项更少而占便宜，估计会系统性漂移；
     *  - [SHIFT_GATE] 置信门控——非零位移必须显著优于「不动」才采纳，
     *    否则是弱纹理方向上的噪声，输出 0（链式对齐下不产生累积漂移）。
     */
    private fun bestShift1D(cur: IntArray, ref: IntArray, radius: Int): Int {
        val n = cur.size
        var bestD = 0
        var bestCost = Double.MAX_VALUE
        var zeroCost = Double.MAX_VALUE
        for (d in -radius..radius) {
            val lo = maxOf(0, -d)
            val hi = minOf(n, n - d)
            if (hi - lo < n / 2) continue            // 重叠太少不可信
            var cost = 0L
            for (i in lo until hi) {
                val diff = cur[i] - ref[i + d]
                cost += if (diff < 0) -diff.toLong() else diff.toLong()
            }
            val norm = cost.toDouble() / (hi - lo)
            if (d == 0) zeroCost = norm
            if (norm < bestCost) {
                bestCost = norm
                bestD = d
            }
        }
        // 零代价特例：投影全等（纯色画面）时所有位移代价都是 0，`>` 拦不住伪匹配，
        // 会每帧输出 -radius 造成漂移、反复 rebase——显式拦截 zeroCost<=0 的非零位移。
        if (bestD != 0 && (zeroCost <= 0.0 || bestCost > zeroCost * SHIFT_GATE)) return 0
        return bestD
    }

    /**
     * 重算背景板：逐像素收集窗口内所有「未被前景遮挡」的真实样本，取中值。
     * 中值按亮度键插入排序，排序结果统一取用 —— 保证 RGB 来自同一时刻的同一帧。
     */
    private fun recompute() {
        val t0 = android.os.SystemClock.elapsedRealtime()
        val n = count
        val minSamples = maxOf(2, n / 4)
        val total = w * h
        val samp = sampBuf

        // 预取窗口内各帧的槽位与位移（每刷新一次，替代内层逐像素取模与两次数组读）
        for (j in 0 until n) {
            val s = (head - n + j + windowSize * 2) % windowSize
            winSlot[j] = s
            winSx[j] = shiftX[s]
            winSy[j] = shiftY[s]
        }

        var holePx = 0
        for (y in 0 until h) {
            val rowBase = y * w
            for (x in 0 until w) {
                var k = 0
                for (j in 0 until n) {
                    val xx = x + winSx[j]
                    val yy = y + winSy[j]
                    if (xx < 0 || yy < 0 || xx >= w || yy >= h) continue
                    val sp = yy * w + xx
                    val s = winSlot[j]
                    if (maskRing[s][sp] >= FG_THRESHOLD) continue   // 该处被人挡住，不是背景样本
                    samp[k++] = rgbRing[s][sp]
                }
                val p = rowBase + x
                sampleCount[p] = k
                if (k >= minSamples) {
                    selectMedian(samp, grayKeys, k)
                    background[p] = samp[k / 2]
                }
                // k < minSamples：保留上一版背景值（holes 由 UI 统计展示，随窗口积累被填满）
                if (k < minSamples) holePx++
            }
        }

        holeRatio = holePx.toFloat() / total
        blurBox(background, blurred, w, h)
        lastRefreshMs = android.os.SystemClock.elapsedRealtime() - t0
        dirty = true
        Log.i(TAG, "背景板刷新 ${lastRefreshMs}ms samples>=min:$n/$n holes=${(holeRatio * 100).toInt()}%")
    }

    /**
     * 中位选择（三路快速选择，迭代版）：只把第 k/2 小的元素落到 a[k/2]，
     * 其余元素顺序任意 —— 与「全排序后取中点」同为顺序统计量，语义一致。
     *
     * 原插入排序实测占刷新耗时的 ~90%（k=24 时 ~k²/4 次比较 + 逐次灰度位运算）；
     * 快速选择期望比较 ~2k 且三路分区天然免疫「纯色/少灰度级」画面的平方级退化。
     */
    private fun selectMedian(a: IntArray, keys: IntArray, k: Int) {
        for (i in 0 until k) keys[i] = grayOf(a[i])
        val mid = k / 2
        var lo = 0
        var hi = k - 1
        while (lo <= hi) {
            val pivot = keys[(lo + hi) ushr 1]
            var lt = lo
            var gt = hi
            var t = lo
            while (t <= gt) {
                when {
                    keys[t] < pivot -> swapK(a, keys, lt++, t++)
                    keys[t] > pivot -> swapK(a, keys, gt--, t)
                    else -> t++
                }
            }
            if (mid < lt) hi = lt - 1
            else if (mid > gt) lo = gt + 1
            else return   // 第 mid 小元素已就位
        }
    }

    private fun swapK(a: IntArray, keys: IntArray, i: Int, j: Int) {
        val tv = a[i]; a[i] = a[j]; a[j] = tv
        val tk = keys[i]; keys[i] = keys[j]; keys[j] = tk
    }

    private fun grayOf(v: Int): Int =
        ((v shr 16) and 0xFF) + ((v shr 8) and 0xFF) + (v and 0xFF)

    /** 可分离盒式模糊（半径 2，两遍），边界截断取样；行缓冲 [blurTmp] 复用。 */
    private fun blurBox(src: IntArray, dst: IntArray, w: Int, h: Int) {
        val tmp = blurTmp
        val r = 2
        val norm = (2 * r + 1) * (2 * r + 1)
        // 水平
        for (y in 0 until h) {
            val base = y * w
            for (x in 0 until w) {
                var sr = 0; var sg = 0; var sb = 0
                for (d in -r..r) {
                    val xx = (x + d).coerceIn(0, w - 1)
                    val v = src[base + xx]
                    sr += (v shr 16) and 0xFF
                    sg += (v shr 8) and 0xFF
                    sb += v and 0xFF
                }
                tmp[base + x] = (sr / norm shl 16) or (sg / norm shl 8) or (sb / norm)
            }
        }
        // 垂直
        for (y in 0 until h) {
            val base = y * w
            for (x in 0 until w) {
                var sr = 0; var sg = 0; var sb = 0
                for (d in -r..r) {
                    val yy = (y + d).coerceIn(0, h - 1)
                    val v = tmp[yy * w + x]
                    sr += (v shr 16) and 0xFF
                    sg += (v shr 8) and 0xFF
                    sb += v and 0xFF
                }
                dst[base + x] = (sr / norm shl 16) or (sg / norm shl 8) or (sb / norm)
            }
        }
    }
}
