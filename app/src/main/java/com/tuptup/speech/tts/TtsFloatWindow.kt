package com.tuptup.speech.tts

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
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import kotlin.math.abs

/**
 * 「快直播」TTS 悬浮控制窗：直播时 App 退到后台，仅保留这个小胶囊。
 * 深色胶囊 + 波形动画 + 暂停/继续按钮，可拖动。
 */
object TtsFloatWindow {

    @Volatile private var view: View? = null
    @Volatile private var wm: WindowManager? = null
    @Volatile private var btn: Button? = null
    @Volatile private var status: TextView? = null
    private val bars = ArrayList<View>()
    private val waveHandler = Handler(Looper.getMainLooper())
    private var waveRunning = false
    private val waveTick = object : Runnable {
        override fun run() {
            if (!waveRunning) return
            val t = System.currentTimeMillis() / 90L
            bars.forEachIndexed { i, bar ->
                val h = (5 + ((t + i * 2) % 9) * 1.3f).toInt()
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
            startWave()
        } catch (e: Exception) {
            android.util.Log.w("TtsFloat", "show failed: ${e.message}")
        }
    }

    fun hide() {
        stopWave()
        try { view?.let { wm?.removeView(it) } } catch (_: Exception) {}
        view = null; wm = null; btn = null; status = null
        bars.clear()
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

    private fun buildUi(c: Context): LinearLayout {
        val root = LinearLayout(c).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(dp(c, 14), dp(c, 8), dp(c, 8), dp(c, 8))
            background = GradientDrawable().apply {
                cornerRadius = dp(c, 999).toFloat()
                setColor(0xF51B1D22.toInt())
            }
            elevation = dp(c, 8).toFloat()
        }
        // 波形（4 根橙红柱）
        val wave = LinearLayout(c).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, 0, dp(c, 10), 0)
        }
        repeat(4) { i ->
            val bar = View(c).apply {
                background = GradientDrawable().apply {
                    cornerRadius = dp(c, 2).toFloat()
                    setColor(0xFFFF5A2C.toInt())
                }
                layoutParams = LinearLayout.LayoutParams(dp(c, 3), dp(c, 5 + i * 2))
            }
            wave.addView(bar)
            bars.add(bar)
        }
        val st = TextView(c).apply {
            text = "TTS 播讲中"
            textSize = 12f
            setTextColor(Color.WHITE)
            setPadding(0, 0, dp(c, 10), 0)
        }
        val b = Button(c).apply {
            text = "⏸ 暂停"
            textSize = 12f
            isAllCaps = false
            setTextColor(0xFF181A1F.toInt())
            background = GradientDrawable().apply {
                cornerRadius = dp(c, 999).toFloat()
                setColor(Color.WHITE)
            }
            minWidth = 0; minimumWidth = 0
            setPadding(dp(c, 14), dp(c, 4), dp(c, 14), dp(c, 4))
        }
        b.setOnClickListener {
            val engine = TtsEngine.get(c)
            val pausedNow = engine.togglePause()
            b.text = if (pausedNow) "▶ 继续" else "⏸ 暂停"
            st.text = if (pausedNow) "已暂停" else "TTS 播讲中"
            if (pausedNow) stopWave() else startWave()
        }
        root.addView(wave)
        root.addView(st)
        root.addView(b)
        btn = b; status = st
        attachDrag(root)
        return root
    }

    /** 拖动移动窗口；滑动距离小于 touchSlop 视为点击，不与按钮冲突 */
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
                MotionEvent.ACTION_UP -> moved
                else -> false
            }
        }
    }

    private fun dp(c: Context, v: Int): Int = (v * c.resources.displayMetrics.density).toInt()
    private fun dp(v: View, value: Int): Int = dp(v.context, value)
}
