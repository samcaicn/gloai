package com.lvmuzhibo.app.tts

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import kotlin.math.abs

/**
 * 「LvMuZhibo」方形悬浮状态按钮：大小借鉴系统悬浮球（约 45dp，取 48dp 正方形），
 * 深色方块 + 顶部迷你波形 + 状态文字（播讲中/已暂停），点按暂停/继续，可拖动。
 */
object TtsFloatWindow {

    private const val EDGE_SPEAK = 0xFFFF5A2C.toInt()   // 播讲中：橙
    private const val EDGE_PAUSE = 0x66FFFFFF           // 已暂停：淡灰

    @Volatile private var view: View? = null
    @Volatile private var wm: WindowManager? = null
    @Volatile private var status: TextView? = null
    @Volatile private var hint: TextView? = null
    @Volatile private var frame: GradientDrawable? = null
    private val bars = ArrayList<View>()
    private val waveHandler = Handler(Looper.getMainLooper())
    private var waveRunning = false
    private val waveTick = object : Runnable {
        override fun run() {
            if (!waveRunning) return
            val t = System.currentTimeMillis() / 90L
            bars.forEachIndexed { i, bar ->
                val h = 3 + ((t + i * 2) % 5).toInt() * 2
                bar.layoutParams.height = dp(bar.context, h)
                bar.requestLayout()
            }
            waveHandler.postDelayed(this, 90L)
        }
    }

    fun show(ctx: Context) {
        if (view != null) return
        if (!Settings.canDrawOverlays(ctx)) return  // 未授权悬浮窗：静默跳过
        try {
            val c = ctx.applicationContext
            val wmRef = c.getSystemService(Context.WINDOW_SERVICE) as WindowManager
            val root = buildUi(c)
            val params = WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                    WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY else
                    @Suppress("DEPRECATION") WindowManager.LayoutParams.TYPE_PHONE,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                    WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                PixelFormat.TRANSLUCENT
            ).apply {
                gravity = Gravity.TOP or Gravity.START
                x = 40
                y = 260
            }
            wmRef.addView(root, params)
            wm = wmRef
            view = root
            applyState(TtsEngine.get(c).paused.value)
            startWave()
        } catch (e: Exception) {
            android.util.Log.w("TtsFloat", "show failed: ${e.message}")
        }
    }

    fun hide() {
        stopWave()
        try { view?.let { wm?.removeView(it) } } catch (_: Exception) {}
        view = null; wm = null; status = null; hint = null; frame = null
        bars.clear()
    }

    /** 按暂停状态刷新：文字带状态 + 边框变色 + 波形启停 */
    private fun applyState(paused: Boolean) {
        status?.text = if (paused) "已暂停" else "播讲中"
        hint?.text = if (paused) "点按继续" else "点按暂停"
        hint?.setTextColor(if (paused) 0xFF9AA0A6.toInt() else EDGE_SPEAK)
        frame?.setStroke(dp(view!!.context, 1), if (paused) EDGE_PAUSE else EDGE_SPEAK)
        if (paused) stopWave() else startWave()
        bars.forEach { it.alpha = if (paused) 0.35f else 1f }
    }

    private fun startWave() {
        if (waveRunning) return
        waveRunning = true
        waveHandler.post(waveTick)
    }

    private fun stopWave() {
        waveRunning = false
        waveHandler.removeCallbacks(waveTick)
    }

    private fun buildUi(c: Context): FrameLayout {
        val side = dp(c, 48)  // 借鉴系统悬浮球实测 45dp，取 48dp 正方形
        val root = FrameLayout(c).apply {
            minimumWidth = side
            minimumHeight = side
            frame = GradientDrawable().apply {
                cornerRadius = dp(c, 12).toFloat()
                setColor(0xF51B1D22.toInt())
                setStroke(dp(c, 1), EDGE_SPEAK)
            }
            background = frame
            elevation = dp(c, 8).toFloat()
        }
        val col = LinearLayout(c).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
        }
        // 迷你波形（3 根橙柱）
        val wave = LinearLayout(c).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL or Gravity.CENTER_HORIZONTAL
        }
        repeat(3) { i ->
            val bar = View(c).apply {
                background = GradientDrawable().apply {
                    cornerRadius = dp(c, 1).toFloat()
                    setColor(EDGE_SPEAK)
                }
                layoutParams = LinearLayout.LayoutParams(dp(c, 3), dp(c, 4 + i * 2)).apply {
                    marginEnd = dp(c, 2)
                }
            }
            wave.addView(bar)
            bars.add(bar)
        }
        val st = TextView(c).apply {
            text = "播讲中"
            textSize = 10f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, dp(c, 3), 0, 0)
        }
        val h = TextView(c).apply {
            text = "点按暂停"
            textSize = 8f
            setTextColor(EDGE_SPEAK)
            gravity = Gravity.CENTER
            setPadding(0, dp(c, 1), 0, 0)
        }
        col.addView(wave)
        col.addView(st)
        col.addView(h)
        root.addView(col, FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.WRAP_CONTENT,
            FrameLayout.LayoutParams.WRAP_CONTENT,
            Gravity.CENTER
        ))
        status = st; hint = h
        root.setOnClickListener {
            val engine = TtsEngine.get(c)
            applyState(engine.togglePause())
        }
        attachDrag(root)
        return root
    }

    /** 拖动移动窗口；滑动距离小于 touchSlop 视为点击，不与点按冲突 */
    @SuppressLint("ClickableViewAccessibility")
    private fun attachDrag(v: View) {
        var downX = 0f; var downY = 0f
        var startX = 0; var startY = 0
        var moved = false
        v.setOnTouchListener { _, ev ->
            val p = (v.layoutParams as? WindowManager.LayoutParams) ?: return@setOnTouchListener false
            when (ev.action) {
                MotionEvent.ACTION_DOWN -> {
                    downX = ev.rawX; downY = ev.rawY
                    startX = p.x; startY = p.y; moved = false
                    true
                }
                MotionEvent.ACTION_MOVE -> {
                    val dx = ev.rawX - downX; val dy = ev.rawY - downY
                    if (moved || abs(dx) > 12 || abs(dy) > 12) {
                        moved = true
                        p.x = startX + dx.toInt()
                        p.y = startY + dy.toInt()
                        try { wm?.updateViewLayout(v, p) } catch (_: Exception) {}
                    }
                    moved
                }
                MotionEvent.ACTION_UP -> {
                    // DOWN 已被本监听器消费，View 的 OnClickListener 收不到完整点击链，
                    // 未拖动时在这里显式补发点击
                    if (!moved) v.performClick()
                    moved
                }
                else -> false
            }
        }
    }

    private fun dp(c: Context, v: Int): Int = (v * c.resources.displayMetrics.density).toInt()
    private fun dp(v: View, value: Int): Int = dp(v.context, value)
}
