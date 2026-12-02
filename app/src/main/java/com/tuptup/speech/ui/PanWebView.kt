package com.tuptup.speech.ui

import android.content.Context
import android.util.AttributeSet
import android.util.Log
import android.view.MotionEvent
import android.view.ViewConfiguration
import android.webkit.WebView
import java.util.Locale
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
    /** 视频号禁用 CSS transform/zoom 兜底（会让整页不绘制），只用原生滚动 */
    var cssPanEnabled = true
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

    /**
     * 同时走两条滚动通道：
     * 1) View.scrollBy —— 普通 WebView 页面；
     * 2) JS window.scrollBy —— 视频号这类吞 touch / 用固定视口的页面。
     */
    fun panBy(dx: Int, dy: Int) {
        scrollBy(dx, dy)
        // 视频号 login.html 把横向滚动放在 body 上（body{overflow:auto hidden!important}
        // + #app{min-width:1096px}），window.scrollBy 完全没反应。
        // 所以逐个滚动「真正有溢出且能滚」的容器，而不是只盯 window。
        evaluateJavascript(
            """(function(){
              var s = (window.visualViewport && window.visualViewport.scale) || 1;
              var x = ${dx} / s, y = ${dy} / s;
              var moved = [];
              function tryPan(el, name) {
                if (!el) return;
                var sx = 0, sy = 0;
                try { sx = el.scrollLeft || 0; sy = el.scrollTop || 0; } catch (e) { return; }
                try {
                  if (el.scrollLeft !== undefined) el.scrollLeft = sx + x;
                  if (el.scrollTop !== undefined) el.scrollTop = sy + y;
                  if ((el.scrollLeft || 0) !== sx || (el.scrollTop || 0) !== sy) moved.push(name);
                } catch (e) {}
              }
              tryPan(window, 'window');
              tryPan(document.scrollingElement, 'scrollingElement');
              tryPan(document.documentElement, 'html');
              tryPan(document.body, 'body');
              var nodes = document.querySelectorAll('*');
              for (var i = 0; i < nodes.length && moved.length < 4; i++) {
                var e = nodes[i];
                var tag = e.tagName || '';
                if (tag === 'INPUT' || tag === 'TEXTAREA' || tag === 'SELECT') continue;
                var canX = ((e.scrollWidth || 0) - (e.clientWidth || 0)) > 4;
                var canY = ((e.scrollHeight || 0) - (e.clientHeight || 0)) > 4;
                if (!canX && !canY) continue;
                tryPan(e, tag + '#' + (e.id || '') + '.' + String(e.className || ''));
              }
              // CSS transform 兜底：视频号禁用（会让整页不绘制），只靠上面的原生容器滚动。
              var z = parseFloat(window.__tuptupZoom || 1);
              var px = parseFloat(window.__tuptupPanX || 0) + ${dx};
              var py = parseFloat(window.__tuptupPanY || 0) + ${dy};
              if (${cssPanEnabled}) {
                if (document.body) {
                  document.body.style.transformOrigin = '0 0';
                  document.body.style.transform = 'translate(' + (px / z) + 'px,' + (py / z) + 'px)';
                }
                window.__tuptupPanX = px;
                window.__tuptupPanY = py;
              }
              return JSON.stringify({
                moved: moved,
                windowX: window.scrollX,
                bodyX: document.body ? document.body.scrollLeft : -1,
                panX: px,
                panY: py,
                zoom: z
              });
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
     * WebView.zoomOut()/zoomIn() 对视频号这种 viewport+min-width 页面无效，
     * 直接给 body 加 CSS zoom。首次加载自动缩到屏宽，之后按钮可继续缩放。
     */
    fun autoFitContent() {
        val fit = Runnable {
            evaluateJavascript(
                """(function(){
                  var d = document.documentElement;
                  var b = document.body;
                  if (!b) return 'no body';
                  var sw = Math.max(d.scrollWidth || 0, b.scrollWidth || 0);
                  var vw = window.innerWidth || d.clientWidth || 0;
                  if (sw <= vw + 4) return JSON.stringify({vw:vw, sw:sw, z:window.__tuptupZoom || 1, skipped:true});
                  var z = Math.max(0.25, Math.min(1, (vw - 6) / sw));
                  b.style.zoom = z;
                  window.__tuptupZoom = z;
                  b.style.transformOrigin = '0 0';
                  b.style.transform = 'translate(0px,0px)';
                  window.__tuptupPanX = 0;
                  window.__tuptupPanY = 0;
                  return JSON.stringify({vw:vw, sw:sw, z:z});
                })()"""
            ) { result -> Log.d("PanWebViewDiag", "autofit=$result") }
        }
        fit.run()
        // Vue 页面异步渲染，1.5s 后再量一次
        postDelayed(fit, 1500)
    }

    /**
     * 视频号专用：只给 body 加 CSS zoom 把 1096px 布局缩到屏宽，绝对不写 transform。
     * 实测给视频号 body 设 transform（哪怕是 translate(0,0)）都会触发合成层 bug 整页不绘制；
     * 而单独 zoom 可以正常显示（logo/导航能出来）。
     */
    fun autoFitZoomOnly() {
        val fit = Runnable {
            evaluateJavascript(
                """(function(){
                  var d = document.documentElement;
                  var b = document.body;
                  if (!b) return 'no body';
                  // 视频号登录 iframe 在窄视口下被算成 0x0，二维码画不出来。
                  // 强制给 iframe 一个可用尺寸，并把它的 src 里的 color_scheme 固定为 light。
                  var ifs=document.querySelectorAll('iframe');
                  for(var k=0;k<ifs.length;k++){
                    var fr=ifs[k];
                    if(fr.src && fr.src.indexOf('login')>=0){
                      fr.style.width='300px';
                      fr.style.height='300px';
                      fr.style.minWidth='300px';
                      fr.style.minHeight='300px';
                    }
                  }
                  var sw = Math.max(d.scrollWidth || 0, b.scrollWidth || 0, 1096);
                  var vw = window.innerWidth || d.clientWidth || 0;
                  if (vw < 1) return 'no vw';
                  var z = Math.max(0.25, Math.min(1, (vw - 6) / sw));
                  b.style.zoom = z;
                  window.__tuptupZoom = z;
                  var dims=[];
                  for(var n=0;n<ifs.length;n++){var r=ifs[n].getBoundingClientRect();
                    dims.push(Math.round(r.width)+'x'+Math.round(r.height));}
                  return JSON.stringify({vw:vw, sw:sw, z:z, frames:dims});
                })()"""
            ) { result -> Log.d("PanWebViewDiag", "autofitZoomOnly=$result") }
        }
        fit.run()
        postDelayed(fit, 1200)
        postDelayed(fit, 3000)
    }

    /**
     * 视频号最终方案：不碰网页 CSS（CSS zoom/transform 会让 iframe 合成失败二维码空白），
     * 改为缩放 WebView 这个 View 本身（系统合成，稳定）。网页按 1200px 桌面布局，
     * View 缩放到屏宽即可完整显示二维码。
     */
    /** 只给视频号登录 iframe 一个可用尺寸，不碰 body 的 zoom/transform（那些会让整页不绘制） */
    fun ensureQrcodeIframeSize() {
        val apply = Runnable {
            evaluateJavascript(
                """(function(){
                  var ifs=document.querySelectorAll('iframe');
                  for(var k=0;k<ifs.length;k++){
                    var fr=ifs[k];
                    if(fr.src && (fr.src.indexOf('login')>=0 || fr.src.indexOf('qr')>=0)){
                      fr.style.width='360px'; fr.style.height='360px';
                      fr.style.minWidth='360px'; fr.style.minHeight='360px';
                    }
                  }
                  var r=ifs.length?ifs[0].getBoundingClientRect():null;
                  return r?Math.round(r.width)+'x'+Math.round(r.height):'no-iframe';
                })()"""
            ) { result -> Log.d("PanWebViewDiag", "iframeSize=$result") }
        }
        apply.run()
        postDelayed(apply, 1200)
        postDelayed(apply, 3000)
    }

    fun fitByViewScale() {
        val parentW = (parent as? android.view.View)?.width?.takeIf { it > 0 } ?: width
        if (parentW < 1) { postDelayed({ fitByViewScale() }, 300); return }
        val contentW = 1200f
        val s = (parentW.toFloat() / contentW).coerceIn(0.2f, 1f)
        pivotX = 0f
        pivotY = 0f
        scaleX = s
        scaleY = s
        Log.d("PanWebViewDiag", "fitByViewScale parentW=$parentW s=$s")
    }

    fun zoomInCss() = applyCssZoom(1.2)

    fun zoomOutCss() = applyCssZoom(1.0 / 1.2)

    private fun applyCssZoom(factor: Double) {
        val f = String.format(Locale.US, "%.4f", factor)
        evaluateJavascript(
            """(function(){
              var z = parseFloat(window.__tuptupZoom || 1);
              z = Math.max(0.25, Math.min(4, z * $f));
              document.body.style.zoom = z;
              window.__tuptupZoom = z;
              return z;
            })()""", null
        )
    }

    /** 一次性诊断：确认页面是否真的可滚动、缩放比例是多少 */
    fun dumpScrollMetrics(tag: String) {
        evaluateJavascript(
            """(function(){
              var d = document.documentElement;
              var b = document.body;
              var vv = window.visualViewport;
              var app = document.querySelector('#app');
              var info = {
                innerWidth: window.innerWidth,
                outerWidth: window.outerWidth,
                clientWidth: d.clientWidth,
                scrollWidth: d.scrollWidth,
                clientHeight: d.clientHeight,
                scrollHeight: d.scrollHeight,
                bodyScrollWidth: b ? b.scrollWidth : -1,
                vvWidth: vv ? vv.width : -1,
                scale: vv ? vv.scale : -1,
                scrollX: window.scrollX,
                scrollY: window.scrollY,
                appMinWidth: app ? getComputedStyle(app).minWidth : '',
                appWidth: app ? app.getBoundingClientRect().width : -1
              };
              return JSON.stringify(info);
            })()"""
        ) { result -> Log.d("PanWebViewDiag", "$tag metrics=$result") }

        evaluateJavascript(
            """(function(){
              var before = window.scrollX;
              try { window.scrollTo(400, 0); } catch (e) { return 'ERR ' + e; }
              var after = window.scrollX;
              try { window.scrollTo(before, window.scrollY); } catch (e) {}
              return JSON.stringify({before: before, after: after});
            })()"""
        ) { result -> Log.d("PanWebViewDiag", "$tag probe=$result") }
    }
}
