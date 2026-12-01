package com.tuptup.speech.ui

import android.content.Context
import android.util.AttributeSet
import android.util.Log
import android.view.MotionEvent
import android.view.ViewConfiguration
import android.webkit.WebView
import kotlin.math.abs
import kotlin.math.hypot

/**
 * 内嵌浏览器手势层：
 *  - 单指拖动 → CSS transform 平移（视频号这类站点吞 touch，原生 scrollBy 无效）；
 *  - 双指捏合 → CSS zoom 缩放（不依赖 WebView 原生 zoom，视频号 viewport 锁死也有效）；
 *  - 点击/输入完全交回页面，不干扰登录和扫码。
 *
 * 页面首次加载会自动缩到屏宽；之后全靠手势，不需要屏幕按钮。
 */
class PanWebView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : WebView(context, attrs) {

    private val touchSlop = ViewConfiguration.get(context).scaledTouchSlop
    private var downX = 0f
    private var downY = 0f
    private var lastX = 0f
    private var lastY = 0f
    private var dragging = false
    private var cancelSent = false
    private var pinchDistance = 0f

    override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        when (ev.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                downX = ev.x
                downY = ev.y
                lastX = ev.x
                lastY = ev.y
                dragging = false
                cancelSent = false
                pinchDistance = 0f
                parent?.requestDisallowInterceptTouchEvent(true)
                return super.dispatchTouchEvent(ev)
            }

            MotionEvent.ACTION_POINTER_DOWN -> {
                if (ev.pointerCount >= 2) {
                    pinchDistance = distance(ev)
                    dragging = false
                    sendCancelOnce(ev)
                    parent?.requestDisallowInterceptTouchEvent(true)
                    return true
                }
                return super.dispatchTouchEvent(ev)
            }

            MotionEvent.ACTION_MOVE -> {
                if (ev.pointerCount >= 2) {
                    val d = distance(ev)
                    if (pinchDistance > 1f) {
                        val ratio = d / pinchDistance
                        if (abs(ratio - 1f) > 0.004f) zoomBy(ratio.toFloat())
                    }
                    pinchDistance = d
                    sendCancelOnce(ev)
                    parent?.requestDisallowInterceptTouchEvent(true)
                    return true
                }

                if (pinchDistance > 0f) {
                    // 刚从双指变单指：重置基准，避免跳动
                    pinchDistance = 0f
                    lastX = ev.x
                    lastY = ev.y
                    dragging = false
                    return true
                }

                if (!dragging) {
                    if (abs(ev.x - downX) >= touchSlop || abs(ev.y - downY) >= touchSlop) {
                        dragging = true
                        parent?.requestDisallowInterceptTouchEvent(true)
                        sendCancelOnce(ev)
                        val dxStart = (lastX - ev.x).toInt()
                        val dyStart = (lastY - ev.y).toInt()
                        panBy(dxStart, dyStart)
                        lastX = ev.x
                        lastY = ev.y
                        return true
                    }
                    lastX = ev.x
                    lastY = ev.y
                    return super.dispatchTouchEvent(ev)
                }

                val dx = (lastX - ev.x).toInt()
                val dy = (lastY - ev.y).toInt()
                if (dx != 0 || dy != 0) panBy(dx, dy)
                lastX = ev.x
                lastY = ev.y
                return true
            }

            MotionEvent.ACTION_POINTER_UP -> {
                pinchDistance = 0f
                if (ev.pointerCount - 1 == 1) {
                    val remain = if (ev.actionIndex == 0) 1 else 0
                    lastX = ev.getX(remain)
                    lastY = ev.getY(remain)
                    downX = lastX
                    downY = lastY
                }
                dragging = false
                return true
            }

            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                val wasActive = dragging || pinchDistance > 0f
                dragging = false
                cancelSent = false
                pinchDistance = 0f
                if (wasActive) return true
                return super.dispatchTouchEvent(ev)
            }

            else -> return super.dispatchTouchEvent(ev)
        }
    }

    private fun distance(ev: MotionEvent): Float {
        if (ev.pointerCount < 2) return 0f
        return hypot(ev.getX(0) - ev.getX(1), ev.getY(0) - ev.getY(1))
    }

    private fun sendCancelOnce(ev: MotionEvent) {
        if (cancelSent) return
        val cancel = MotionEvent.obtain(
            ev.downTime, ev.eventTime, MotionEvent.ACTION_CANCEL, ev.x, ev.y, ev.metaState
        )
        super.dispatchTouchEvent(cancel)
        cancel.recycle()
        cancelSent = true
    }

    /** 同时走 View 滚动和页面内各滚动容器；最后用 CSS transform 兜底（视频号就是锁死的） */
    fun panBy(dx: Int, dy: Int) {
        scrollBy(dx, dy)
        evaluateJavascript(
            """(function(){
              var s = (window.visualViewport && window.visualViewport.scale) || 1;
              var x = ${dx} / s, y = ${dy} / s;
              function tryPan(el) {
                if (!el) return;
                var sx = 0, sy = 0;
                try { sx = el.scrollLeft || 0; sy = el.scrollTop || 0; } catch (e) { return; }
                try {
                  if (el.scrollLeft !== undefined) el.scrollLeft = sx + x;
                  if (el.scrollTop !== undefined) el.scrollTop = sy + y;
                } catch (e) {}
              }
              tryPan(window);
              tryPan(document.scrollingElement);
              tryPan(document.documentElement);
              tryPan(document.body);
              var px = parseFloat(window.__tuptupPanX || 0) + ${dx};
              var py = parseFloat(window.__tuptupPanY || 0) + ${dy};
              if (document.body) {
                document.body.style.transformOrigin = '0 0';
                document.body.style.transform = 'translate(' + px + 'px,' + py + 'px)';
              }
              window.__tuptupPanX = px;
              window.__tuptupPanY = py;
            })()""", null
        )
    }

    fun resetPan() {
        scrollTo(0, 0)
        evaluateJavascript(
            """(function(){
              window.scrollTo(0,0);
              window.__tuptupPanX = 0;
              window.__tuptupPanY = 0;
              if (document.body) {
                document.body.scrollLeft = 0;
                document.body.scrollTop = 0;
                document.body.style.transform = 'translate(0px,0px)';
              }
            })()""", null
        )
    }

    /**
     * 页面加载完成：只重置平移，不自动改 CSS zoom。
     *
     * 实测教训：给视频号登录页的 body 设 `zoom:0.294` 会让整页像素全空白
     * （DOM 有内容、scrollWidth=1096，但渲染不出来）。v181/v185 白屏就是这个原因。
     * 现在改用 WebView 原生 zoomBy() 做缩放（双指手势触发），CSS zoom 只用于平移换算。
     */
    fun autoFitContent() {
        val fit = Runnable {
            evaluateJavascript(
                """(function(){
                  var b = document.body;
                  if (!b) return 'no body';
                  b.style.transformOrigin = '0 0';
                  b.style.transform = 'translate(0px,0px)';
                  window.__tuptupPanX = 0;
                  window.__tuptupPanY = 0;
                  return JSON.stringify({
                    sw: Math.max(document.documentElement.scrollWidth||0, b.scrollWidth||0),
                    vw: window.innerWidth||0
                  });
                })()"""
            ) { result -> Log.d("PanWebView", "autofit=$result") }
        }
        fit.run()
        postDelayed(fit, 1500)
    }

    fun zoomInCss() = zoomBy(1.18f)

    fun zoomOutCss() = zoomBy(1f / 1.18f)

    /**
     * 一次性诊断 + 强制重绘。
     *
     * 视频号登录页在 WebView 里 DOM 加载完成（innerText 有「视频号助手 / 一站式服务」）
     * 但像素全空白，直到执行一次 `window.scrollTo(400,0)` 再滚回才真正合成图层。
     * v177 之所以能显示，就是因为 onPageFinished 里调了这个方法。
     * 别删掉那句 scrollTo —— 它不是诊断残留，是视频号可见的必要条件。
     */
    fun dumpScrollMetrics(tag: String) {
        evaluateJavascript(
            """(function(){
              var d = document.documentElement;
              var b = document.body;
              var vv = window.visualViewport;
              var app = document.querySelector('#app');
              var info = {
                vw: window.innerWidth, sw: d.scrollWidth,
                bodySw: b ? b.scrollWidth : -1,
                scale: vv ? vv.scale : -1,
                scrollX: window.scrollX,
                appMinWidth: app ? getComputedStyle(app).minWidth : ''
              };
              return JSON.stringify(info);
            })()"""
        ) { result -> Log.d("PanWebView", "$tag metrics=$result") }

        // ← 这句才是关键：强制 layout/composite，让空白页真正绘制出来
        evaluateJavascript(
            """(function(){
              var before = window.scrollX;
              try { window.scrollTo(400, 0); } catch (e) { return 'ERR ' + e; }
              var after = window.scrollX;
              try { window.scrollTo(before, window.scrollY); } catch (e) {}
              return JSON.stringify({before: before, after: after});
            })()"""
        ) { result -> Log.d("PanWebView", "$tag probe=$result") }
    }
}
