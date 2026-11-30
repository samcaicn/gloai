package com.tuptup.speech.ui

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.ViewConfiguration
import android.webkit.WebView
import kotlin.math.abs

/**
 * 可强制拖动的 WebView。
 *
 * 视频号 login.html 的 #app 设了 min-width:1096px，手机视口只有 240~360px，
 * 站点自己吞掉触摸后 WebView 原生滚动不生效（实测 adb swipe 页面不动）。
 * 这里在 dispatchTouchEvent 层把「单指拖动」转成 View.scrollBy，不依赖页面 JS；
 * 双指仍交回 WebView 做缩放，点击/输入不受影响。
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

    override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        when (ev.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                downX = ev.x
                downY = ev.y
                lastX = ev.x
                lastY = ev.y
                dragging = false
                cancelSent = false
                // 不让 Compose / Dialog 父级抢走拖动
                parent?.requestDisallowInterceptTouchEvent(true)
                return super.dispatchTouchEvent(ev)
            }

            MotionEvent.ACTION_POINTER_DOWN -> {
                // 双指缩放交回 WebView 原生处理
                dragging = false
                cancelSent = false
                return super.dispatchTouchEvent(ev)
            }

            MotionEvent.ACTION_MOVE -> {
                if (ev.pointerCount > 1) {
                    dragging = false
                    cancelSent = false
                    return super.dispatchTouchEvent(ev)
                }

                if (!dragging) {
                    if (abs(ev.x - downX) >= touchSlop || abs(ev.y - downY) >= touchSlop) {
                        dragging = true
                        parent?.requestDisallowInterceptTouchEvent(true)
                        // 让页面取消可能已经开始的长按/点击，避免拖完误触
                        if (!cancelSent) {
                            val cancel = MotionEvent.obtain(
                                ev.downTime, ev.eventTime, MotionEvent.ACTION_CANCEL,
                                ev.x, ev.y, ev.metaState
                            )
                            super.dispatchTouchEvent(cancel)
                            cancel.recycle()
                            cancelSent = true
                        }
                        // 达阈值这一帧也位移，手感不丢
                        scrollBy((lastX - ev.x).toInt(), (lastY - ev.y).toInt())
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
                if (dx != 0 || dy != 0) scrollBy(dx, dy)
                lastX = ev.x
                lastY = ev.y
                return true // 自己消费，页面不会把拖动当点击/滑动
            }

            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL, MotionEvent.ACTION_POINTER_UP -> {
                if (dragging) {
                    dragging = false
                    cancelSent = false
                    return true
                }
                return super.dispatchTouchEvent(ev)
            }

            else -> return super.dispatchTouchEvent(ev)
        }
    }

    /** 供 UI 兜底按钮调用 */
    fun panBy(dx: Int, dy: Int) = scrollBy(dx, dy)

    fun resetPan() = scrollTo(0, 0)
}
