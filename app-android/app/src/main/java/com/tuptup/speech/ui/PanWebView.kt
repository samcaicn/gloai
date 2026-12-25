package com.tuptup.speech.ui

import android.content.Context
import android.util.AttributeSet
import android.util.Log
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
              // 站点把滚动锁死时（视频号就是），直接用 CSS transform 平移整个 body。
              // transformOrigin 固定左上角，位移量按当前 CSS zoom 反算。
              // 注意方向：scrollBy/scrollLeft 是「视口移动」语义，translate 是「内容位移」语义，
              // 两者符号相反。手势里的 dx/dy 是视口移动量，transform 必须取负号才跟手。
              var z = parseFloat(window.__tuptupZoom || 1);
              var px = parseFloat(window.__tuptupPanX || 0) - ${dx};
              var py = parseFloat(window.__tuptupPanY || 0) - ${dy};
              if (document.body) {
                document.body.style.transformOrigin = '0 0';
                document.body.style.transform = 'translate(' + (px / z) + 'px,' + (py / z) + 'px)';
              }
              window.__tuptupPanX = px;
              window.__tuptupPanY = py;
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

    /**
     * WebView.zoomOut()/zoomIn() 对视频号这种 viewport+min-width 页面无效，
     * 直接给 body 加 CSS zoom，首次加载自动缩到屏宽。
     * 缩放/平移手势由 dispatchTouchEvent + WebView 原生双指缩放在运行时处理，不需要按钮。
     */
    fun autoFitContent() {
        // 用物理屏宽（CSS px）而非 window.innerWidth：
        // 原版注入 viewport width=1280 后 innerWidth 会是 1280，按它算 zoom 会跳过缩放，
        // 手机屏只能看到页面左上角。这里固定按屏宽缩放，保证桌面版网页完整可见。
        val metrics = resources.displayMetrics
        val screenCssWidth = (metrics.widthPixels / metrics.density).toInt()
        val fit = Runnable {
            evaluateJavascript(
                """(function(){
                  var d = document.documentElement;
                  var b = document.body;
                  if (!b) return 'no body';
                  var sw = Math.max(d.scrollWidth || 0, b.scrollWidth || 0);
                  var vw = ${screenCssWidth};
                  if (sw <= vw + 4) return JSON.stringify({vw:vw, sw:sw, z:window.__tuptupZoom || 1, skipped:true});
                  var z = Math.max(0.2, Math.min(1, (vw - 6) / sw));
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
     * 原版智享直播（T2/q.a）在页面加载完成后注入的桌面反检测脚本：
     * 把 navigator.userAgent / platform / userAgentData / maxTouchPoints 全改成 Windows Chrome，
     * 并插入 viewport width=1280。这是原版各平台网页能正常加载、不跳「请在电脑上登录」的关键。
     * 直接照搬原版逻辑。
     */
    fun injectDesktopSpoof() {
        val spoof = "(function() {\n" +
            "  try {\n" +
            "    Object.defineProperty(navigator, 'userAgent', { get: function() { return \"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/138.0.0.0 Safari/537.36\"; }, configurable: true });\n" +
            "    Object.defineProperty(navigator, 'platform', { get: function() { return \"Win32\"; }, configurable: true });\n" +
            "    Object.defineProperty(navigator, 'maxTouchPoints', { get: function() { return 0; }, configurable: true });\n" +
            "    if (navigator.userAgentData) {\n" +
            "      Object.defineProperty(navigator, 'userAgentData', {\n" +
            "        get: function() { return { brands: [{ brand: 'Not)A;Brand', version: '8' }, { brand: 'Chromium', version: '138' }, { brand: 'Google Chrome', version: '138' }], mobile: false, platform: 'Windows', getHighEntropyValues: function() { return Promise.resolve({ platform: 'Windows', platformVersion: '10.0.0', architecture: 'x86', model: '', uaFullVersion: '138.0.0.0' }); } }; },\n" +
            "        configurable: true\n" +
            "      });\n" +
            "    }\n" +
            "    try { Object.defineProperty(window, 'orientation', { get: function() { return undefined; }, configurable: true }); } catch(e) {}\n" +
            "    return \"desktop override injected\";\n" +
            "  } catch(e) { return \"Error: \" + e.toString(); }\n" +
            "})();"
        evaluateJavascript(spoof, null)
        // viewport width=1280（原版同款）
        evaluateJavascript(
            "(function() {\n" +
                "  var meta = document.createElement('meta');\n" +
                "  meta.name = \"viewport\";\n" +
                "  meta.content = \"width=1280\";\n" +
                "  document.getElementsByTagName('head')[0].appendChild(meta);\n" +
                "})();", null)
        // 静音所有 video/audio（原版同款，避免直播页自动出声）
        evaluateJavascript(
            "(function() {\n" +
                "  var videos = document.querySelectorAll(\"video\");\n" +
                "  var audios = document.querySelectorAll(\"audio\");\n" +
                "  videos.forEach(function(video) { video.muted = true; });\n" +
                "  audios.forEach(function(audio) { audio.muted = true; });\n" +
                "})();", null)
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
