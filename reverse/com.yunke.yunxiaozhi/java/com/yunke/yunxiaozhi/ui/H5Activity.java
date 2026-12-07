package com.yunke.yunxiaozhi.ui;
public class H5Activity extends androidx.appcompat.app.AppCompatActivity implements com.yunke.yunxiaozhi.widget.CustomerSelectDialog$OnCustomerPickedListener {
    public static final String ACTION_TEST_SELECT = "com.yunke.yunxiaozhi.TEST_SELECT";
    private static final float DRAWER_CLOSE_TRIGGER_DP = 16992;
    private static final float EDGE_SWIPE_START_DP = 16976;
    private static final float EDGE_SWIPE_TRIGGER_DP = 17040;
    public static final String EXTRA_URL = "extra_url";
    private static final int GESTURE_BACK = 1;
    private static final String GESTURE_BRIDGE_NAME = "androidXzGesture";
    private static final int GESTURE_CLOSE_DRAWER = 3;
    private static final int GESTURE_NONE = 0;
    private static final int GESTURE_OPEN_DRAWER = 2;
    private static final String H5_PATH = "/work-phone/aihub";
    private static final int REQ_RECORD_AUDIO = 1001;
    private static final int REQ_WRITE_STORAGE_SAVE_IMAGE = 1002;
    private static final String TAG = "H5";
    private com.just.agentweb.AgentWeb agentWeb;
    private android.view.ViewGroup agentWebHost;
    private com.yunke.yunxiaozhi.widget.EdgeSwipeIndicatorView edgeSwipeIndicator;
    private android.view.View errorPage;
    private float gestureDownX;
    private float gestureDownY;
    private int gestureKind;
    private boolean gestureLocked;
    private boolean gestureReadyHapticSent;
    private boolean gestureTracking;
    private volatile boolean h5DrawerOpen;
    private volatile boolean h5HasBackLayer;
    private volatile boolean h5Ready;
    private volatile boolean h5TouchBlocked;
    private final java.util.concurrent.ExecutorService imageSaveExecutor;
    private boolean isImeVisible;
    private long lastRootBackPressMs;
    private final android.os.Handler mainHandler;
    private boolean navigatingAuthExit;
    private com.yunke.yunxiaozhi.model.Customer pendingCustomer;
    private String pendingSaveImageDataUrl;
    private android.widget.ProgressBar progressBar;
    private int statusBarInsetPx;
    private int touchSlop;
    private com.yunke.yunxiaozhi.speech.XzVoiceRecognizer voiceRecognizer;
    private android.view.ViewGroup webParent;
    private com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge webSocketBridge;
    private android.webkit.WebView webView;

    public H5Activity()
    {
        this.h5Ready = 0;
        this.navigatingAuthExit = 0;
        this.imageSaveExecutor = java.util.concurrent.Executors.newSingleThreadExecutor();
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.statusBarInsetPx = -1;
        this.isImeVisible = 0;
        this.lastRootBackPressMs = 0;
        this.h5DrawerOpen = 0;
        this.h5HasBackLayer = 0;
        this.h5TouchBlocked = 0;
        this.gestureKind = 0;
        return;
    }

    static synthetic boolean access$1002(com.yunke.yunxiaozhi.ui.H5Activity p0, boolean p1)
    {
        p0.h5TouchBlocked = p1;
        return p1;
    }

    static synthetic com.yunke.yunxiaozhi.speech.XzVoiceRecognizer access$1100(com.yunke.yunxiaozhi.ui.H5Activity p0)
    {
        return p0.voiceRecognizer;
    }

    static synthetic void access$1200(com.yunke.yunxiaozhi.ui.H5Activity p0, String p1)
    {
        p0.dispatchVoiceError(p1);
        return;
    }

    static synthetic void access$1300(com.yunke.yunxiaozhi.ui.H5Activity p0)
    {
        p0.checkRecordAudioPermission();
        return;
    }

    static synthetic void access$1400(com.yunke.yunxiaozhi.ui.H5Activity p0)
    {
        p0.interruptTtsPlayback();
        return;
    }

    static synthetic void access$1500(com.yunke.yunxiaozhi.ui.H5Activity p0)
    {
        p0.dispatchVoiceEnd();
        return;
    }

    static synthetic void access$1600(com.yunke.yunxiaozhi.ui.H5Activity p0, String p1, boolean p2)
    {
        p0.dispatchVoiceResult(p1, p2);
        return;
    }

    static synthetic android.widget.ProgressBar access$1700(com.yunke.yunxiaozhi.ui.H5Activity p0)
    {
        return p0.progressBar;
    }

    static synthetic void access$1800(com.yunke.yunxiaozhi.ui.H5Activity p0)
    {
        p0.adaptH5StatusBarInsets();
        return;
    }

    static synthetic void access$1900(com.yunke.yunxiaozhi.ui.H5Activity p0)
    {
        p0.injectKeyboardFixJs();
        return;
    }

    static synthetic void access$2000(com.yunke.yunxiaozhi.ui.H5Activity p0)
    {
        p0.injectVoicePolyfillJs();
        return;
    }

    static synthetic void access$2100(com.yunke.yunxiaozhi.ui.H5Activity p0)
    {
        p0.injectNativeWebSocketShim();
        return;
    }

    static synthetic void access$2200(com.yunke.yunxiaozhi.ui.H5Activity p0)
    {
        p0.injectH5GestureBridgeJs();
        return;
    }

    static synthetic boolean access$2302(com.yunke.yunxiaozhi.ui.H5Activity p0, boolean p1)
    {
        p0.h5Ready = p1;
        return p1;
    }

    static synthetic void access$2400(com.yunke.yunxiaozhi.ui.H5Activity p0)
    {
        p0.deliverPendingCustomer();
        return;
    }

    static synthetic void access$2500(com.yunke.yunxiaozhi.ui.H5Activity p0)
    {
        p0.showErrorPage();
        return;
    }

    static synthetic void access$500(com.yunke.yunxiaozhi.ui.H5Activity p0, String p1)
    {
        p0.handleSaveImageRequest(p1);
        return;
    }

    static synthetic void access$600(com.yunke.yunxiaozhi.ui.H5Activity p0)
    {
        p0.performSwitchAccount();
        return;
    }

    static synthetic void access$700(com.yunke.yunxiaozhi.ui.H5Activity p0, boolean p1, String p2)
    {
        p0.handleAuthExit(p1, p2);
        return;
    }

    static synthetic boolean access$802(com.yunke.yunxiaozhi.ui.H5Activity p0, boolean p1)
    {
        p0.h5DrawerOpen = p1;
        return p1;
    }

    static synthetic boolean access$902(com.yunke.yunxiaozhi.ui.H5Activity p0, boolean p1)
    {
        p0.h5HasBackLayer = p1;
        return p1;
    }

    private void adaptH5StatusBarInsets()
    {
        if (this.webView != null) {
            String v0_1 = this.getResources().getDisplayMetrics().density;
            if (v0_1 <= 0) {
                v0_1 = 1065353216;
            }
            int v1_0 = this.statusBarInsetPx;
            if (v1_0 < 0) {
                v1_0 = this.getStatusBarHeight();
            }
            int v2_1;
            if (!this.isInMultiWindowMode()) {
                v2_1 = 0;
            } else {
                v2_1 = 1;
            }
            if ((v1_0 <= 0) && (v2_1 == 0)) {
                v1_0 = Math.round((1103101952 * v0_1));
            }
            this.webView.evaluateJavascript(new StringBuilder("(function() {  try {    var meta = document.querySelector(\'meta[name=\"viewport\"]\');    if (meta) {      var c = meta.getAttribute(\'content\') || \'\';      if (c.indexOf(\'viewport-fit\') === -1) {        meta.setAttribute(\'content\', c + \', viewport-fit=cover\');      }    }    var dpr = window.devicePixelRatio || ").append(v0_1).append(" || 1;    var sbPx = ").append(v1_0).append(";    var topCssPx = sbPx > 0 ? Math.ceil(sbPx / dpr) : 0;    var root = document.documentElement;    if (root) {      root.style.setProperty(\'--xz-safe-area-top\', topCssPx + \'px\');    }    var style = document.getElementById(\'xz-status-bar-insets\');    if (!style) {      style = document.createElement(\'style\');      style.id = \'xz-status-bar-insets\';      (document.head || root).appendChild(style);    }    style.innerHTML = \'[class*=\"_aiHubNavbar_\"], [class*=\"_historyDrawer_\"] [class*=\"_historyPanel_\"], .rv-safe-area-top, .rv-nav-bar--safe-area-inset-top { padding-top: max(var(--xz-safe-area-top, 0px), env(safe-area-inset-top, 0px)) !important; } [class*=\"_aiHubNavbar_\"] > [class*=\"_aiHubTts\"] { top: calc(50% + max(var(--xz-safe-area-top, 0px), env(safe-area-inset-top, 0px)) / 2) !important; } [class*=\"_overdueHead_\"] { padding-top: calc(6px + max(var(--xz-safe-area-top, 0px), env(safe-area-inset-top, 0px))) !important; }\';    function replaceEnvTop(css) {      var out = \'\', i = 0, m;      var re = /env\\(\\s*safe-area-inset-top(?=\\s*[,)])/g;      while ((m = re.exec(css)) !== null) {        var j = re.lastIndex, depth = 1;        while (j < css.length && depth > 0) {          if (css[j] === \'(\') depth++;          else if (css[j] === \')\') depth--;          j++;        }        if (depth === 0) {          out += css.slice(i, m.index) + \'max(var(--xz-safe-area-top, 0px), env(safe-area-inset-top, 0px))\';          i = j;          re.lastIndex = j;        }      }      return out + css.slice(i);    }    function patchRuleList(rules) {      if (!rules) return;      for (var j = 0; j < rules.length; j++) {        var r = rules[j];        if (r.style) {          var txt = r.style.cssText;          if (txt && txt.indexOf(\'safe-area-inset-top\') !== -1 && txt.indexOf(\'--xz-safe-area-top\') === -1) {            r.style.cssText = replaceEnvTop(txt);          }        }        if (r.cssRules) { patchRuleList(r.cssRules); }      }    }    function patchAllStyles() {      for (var i = 0; i < document.styleSheets.length; i++) {        var ss = document.styleSheets[i];        if (ss.ownerNode && ss.ownerNode.id === \'xz-status-bar-insets\') continue;        try { patchRuleList(ss.cssRules); } catch(e) {}      }      var inlineEls = document.querySelectorAll(\'[style*=\"safe-area-inset-top\"]\');      for (var k = 0; k < inlineEls.length; k++) {        var st = inlineEls[k].getAttribute(\'style\') || \'\';        if (st.indexOf(\'--xz-safe-area-top\') === -1) {          inlineEls[k].setAttribute(\'style\', replaceEnvTop(st));        }      }      var links = document.querySelectorAll(\'link[rel=\"stylesheet\"]\');      for (var l = 0; l < links.length; l++) {        if (!links[l].dataset.xzSafeAreaWatched) {          links[l].dataset.xzSafeAreaWatched = \'1\';          links[l].addEventListener(\'load\', patchAllStyles);        }      }    }    patchAllStyles();    if (!window._xzSafeAreaObserver && root && typeof MutationObserver !== \'undefined\') {      window._xzSafeAreaObserver = new MutationObserver(function(mutations) {        var need = false;        for (var m = 0; m < mutations.length; m++) {          var nodes = mutations[m].addedNodes;          for (var n = 0; n < nodes.length; n++) {            var node = nodes[n];            if (node.nodeType === 1 && (node.tagName === \'STYLE\' || node.tagName === \'LINK\')) {              need = true;              break;            }          }          if (need) break;        }        if (need) patchAllStyles();      });      window._xzSafeAreaObserver.observe(root, { childList: true, subtree: true });    }  } catch(e) {}})();").toString(), 0);
            return;
        } else {
            return;
        }
    }

    private void adjustProgressBarMargin()
    {
        android.widget.ProgressBar v0_0 = this.statusBarInsetPx;
        if (v0_0 < null) {
            v0_0 = this.getStatusBarHeight();
        }
        android.view.ViewGroup$MarginLayoutParams v1_0 = this.progressBar;
        if (v1_0 != null) {
            android.view.ViewGroup$MarginLayoutParams v1_2 = ((android.view.ViewGroup$MarginLayoutParams) v1_0.getLayoutParams());
            if ((v1_2 != null) && (v1_2.topMargin != v0_0)) {
                v1_2.topMargin = v0_0;
                this.progressBar.setLayoutParams(v1_2);
            }
        }
        return;
    }

    private void cancelChildTouch(android.view.MotionEvent p9)
    {
        long v2 = android.os.SystemClock.uptimeMillis();
        android.view.MotionEvent v9_1 = android.view.MotionEvent.obtain(v2, v2, 3, p9.getX(), p9.getY(), 0);
        this.getWindow().superDispatchTouchEvent(v9_1);
        v9_1.recycle();
        return;
    }

    private void cancelEdgeGesture()
    {
        this.gestureTracking = 0;
        this.gestureLocked = 0;
        this.gestureKind = 0;
        com.yunke.yunxiaozhi.widget.EdgeSwipeIndicatorView v0_1 = this.edgeSwipeIndicator;
        if (v0_1 != null) {
            v0_1.hide();
        }
        return;
    }

    private void checkRecordAudioPermission()
    {
        if (androidx.core.content.ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") != 0) {
            androidx.core.app.ActivityCompat.requestPermissions(this, new String[] {"android.permission.RECORD_AUDIO"}), 1001);
        }
        return;
    }

    private void clearWebSessionStorage()
    {
        Exception v0_0 = this.webView;
        if (v0_0 != null) {
            v0_0.evaluateJavascript("try{[\'token\',\'userId\',\'companyCode\',\'userInfo\',\'aiApiKeyCache\'].forEach(function(k){localStorage.removeItem(k);});sessionStorage.clear();}catch(e){}", 0);
        }
        try {
            android.webkit.WebStorage.getInstance().deleteAllData();
            android.webkit.CookieManager.getInstance().removeSessionCookies(0);
            android.webkit.CookieManager.getInstance().flush();
        } catch (Exception v0_2) {
            com.yunke.yunxiaozhi.common.XzLog.e("H5", "清理 WebView 会话缓存失败，降级忽略", v0_2);
        }
        return;
    }

    private void closeH5Drawer()
    {
        String v0_0 = this.webView;
        if (v0_0 != null) {
            v0_0.evaluateJavascript("window._xzCloseHistoryDrawer && window._xzCloseHistoryDrawer();", 0);
            com.yunke.yunxiaozhi.common.XzLog.i("H5", "手势左滑关闭历史对话抽屉");
        }
        return;
    }

    private void deliverCustomer(com.yunke.yunxiaozhi.model.Customer p5)
    {
        String v1_2 = new org.json.JSONObject();
        try {
            v1_2.put("customerId", p5.id);
            v1_2.put("name", p5.customerName);
            v1_2.put("phone", p5.cellPhone);
            v1_2.put("companyName", p5.company);
            this.webView.evaluateJavascript(new StringBuilder("javascript:window.onCustomerSelected && window.onCustomerSelected(\'").append(com.yunke.yunxiaozhi.ui.H5Activity.escapeJs(v1_2.toString())).append("\')").toString(), 0);
            com.yunke.yunxiaozhi.common.XzLog.i("H5", "已投递所选客户给 H5");
            return;
        } catch (org.json.JSONException v5_8) {
            com.yunke.yunxiaozhi.common.XzLog.e("H5", "客户数据序列化失败", v5_8);
            return;
        }
    }

    private void deliverPendingCustomer()
    {
        com.yunke.yunxiaozhi.model.Customer v0 = this.pendingCustomer;
        if (v0 != null) {
            this.pendingCustomer = 0;
            this.deliverCustomer(v0);
        }
        return;
    }

    private void dispatchVoiceEnd()
    {
        android.webkit.WebView v0 = this.webView;
        if (v0 != null) {
            v0.evaluateJavascript("javascript:window._xzOnVoiceEnd && window._xzOnVoiceEnd();", 0);
        }
        return;
    }

    private void dispatchVoiceError(String p3)
    {
        if (this.webView != null) {
            this.webView.evaluateJavascript(new StringBuilder("javascript:window._xzOnVoiceError && window._xzOnVoiceError(\'").append(com.yunke.yunxiaozhi.ui.H5Activity.escapeJs(p3)).append("\');").toString(), 0);
        }
        return;
    }

    private void dispatchVoiceResult(String p3, boolean p4)
    {
        if (this.webView != null) {
            this.webView.evaluateJavascript(new StringBuilder("javascript:window._xzOnVoiceResult && window._xzOnVoiceResult(\'").append(com.yunke.yunxiaozhi.ui.H5Activity.escapeJs(p3)).append("\', ").append(p4).append(");").toString(), 0);
        }
        return;
    }

    private void enqueueSaveImage(String p5)
    {
        if (!this.imageSaveExecutor.isShutdown()) {
            String v2_0;
            String v0_3 = this.getApplicationContext();
            java.util.concurrent.ExecutorService v1_4 = new StringBuilder("H5 触发保存图片，len=");
            if (p5 == null) {
                v2_0 = 0;
            } else {
                v2_0 = p5.length();
            }
            com.yunke.yunxiaozhi.common.XzLog.i("H5", v1_4.append(v2_0).toString());
            try {
                this.imageSaveExecutor.execute(new com.yunke.yunxiaozhi.ui.H5Activity$$ExternalSyntheticLambda5(this, v0_3, p5));
            } catch (java.util.concurrent.RejectedExecutionException v5_1) {
                com.yunke.yunxiaozhi.common.XzLog.e("H5", "页面已销毁，跳过保存图片任务", v5_1);
            }
            return;
        } else {
            return;
        }
    }

    private static String escapeJs(String p3)
    {
        if (p3 != null) {
            return p3.replace("\\\\", "\\\\\\\\").replace("\'", "\\\\\'").replace("\n", "\\n").replace("\r", "");
        } else {
            return "";
        }
    }

    private int getStatusBarHeight()
    {
        int v0_1;
        int v0_2 = this.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (v0_2 <= 0) {
            v0_1 = 0;
        } else {
            v0_1 = this.getResources().getDimensionPixelSize(v0_2);
        }
        return v0_1;
    }

    private String h5Url()
    {
        String v0_3;
        if (this.getIntent() == null) {
            v0_3 = 0;
        } else {
            v0_3 = this.getIntent().getStringExtra("extra_url");
        }
        if (android.text.TextUtils.isEmpty(v0_3)) {
            String v0_2 = new StringBuilder(com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(this));
            v0_2.append("/work-phone/aihub?userId=");
            v0_2.append(android.net.Uri.encode(com.yunke.yunxiaozhi.data.AuthStore.getUserId(this)));
            v0_2.append("&token=").append(android.net.Uri.encode(com.yunke.yunxiaozhi.data.AuthStore.getToken(this)));
            StringBuilder v1_7 = com.yunke.yunxiaozhi.data.AuthStore.getCompanyCode(this);
            if (!android.text.TextUtils.isEmpty(v1_7)) {
                v0_2.append("&companyCode=").append(android.net.Uri.encode(v1_7));
            }
            v0_2.append("&package=").append(android.net.Uri.encode("com.yunke.yunxiaozhi"));
            StringBuilder v1_11 = com.yunke.yunxiaozhi.data.AuthStore.getName(this);
            if (!android.text.TextUtils.isEmpty(v1_11)) {
                v0_2.append("&userName=").append(android.net.Uri.encode(v1_11));
            }
            StringBuilder v1_14 = com.yunke.yunxiaozhi.data.AuthStore.getPhone(this);
            if (!android.text.TextUtils.isEmpty(v1_14)) {
                v0_2.append("&userPhone=").append(android.net.Uri.encode(v1_14));
            }
            v0_2.append("&loginSource=").append(android.net.Uri.encode(com.yunke.yunxiaozhi.data.AuthStore.getLoginSource(this)));
            return v0_2.toString();
        } else {
            return v0_3;
        }
    }

    private void handleAuthExit(boolean p3, String p4)
    {
        if ((!this.isFinishing()) && ((!this.isDestroyed()) && (!this.navigatingAuthExit))) {
            this.navigatingAuthExit = 1;
            this.pendingCustomer = 0;
            com.yunke.yunxiaozhi.common.XzLog.i("H5", new StringBuilder("H5 触发会话退出 source=").append(p4).append(" authExpired=").append(p3).toString());
            this.clearWebSessionStorage();
            if (p3 == null) {
                com.yunke.yunxiaozhi.ui.AuthSessionNavigator.navigateOnLogout(this);
            } else {
                com.yunke.yunxiaozhi.ui.AuthSessionNavigator.navigateOnAuthExpired(this, this.getString(com.yunke.yunxiaozhi.R$string.h5_token_invalid));
            }
        }
        return;
    }

    private boolean handleH5Gestures(android.view.MotionEvent p15)
    {
        int v0_0 = 0;
        if (p15 != 0) {
            int v1_5 = this.errorPage;
            if ((v1_5 == 0) || (v1_5.getVisibility() != 0)) {
                int v1_1 = this.getResources().getDisplayMetrics().density;
                com.yunke.yunxiaozhi.widget.EdgeSwipeIndicatorView v2_0 = p15.getActionMasked();
                int v3 = 1;
                if (v2_0 == null) {
                    this.gestureDownX = p15.getX();
                    this.gestureDownY = p15.getY();
                    this.h5TouchBlocked = 0;
                    if (p15.getPointerCount() != 1) {
                        v3 = 0;
                    }
                    this.gestureTracking = v3;
                    this.gestureLocked = 0;
                    this.gestureKind = 0;
                    this.gestureReadyHapticSent = 0;
                    float v15_4 = this.edgeSwipeIndicator;
                    if (v15_4 != 0) {
                        v15_4.hide();
                    }
                } else {
                    if (v2_0 == 1) {
                        if ((this.gestureTracking) || (this.gestureLocked)) {
                            com.yunke.yunxiaozhi.widget.EdgeSwipeIndicatorView v2_7 = this.gestureLocked;
                            float v8_2 = this.gestureKind;
                            float v9_7 = (p15.getX() - this.gestureDownX);
                            float v15_7 = Math.abs((p15.getY() - this.gestureDownY));
                            this.cancelEdgeGesture();
                            if (v2_7 == null) {
                                return 0;
                            } else {
                                if ((v8_2 != 3) || ((v9_7 > (-1033895936 * v1_1)) || (Math.abs(v9_7) < (1067869798 * v15_7)))) {
                                    if ((v8_2 != 1) || ((v9_7 < (v1_1 * 1116733440)) || (v9_7 < (v15_7 * 1069547520)))) {
                                        if ((v8_2 == 2) && ((v9_7 >= (v1_1 * 1116733440)) && (v9_7 >= (v15_7 * 1069547520)))) {
                                            this.openH5Drawer();
                                        }
                                    } else {
                                        this.performGestureBack();
                                    }
                                } else {
                                    this.closeH5Drawer();
                                }
                                return 1;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        if (v2_0 == 2) {
                            if (this.gestureTracking) {
                                com.yunke.yunxiaozhi.widget.EdgeSwipeIndicatorView v2_12 = (p15.getX() - this.gestureDownX);
                                float v8_5 = (p15.getY() - this.gestureDownY);
                                float v9_0 = Math.abs(v2_12);
                                float v8_0 = Math.abs(v8_5);
                                if (!this.gestureLocked) {
                                    int v10_1 = this.touchSlop;
                                    if ((v8_0 <= ((float) v10_1)) || (v8_0 <= v9_0)) {
                                        if (v9_0 > Math.max((((float) v10_1) * 1068708659), (1094713344 * v1_1))) {
                                            if (!this.h5TouchBlocked) {
                                                if (!this.h5DrawerOpen) {
                                                    if ((v2_12 <= 0) || (v9_0 <= (1070386381 * v8_0))) {
                                                        if (v2_12 < 0) {
                                                            this.gestureTracking = 0;
                                                            return 0;
                                                        }
                                                    } else {
                                                        int v6_11;
                                                        int v6_6 = this.getResources().getDisplayMetrics();
                                                        if ((this.gestureDownX > (1112539136 * v1_1)) && ((!this.h5Ready) || (this.gestureDownX > (((float) v6_6.widthPixels) * 1055286886)))) {
                                                            v6_11 = 0;
                                                        } else {
                                                            v6_11 = 1;
                                                        }
                                                        if (v6_11 != 0) {
                                                            int v6_15;
                                                            if (this.h5HasBackLayer) {
                                                                v6_15 = 1;
                                                            } else {
                                                                int v6_13 = this.webView;
                                                                if ((v6_13 == 0) || (!v6_13.canGoBack())) {
                                                                    v6_15 = 0;
                                                                }
                                                            }
                                                            int v6_16;
                                                            this.gestureLocked = 1;
                                                            if (v6_15 == 0) {
                                                                v6_16 = 2;
                                                            } else {
                                                                v6_16 = 1;
                                                            }
                                                            this.gestureKind = v6_16;
                                                            this.cancelChildTouch(p15);
                                                        } else {
                                                            this.gestureTracking = 0;
                                                            return 0;
                                                        }
                                                    }
                                                } else {
                                                    if ((v2_12 >= 0) || (v9_0 <= (1068708659 * v8_0))) {
                                                        this.gestureTracking = 0;
                                                        return 0;
                                                    } else {
                                                        this.gestureLocked = 1;
                                                        this.gestureKind = 3;
                                                        this.cancelChildTouch(p15);
                                                    }
                                                }
                                            } else {
                                                this.gestureTracking = 0;
                                                return 0;
                                            }
                                        }
                                    } else {
                                        this.gestureTracking = 0;
                                        return 0;
                                    }
                                }
                                if (!this.gestureLocked) {
                                    return 0;
                                } else {
                                    int v6_18 = this.gestureKind;
                                    if (((v6_18 == 1) || (v6_18 == 2)) && (this.edgeSwipeIndicator != null)) {
                                        int v1_8;
                                        int v1_3 = (v1_1 * 1116733440);
                                        float v5_2 = Math.max(0, Math.min(1065353216, (v2_12 / v1_3)));
                                        if ((v2_12 < v1_3) || (v2_12 < (v8_0 * 1069547520))) {
                                            v1_8 = 0;
                                        } else {
                                            v1_8 = 1;
                                        }
                                        if ((v1_8 == 0) || (this.gestureReadyHapticSent)) {
                                            if (v1_8 == 0) {
                                                this.gestureReadyHapticSent = 0;
                                            }
                                        } else {
                                            this.gestureReadyHapticSent = 1;
                                            this.edgeSwipeIndicator.performHapticFeedback(4);
                                        }
                                        if (this.gestureKind == 2) {
                                            v0_0 = 1;
                                        }
                                        this.edgeSwipeIndicator.showProgress(p15.getY(), v5_2, v1_8, v0_0);
                                    }
                                    return 1;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            if (v2_0 == 3) {
                                this.cancelEdgeGesture();
                                return 0;
                            } else {
                                if (v2_0 == 5) {
                                    this.cancelEdgeGesture();
                                    return 0;
                                } else {
                                    return 0;
                                }
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    private void handleRootBackPress()
    {
        if (!this.isImeVisible) {
            String v0_3 = android.os.SystemClock.uptimeMillis();
            if ((v0_3 - this.lastRootBackPressMs) > 2000) {
                this.lastRootBackPressMs = v0_3;
                com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.h5_press_back_again));
            } else {
                this.finish();
            }
            return;
        } else {
            this.hideSoftKeyboard();
            return;
        }
    }

    private void handleSaveImageRequest(String p3)
    {
        com.yunke.yunxiaozhi.ui.H5Activity$$ExternalSyntheticLambda7 v0_0 = this.getApplicationContext();
        if (com.yunke.yunxiaozhi.common.AlbumImageSaver.parseDataUrl(p3) != null) {
            if ((android.os.Build$VERSION.SDK_INT >= 29) || (androidx.core.content.ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") == 0)) {
                this.enqueueSaveImage(p3);
                return;
            } else {
                this.runOnUiThread(new com.yunke.yunxiaozhi.ui.H5Activity$$ExternalSyntheticLambda7(this, p3));
                return;
            }
        } else {
            com.yunke.yunxiaozhi.common.XzLog.e("H5", "saveImage 参数无效，跳过保存");
            this.mainHandler.post(new com.yunke.yunxiaozhi.ui.H5Activity$$ExternalSyntheticLambda6(v0_0));
            return;
        }
    }

    private void hideSoftKeyboard()
    {
        android.view.inputmethod.InputMethodManager v0_0 = this.webView;
        if (v0_0 != null) {
            v0_0.evaluateJavascript("if(document.activeElement&&(document.activeElement.tagName===\'INPUT\'||document.activeElement.tagName===\'TEXTAREA\'))document.activeElement.blur();", 0);
        }
        android.view.inputmethod.InputMethodManager v0_3 = ((android.view.inputmethod.InputMethodManager) this.getSystemService("input_method"));
        if (v0_3 != null) {
            android.os.IBinder v1_0 = this.webParent;
            if (v1_0 != null) {
                v0_3.hideSoftInputFromWindow(v1_0.getWindowToken(), 0);
            }
        }
        return;
    }

    private void injectH5GestureBridgeJs()
    {
        android.webkit.WebView v0 = this.webView;
        if (v0 != null) {
            v0.evaluateJavascript("(function() {  if (!window._xzGestureBridgeInstalled) {    window._xzGestureBridgeInstalled = true;    function isVisibleEl(sel) {      var els = document.querySelectorAll(sel);      for (var i = 0; i < els.length; i++) {        var el = els[i];        var cs = getComputedStyle(el);        if (cs.display !== \'none\' && cs.visibility !== \'hidden\') {          var r = el.getBoundingClientRect();          if (r.width > 0 && r.height > 0) return el;        }      }      return null;    }    function isDrawerOpen() {      var dr = document.querySelector(\'[class*=\"_historyDrawer_\"]\');      return !!(dr && dr.className.indexOf(\'_historyDrawerClosed_\') === -1 && dr.getBoundingClientRect().width > 0);    }    function hasBackLayer() {      return !!(isVisibleEl(\'#__vconsole .vc-panel\')        || isVisibleEl(\'.rv-dialog, .rv-action-sheet, .rv-popup\')        || isVisibleEl(\'[class*=\"_shareLayer_\"]\')        || isVisibleEl(\'[class*=\"_userMsgEditLayer_\"]\')        || isVisibleEl(\'[class*=\"_historyRenameLayer_\"]\')        || isVisibleEl(\'[class*=\"_historyActionLayer_\"]\')        || isVisibleEl(\'[class*=\"_voicePickerLayer_\"]\')        || isVisibleEl(\'[class*=\"_ttsSettingsLayer_\"]\')        || isVisibleEl(\'[class*=\"_themeView_\"]\'));    }    var lastDrawer = null, lastBack = null;    function syncUiState() {      try {        var d = isDrawerOpen();        var b = hasBackLayer();        if (d !== lastDrawer || b !== lastBack) {          lastDrawer = d; lastBack = b;          if (window.androidXzGesture && window.androidXzGesture.updateUiState) {            window.androidXzGesture.updateUiState(d, b);          }        }      } catch(e) {}    }    function clickFirst(sel) {      var el = isVisibleEl(sel);      if (el) { el.click(); return true; }      return false;    }    window._xzDismissTopLayer = function() {      try {        if (isVisibleEl(\'#__vconsole .vc-panel\') && clickFirst(\'#__vconsole .vc-hide\')) return \'closed:vconsole\';        if (isVisibleEl(\'.rv-dialog\') && (clickFirst(\'.rv-dialog .rv-dialog__cancel\') || clickFirst(\'.rv-dialog .rv-dialog__confirm\'))) return \'closed:dialog\';        if (isVisibleEl(\'.rv-action-sheet\') && (clickFirst(\'.rv-action-sheet__cancel\') || clickFirst(\'.rv-overlay\'))) return \'closed:actionSheet\';        if (isVisibleEl(\'.rv-popup\') && clickFirst(\'.rv-overlay\')) return \'closed:popup\';        if (isVisibleEl(\'[class*=\"_shareLayer_\"]\') && (clickFirst(\'[class*=\"_shareLayer_\"] [class*=\"_shareBtn_\"]\') || clickFirst(\'[class*=\"_shareMask_\"]\'))) return \'closed:share\';        if (isVisibleEl(\'[class*=\"_userMsgEditLayer_\"]\') && (clickFirst(\'[class*=\"_userMsgEditLayer_\"] [class*=\"_historyRenameBtnCancel_\"]\') || clickFirst(\'[class*=\"_userMsgEditMask_\"]\'))) return \'closed:edit\';        if (isVisibleEl(\'[class*=\"_historyRenameLayer_\"]\') && (clickFirst(\'[class*=\"_historyRenameLayer_\"] [class*=\"_historyRenameBtnCancel_\"]\') || clickFirst(\'[class*=\"_historyRenameMask_\"]\'))) return \'closed:rename\';        if (isVisibleEl(\'[class*=\"_historyActionLayer_\"]\') && clickFirst(\'[class*=\"_historyActionMask_\"]\')) return \'closed:historyAction\';        if (isVisibleEl(\'[class*=\"_voicePickerLayer_\"]\') && clickFirst(\'[class*=\"_voicePickerLayer_\"] [class*=\"_voiceNavBack_\"]\')) return \'closed:voicePicker\';        if (isVisibleEl(\'[class*=\"_ttsSettingsLayer_\"]\') && clickFirst(\'[class*=\"_ttsSettingsLayer_\"] [class*=\"_voiceNavBack_\"]\')) return \'closed:settings\';        if (isDrawerOpen() && clickFirst(\'[class*=\"_historyMask_\"]\')) return \'closed:drawer\';        if (isVisibleEl(\'[class*=\"_themeView_\"]\') && clickFirst(\'[class*=\"_themeBack_\"]\')) return \'closed:theme\';      } catch(e) {}      return \'none\';    };    window._xzOpenHistoryDrawer = function() {      try {        if (!isDrawerOpen() && !hasBackLayer()) {          return clickFirst(\'[class*=\"_aiHubNavIconWrap_\"]\');        }      } catch(e) {}      return false;    };    window._xzCloseHistoryDrawer = function() {      try {        if (isVisibleEl(\'[class*=\"_historyActionLayer_\"]\')) clickFirst(\'[class*=\"_historyActionMask_\"]\');        if (isDrawerOpen()) return clickFirst(\'[class*=\"_historyMask_\"]\');      } catch(e) {}      return false;    };    document.addEventListener(\'touchstart\', function(e) {      syncUiState();      var blocked = false;      try {        var tgt = e.target;        var touch = e.touches && e.touches[0];        var tx = touch ? touch.clientX : 999;        if (tgt && tgt.closest) {          if (tgt.closest(\'[class*=\"_voiceBarPress_\"], [class*=\"_voiceOverlay_\"], input, textarea, [role=\"slider\"], [class*=\"_ttsSettingsVol_\"], .rv-slider\')) {            blocked = true;          } else if (tx > 36) {            var p = tgt;            while (p && p !== document.body && p !== document.documentElement) {              if (p.clientWidth > 0 && p.scrollWidth > p.clientWidth + 6) {                var ox = getComputedStyle(p).overflowX;                if ((ox === \'auto\' || ox === \'scroll\') && p.scrollLeft > 1) { blocked = true; break; }                if (ox === \'auto\' || ox === \'scroll\') { blocked = true; break; }              }              p = p.parentElement;            }          }        }      } catch(err) {}      if (window.androidXzGesture && window.androidXzGesture.setTouchBlocked) {        window.androidXzGesture.setTouchBlocked(blocked);      }    }, { capture: true, passive: true });    var rafPending = false;    var scheduleSync = function() {      if (rafPending) return;      rafPending = true;      requestAnimationFrame(function() { rafPending = false; syncUiState(); });    };    if (typeof MutationObserver !== \'undefined\' && document.body) {      new MutationObserver(scheduleSync).observe(document.body, { childList: true, subtree: true, attributes: true, attributeFilter: [\'class\', \'style\'] });    }    syncUiState();  }})();", 0);
            return;
        } else {
            return;
        }
    }

    private void injectKeyboardFixJs()
    {
        android.webkit.WebView v0 = this.webView;
        if (v0 != null) {
            v0.evaluateJavascript("(function() {  if (window._xzKeyboardFixInjected) return;  window._xzKeyboardFixInjected = true;  function resetScroll() {    window.scrollTo(0, 0);    if (document.body) document.body.scrollTop = 0;    if (document.documentElement) document.documentElement.scrollTop = 0;  }  function isInputEl(el) {    return !!el && (el.tagName === \'INPUT\' || el.tagName === \'TEXTAREA\');  }  function blurActiveInput() {    var el = document.activeElement;    if (isInputEl(el)) { el.blur(); }  }  document.addEventListener(\'focusout\', function(e) {    if (isInputEl(e.target)) {      setTimeout(resetScroll, 100);    }  }, true);  var kbStartX = 0, kbStartY = 0, kbMoved = false;  document.addEventListener(\'touchstart\', function(e) {    if (!isInputEl(document.activeElement)) return;    var t = e.touches && e.touches[0];    kbStartX = t ? t.clientX : 0; kbStartY = t ? t.clientY : 0; kbMoved = false;  }, { capture: true, passive: true });  document.addEventListener(\'touchmove\', function(e) {    if (!isInputEl(document.activeElement)) return;    var t = e.touches && e.touches[0]; if (!t) return;    if (Math.abs(t.clientY - kbStartY) > 16 || Math.abs(t.clientX - kbStartX) > 16) {      kbMoved = true;      var scroller = e.target && e.target.closest(\'[class*=\"_chatArea_\"], [class*=\"_welcomeScroll_\"], [class*=\"_historyScroll_\"], [class*=\"_voiceScroll_\"]\');      if (scroller && !e.target.closest(\'input, textarea\')) { blurActiveInput(); }    }  }, { capture: true, passive: true });  document.addEventListener(\'touchend\', function(e) {    if (kbMoved || !isInputEl(document.activeElement)) return;    var tgt = e.target;    if (!tgt || tgt.closest(\'input, textarea, button, a, [role=\"button\"], [class*=\"_inputArea_\"], [class*=\"_bottomSection_\"], [class*=\"_historySearchBar_\"], [class*=\"_voiceSearch_\"], [class*=\"_aiActionBtn_\"], [class*=\"_reasoningBtn_\"]\')) return;    if (tgt.closest(\'[class*=\"_chatArea_\"], [class*=\"_welcomeScroll_\"], [class*=\"_historyScroll_\"], [class*=\"_voiceScroll_\"]\')) {      blurActiveInput();    }  }, { capture: true, passive: true });  if (window.visualViewport) {    var lastHeight = window.visualViewport.height;    window.visualViewport.addEventListener(\'resize\', function() {      var currentHeight = window.visualViewport.height;      if (currentHeight > lastHeight + 100) {        setTimeout(resetScroll, 50);      }      lastHeight = currentHeight;    });  }  window._xzResetScroll = resetScroll;})();", 0);
            return;
        } else {
            return;
        }
    }

    private void injectNativeWebSocketShim()
    {
        android.webkit.WebView v0 = this.webView;
        if (v0 != null) {
            v0.evaluateJavascript("(function(){ if(window.NativeWebSocket) return; var seq=0, map={}; window.__xzAudioContexts = window.__xzAudioContexts || []; try {  var OrigAudioCtx = window.AudioContext || window.webkitAudioContext;  if (OrigAudioCtx) {   var HookedAudioCtx = function() {    var inst = Reflect.construct(OrigAudioCtx, arguments);    window.__xzAudioContexts.push(inst);    return inst;   };   HookedAudioCtx.prototype = OrigAudioCtx.prototype;   try { Object.setPrototypeOf(HookedAudioCtx, OrigAudioCtx); } catch(e2) {}   window.AudioContext = HookedAudioCtx;   if (window.webkitAudioContext) window.webkitAudioContext = HookedAudioCtx;  } } catch(e) {} function call(j){ try{ window.nativeWebSocketBridge.post(j); }catch(e){} } function WS(url,opt){ opt=opt||{}; this.readyState=0; this.onopen=null; this.onmessage=null;  this.onclose=null; this.onerror=null; this._id=++seq; map[this._id]=this;  call(JSON.stringify({op:\'open\',id:this._id,url:url,headers:opt.headers||{}})); } WS.prototype.send=function(d){ call(JSON.stringify({op:\'send\',id:this._id,data:d})); }; WS.prototype.close=function(){ call(JSON.stringify({op:\'close\',id:this._id})); }; WS._dispatch=function(j){ var m; try{ m=(typeof j===\'string\')?JSON.parse(j):j; }catch(e){ return; }  var ws=map[m.id]; if(!ws) return; try{   if(m.event===\'open\'){ ws.readyState=1; if(ws.onopen) ws.onopen({}); }   else if(m.event===\'message\'){ ws.readyState=1; var ev={data:m.data}; if(m.binary) ev.binary=true; if(ws.onmessage) ws.onmessage(ev); }   else if(m.event===\'close\'){ ws.readyState=3; delete map[m.id]; if(ws.onclose) ws.onclose({code:m.code,reason:m.reason}); }  }catch(e){} }; window.NativeWebSocket=WS; })();", 0);
        }
        return;
    }

    private void injectVoicePolyfillJs()
    {
        android.webkit.WebView v0 = this.webView;
        if (v0 != null) {
            v0.evaluateJavascript("(function() {  if (window._xzVoicePolyfilled) return;  window._xzVoicePolyfilled = true;  function XzSpeechRecognition() {    this.lang = \'zh-CN\';    this.continuous = true;    this.interimResults = true;    this.maxAlternatives = 1;    this.onstart = null;    this.onaudiostart = null;    this.onspeechstart = null;    this.onresult = null;    this.onerror = null;    this.onend = null;    this._running = false;    window._xzCurrentRecognition = this;  }  XzSpeechRecognition.prototype.start = function() {    this._running = true;    window._xzCurrentRecognition = this;    if (window.androidVoice && window.androidVoice.startListening) {      window.androidVoice.startListening();    }    if (typeof this.onstart === \'function\') { this.onstart(); }  };  XzSpeechRecognition.prototype.stop = function() {    if (window.androidVoice && window.androidVoice.stopListening) {      window.androidVoice.stopListening();    }  };  XzSpeechRecognition.prototype.abort = function() {    this._running = false;    if (window.androidVoice && window.androidVoice.cancelListening) {      window.androidVoice.cancelListening();    }  };  window._xzOnVoiceResult = function(text, isFinal) {    var inst = window._xzCurrentRecognition;    if (inst && typeof inst.onresult === \'function\') {      var item = { 0: { transcript: text }, transcript: text, isFinal: isFinal, length: 1 };      var results = [item];      var event = { resultIndex: 0, results: results };      inst.onresult(event);    }  };  window._xzOnVoiceError = function(webError) {    var inst = window._xzCurrentRecognition;    if (inst && typeof inst.onerror === \'function\') {      inst.onerror({ error: webError });    }  };  window._xzOnVoiceEnd = function() {    var inst = window._xzCurrentRecognition;    if (inst) {      inst._running = false;      if (typeof inst.onend === \'function\') { inst.onend(); }    }  };  window.SpeechRecognition = XzSpeechRecognition;  window.webkitSpeechRecognition = XzSpeechRecognition;  if (!window._xzVoiceTouchInterceptorInstalled) {    window._xzVoiceTouchInterceptorInstalled = true;    var activeVoiceCancelFlag = null;    document.addEventListener(\'touchstart\', function(e) {      var voiceBtn = e.target && (e.target.closest(\'._voiceBarPress_zej52_504\') || e.target.closest(\'[class*=\"voiceBarPress\"]\'));      if (!voiceBtn) return;      try {        var key = Object.keys(voiceBtn).find(function(k) { return k.startsWith(\'__reactFiber\'); });        var fiber = key ? voiceBtn[key] : null;        while (fiber && (!fiber.memoizedProps || typeof fiber.memoizedProps.onVoicePressStart !== \'function\')) {          fiber = fiber.return;        }        if (fiber && fiber.memoizedProps) {          var props = fiber.memoizedProps;          if (props.loading && typeof props.onStop === \'function\') {            console.info(\'[xz-voice] 检测到 AI 正在分析中，用户按下语音按键，自动停止上一轮回答并开启新对话\');            var token = { released: false };            activeVoiceCancelFlag = token;            props.onStop();            setTimeout(function() {              if (!token.released && props.onVoicePressStart) {                props.onVoicePressStart(e);              }            }, 60);          }        }      } catch(err) {        console.warn(\'[xz-voice] 自动打断异常\', err);      }    }, true);    var markVoiceReleased = function() { if (activeVoiceCancelFlag) activeVoiceCancelFlag.released = true; };    document.addEventListener(\'touchend\', markVoiceReleased, true);    document.addEventListener(\'touchcancel\', markVoiceReleased, true);  }  console.info(\'[xz-voice] 全机型讯飞语音 Polyfill 挂载成功\');})();", 0);
            return;
        } else {
            return;
        }
    }

    private void interruptTtsPlayback()
    {
        android.webkit.WebView v0_0 = this.webSocketBridge;
        if (v0_0 != null) {
            v0_0.interruptTts();
        }
        android.webkit.WebView v0_1 = this.webView;
        if (v0_1 != null) {
            v0_1.evaluateJavascript("(function() {  try {    var stopped = 0;    var auds = document.querySelectorAll(\'audio\');    for (var i = 0; i < auds.length; i++) {      if (!auds[i].paused) { auds[i].pause(); stopped++; }    }    var ctxs = window.__xzAudioContexts;    if (ctxs && ctxs.length) {      for (var j = 0; j < ctxs.length; j++) {        var ctx = ctxs[j];        if (ctx && ctx.state === \'running\') { try { ctx.suspend().catch(function(){}); stopped++; } catch (e) {} }      }    }    if (stopped > 0) { console.info(\'[xz-tts] 抢话打断：静音 \' + stopped + \' 路页面音频\'); }  } catch (e) {}})();", 0);
            return;
        } else {
            return;
        }
    }

    static synthetic void lambda$enqueueSaveImage$4(android.content.Context p0, int p1)
    {
        com.yunke.yunxiaozhi.common.XzLog.toast(p0, p0.getString(p1));
        return;
    }

    static synthetic void lambda$handleSaveImageRequest$2(android.content.Context p1)
    {
        com.yunke.yunxiaozhi.common.XzLog.toast(p1, p1.getString(com.yunke.yunxiaozhi.R$string.h5_save_image_failed));
        return;
    }

    private void load()
    {
        this.errorPage.setVisibility(8);
        this.webView.setVisibility(0);
        this.h5Ready = 0;
        String v0_3 = this.webSocketBridge;
        if (v0_3 != null) {
            v0_3.closeAll();
        }
        String v0_1 = this.h5Url();
        com.yunke.yunxiaozhi.common.XzLog.i("H5", new StringBuilder("加载 H5 链接: ").append(com.yunke.yunxiaozhi.common.XzLog.sanitizeUrl(v0_1)).toString());
        this.agentWeb.getUrlLoader().loadUrl(v0_1);
        return;
    }

    private void openH5Drawer()
    {
        if (this.webView != null) {
            this.hideSoftKeyboard();
            this.webView.evaluateJavascript("window._xzOpenHistoryDrawer && window._xzOpenHistoryDrawer();", 0);
            com.yunke.yunxiaozhi.common.XzLog.i("H5", "手势右滑打开历史对话抽屉");
        }
        return;
    }

    private void performGestureBack()
    {
        android.webkit.WebView v0 = this.webView;
        if (v0 != null) {
            v0.evaluateJavascript("window._xzDismissTopLayer ? window._xzDismissTopLayer() : \'none\';", new com.yunke.yunxiaozhi.ui.H5Activity$$ExternalSyntheticLambda3(this));
            return;
        } else {
            return;
        }
    }

    private void performSwitchAccount()
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            com.yunke.yunxiaozhi.common.XzLog.i("H5", "H5 触发切换账号，无弹窗直跳切换企业页");
            this.startActivity(com.yunke.yunxiaozhi.ui.ChooseCompanyActivity.newSwitchIntent(this));
        }
        return;
    }

    private void reload()
    {
        if (com.yunke.yunxiaozhi.common.NetworkUtils.isAvailable(this)) {
            this.load();
            return;
        } else {
            com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
            return;
        }
    }

    private void resetH5ScrollPosition()
    {
        android.webkit.WebView v0 = this.webView;
        if (v0 != null) {
            v0.evaluateJavascript("(function() {  try {    if (window._xzResetScroll) { window._xzResetScroll(); }    else {      window.scrollTo(0, 0);      if (document.body) document.body.scrollTop = 0;      if (document.documentElement) document.documentElement.scrollTop = 0;    }    if (document.activeElement && (document.activeElement.tagName === \'INPUT\' || document.activeElement.tagName === \'TEXTAREA\')) {      document.activeElement.blur();    }  } catch(e) {}})();", 0);
        }
        return;
    }

    private int resolveTopInsetPx(androidx.core.view.WindowInsetsCompat p3)
    {
        int v3_5 = p3.getInsets((androidx.core.view.WindowInsetsCompat$Type.statusBars() | androidx.core.view.WindowInsetsCompat$Type.displayCutout()));
        if (v3_5.top <= 0) {
            if (!this.isInMultiWindowMode()) {
                return this.getStatusBarHeight();
            } else {
                return 0;
            }
        } else {
            return v3_5.top;
        }
    }

    private void setupImmersiveStatusBar()
    {
        androidx.core.view.WindowInsetsControllerCompat v0_0 = this.getWindow();
        v0_0.clearFlags(67108864);
        v0_0.addFlags(-2147483648);
        v0_0.setStatusBarColor(0);
        android.view.View v2 = v0_0.getDecorView();
        v2.setSystemUiVisibility(9472);
        androidx.core.view.WindowCompat.setDecorFitsSystemWindows(v0_0, 0);
        if (android.os.Build$VERSION.SDK_INT >= 28) {
            android.view.WindowManager$LayoutParams v1_1 = v0_0.getAttributes();
            v1_1.layoutInDisplayCutoutMode = 1;
            v0_0.setAttributes(v1_1);
        }
        androidx.core.view.WindowInsetsControllerCompat v0_1 = androidx.core.view.WindowCompat.getInsetsController(v0_0, v2);
        if (v0_1 != null) {
            v0_1.setAppearanceLightStatusBars(1);
        }
        return;
    }

    private void setupSoftInputListener()
    {
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(this.webParent, new com.yunke.yunxiaozhi.ui.H5Activity$$ExternalSyntheticLambda2(this));
        return;
    }

    private void setupWebView()
    {
        com.just.agentweb.JsInterfaceHolder v0_7 = com.just.agentweb.AgentWeb.with(this).setAgentWebParent(this.agentWebHost, new android.widget.LinearLayout$LayoutParams(-1, -1)).closeIndicator().setWebViewClient(new com.yunke.yunxiaozhi.ui.H5Activity$MyWebViewClient(this, 0)).setWebChromeClient(new com.yunke.yunxiaozhi.ui.H5Activity$MyWebChromeClient(this, 0)).setMainFrameErrorView(com.yunke.yunxiaozhi.R$layout.agentweb_error_page, -1).setSecurityType(com.just.agentweb.AgentWeb$SecurityType.STRICT_CHECK).interceptUnkownUrl().createAgentWeb().get();
        this.agentWeb = v0_7;
        com.just.agentweb.JsInterfaceHolder v0_9 = v0_7.getWebCreator().getWebView();
        this.webView = v0_9;
        v0_9.setOverScrollMode(2);
        com.just.agentweb.JsInterfaceHolder v0_11 = this.webView.getSettings();
        v0_11.setJavaScriptEnabled(1);
        v0_11.setDomStorageEnabled(1);
        v0_11.setUseWideViewPort(1);
        v0_11.setLoadWithOverviewMode(1);
        v0_11.setSupportZoom(0);
        v0_11.setMediaPlaybackRequiresUserGesture(0);
        v0_11.setMixedContentMode(2);
        this.webSocketBridge = new com.yunke.yunxiaozhi.bridge.NativeWebSocketBridge(this.webView);
        this.agentWeb.getJsInterfaceHolder().addJavaObject("androidJs", new com.yunke.yunxiaozhi.ui.H5Activity$JsBridge(this, 0));
        this.agentWeb.getJsInterfaceHolder().addJavaObject("androidVoice", new com.yunke.yunxiaozhi.ui.H5Activity$VoiceBridge(this, 0));
        this.agentWeb.getJsInterfaceHolder().addJavaObject("nativeWebSocketBridge", this.webSocketBridge);
        this.agentWeb.getJsInterfaceHolder().addJavaObject("androidXzGesture", new com.yunke.yunxiaozhi.ui.H5Activity$XzGestureBridge(this, 0));
        return;
    }

    private void showErrorPage()
    {
        this.webView.setVisibility(8);
        this.errorPage.setVisibility(0);
        this.progressBar.setVisibility(8);
        return;
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent p2)
    {
        if (!this.handleH5Gestures(p2)) {
            return super.dispatchTouchEvent(p2);
        } else {
            return 1;
        }
    }

    synthetic void lambda$enqueueSaveImage$5$com-yunke-yunxiaozhi-ui-H5Activity(android.content.Context p3, String p4)
    {
        int v4_2;
        if (com.yunke.yunxiaozhi.common.AlbumImageSaver.saveDataUrlToAlbum(p3, p4) == null) {
            v4_2 = com.yunke.yunxiaozhi.R$string.h5_save_image_failed;
        } else {
            v4_2 = com.yunke.yunxiaozhi.R$string.h5_save_image_success;
        }
        this.mainHandler.post(new com.yunke.yunxiaozhi.ui.H5Activity$$ExternalSyntheticLambda4(p3, v4_2));
        return;
    }

    synthetic void lambda$handleSaveImageRequest$3$com-yunke-yunxiaozhi-ui-H5Activity(String p2)
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            this.pendingSaveImageDataUrl = p2;
            androidx.core.app.ActivityCompat.requestPermissions(this, new String[] {"android.permission.WRITE_EXTERNAL_STORAGE"}), 1002);
        }
        return;
    }

    synthetic void lambda$onBackPressed$6$com-yunke-yunxiaozhi-ui-H5Activity(String p3)
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            if ((!p3) || (!p3.contains("closed:"))) {
                boolean v3_1 = this.agentWeb;
                if ((!v3_1) || (!v3_1.back())) {
                    this.handleRootBackPress();
                } else {
                    return;
                }
            } else {
                com.yunke.yunxiaozhi.common.XzLog.i("H5", new StringBuilder("返回键已关闭 H5 浮层: ").append(p3).toString());
                return;
            }
        }
        return;
    }

    synthetic void lambda$onCreate$0$com-yunke-yunxiaozhi-ui-H5Activity(android.view.View p1)
    {
        this.reload();
        return;
    }

    synthetic void lambda$performGestureBack$7$com-yunke-yunxiaozhi-ui-H5Activity(String p3)
    {
        if ((!this.isFinishing()) && (!this.isDestroyed())) {
            if ((p3 == null) || (!p3.contains("closed:"))) {
                String v3_1 = this.agentWeb;
                if (v3_1 != null) {
                    v3_1.back();
                }
            } else {
                com.yunke.yunxiaozhi.common.XzLog.i("H5", new StringBuilder("手势右滑已返回上一层: ").append(p3).toString());
                return;
            }
        }
        return;
    }

    synthetic androidx.core.view.WindowInsetsCompat lambda$setupSoftInputListener$1$com-yunke-yunxiaozhi-ui-H5Activity(android.view.View p6, androidx.core.view.WindowInsetsCompat p7)
    {
        int v0_0 = this.resolveTopInsetPx(p7);
        if (v0_0 != this.statusBarInsetPx) {
            this.statusBarInsetPx = v0_0;
            this.adjustProgressBarMargin();
            this.adaptH5StatusBarInsets();
        }
        int v0_2;
        int v0_1 = p7.getInsets(androidx.core.view.WindowInsetsCompat$Type.ime());
        android.view.ViewGroup$MarginLayoutParams v1_1 = p7.getInsets(androidx.core.view.WindowInsetsCompat$Type.navigationBars());
        boolean v2 = this.isImeVisible;
        boolean v3_1 = p7.isVisible(androidx.core.view.WindowInsetsCompat$Type.ime());
        this.isImeVisible = v3_1;
        if (!v3_1) {
            v0_2 = v1_1.bottom;
        } else {
            v0_2 = Math.max(0, (v0_1.bottom - v1_1.bottom));
        }
        android.view.ViewGroup$MarginLayoutParams v1_6 = ((android.view.ViewGroup$MarginLayoutParams) p6.getLayoutParams());
        if ((v1_6 != null) && (v1_6.bottomMargin != v0_2)) {
            v1_6.bottomMargin = v0_2;
            p6.setLayoutParams(v1_6);
        }
        if ((v2) && (!v3_1)) {
            this.resetH5ScrollPosition();
        }
        return p7;
    }

    public void onBackPressed()
    {
        boolean v0_0 = this.errorPage;
        if ((!v0_0) || (v0_0.getVisibility() != 0)) {
            if ((this.webView != null) && (this.h5Ready)) {
                this.webView.evaluateJavascript("window._xzDismissTopLayer ? window._xzDismissTopLayer() : \'none\';", new com.yunke.yunxiaozhi.ui.H5Activity$$ExternalSyntheticLambda0(this));
                return;
            } else {
                boolean v0_1 = this.agentWeb;
                if ((!v0_1) || (!v0_1.back())) {
                    this.handleRootBackPress();
                }
                return;
            }
        } else {
            this.finish();
            return;
        }
    }

    protected void onCreate(android.os.Bundle p4)
    {
        int v1_4;
        super.onCreate(p4);
        this.setupImmersiveStatusBar();
        this.setContentView(com.yunke.yunxiaozhi.R$layout.activity_h5);
        this.touchSlop = android.view.ViewConfiguration.get(this).getScaledTouchSlop();
        this.webParent = ((android.view.ViewGroup) this.findViewById(com.yunke.yunxiaozhi.R$id.web_container));
        this.agentWebHost = ((android.view.ViewGroup) this.findViewById(com.yunke.yunxiaozhi.R$id.agentweb_host));
        this.progressBar = ((android.widget.ProgressBar) this.findViewById(com.yunke.yunxiaozhi.R$id.progress_bar));
        this.errorPage = this.findViewById(com.yunke.yunxiaozhi.R$id.error_page);
        this.edgeSwipeIndicator = ((com.yunke.yunxiaozhi.widget.EdgeSwipeIndicatorView) this.findViewById(com.yunke.yunxiaozhi.R$id.edge_swipe_indicator));
        this.statusBarInsetPx = this.getStatusBarHeight();
        this.adjustProgressBarMargin();
        this.setupSoftInputListener();
        this.voiceRecognizer = new com.yunke.yunxiaozhi.speech.XzVoiceRecognizer(this);
        this.findViewById(com.yunke.yunxiaozhi.R$id.btn_reload).setOnClickListener(new com.yunke.yunxiaozhi.ui.H5Activity$$ExternalSyntheticLambda1(this));
        String v4_20 = com.yunke.yunxiaozhi.data.AuthStore.getUserId(this);
        String v0_2 = com.yunke.yunxiaozhi.data.AuthStore.getToken(this);
        if ((this.getIntent() == null) || (android.text.TextUtils.isEmpty(this.getIntent().getStringExtra("extra_url")))) {
            v1_4 = 0;
        } else {
            v1_4 = 1;
        }
        if ((v1_4 != 0) || ((!android.text.TextUtils.isEmpty(v4_20)) && (!android.text.TextUtils.isEmpty(v0_2)))) {
            this.setupWebView();
            this.checkRecordAudioPermission();
            this.load();
            return;
        } else {
            com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.h5_token_missing));
            this.finish();
            return;
        }
    }

    public void onCustomerPicked(com.yunke.yunxiaozhi.model.Customer p2)
    {
        if (p2 != null) {
            if (!this.h5Ready) {
                this.pendingCustomer = p2;
                com.yunke.yunxiaozhi.common.XzLog.i("H5", "H5 未就绪，暂存所选客户待补投递");
                com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.h5_pending_customer));
            } else {
                this.deliverCustomer(p2);
            }
            return;
        } else {
            return;
        }
    }

    protected void onDestroy()
    {
        this.pendingSaveImageDataUrl = 0;
        this.imageSaveExecutor.shutdown();
        com.yunke.yunxiaozhi.speech.XzVoiceRecognizer v1_5 = this.webView;
        if (v1_5 != null) {
            v1_5.removeJavascriptInterface("androidJs");
            this.webView.removeJavascriptInterface("androidVoice");
            this.webView.removeJavascriptInterface("nativeWebSocketBridge");
            this.webView.removeJavascriptInterface("androidXzGesture");
        }
        com.yunke.yunxiaozhi.speech.XzVoiceRecognizer v1_2 = this.webSocketBridge;
        if (v1_2 != null) {
            v1_2.destroy();
            this.webSocketBridge = 0;
        }
        com.yunke.yunxiaozhi.speech.XzVoiceRecognizer v1_4 = this.voiceRecognizer;
        if (v1_4 != null) {
            v1_4.destroy();
            this.voiceRecognizer = 0;
        }
        com.just.agentweb.WebLifeCycle v0_1 = this.agentWeb;
        if (v0_1 != null) {
            v0_1.getWebLifeCycle().onDestroy();
        }
        super.onDestroy();
        return;
    }

    protected void onPause()
    {
        super.onPause();
        com.just.agentweb.WebLifeCycle v0_0 = this.agentWeb;
        if (v0_0 != null) {
            v0_0.getWebLifeCycle().onPause();
        }
        return;
    }

    public void onRequestPermissionsResult(int p1, String[] p2, int[] p3)
    {
        super.onRequestPermissionsResult(p1, p2, p3);
        if (p1 == 1002) {
            String v1_3 = this.pendingSaveImageDataUrl;
            this.pendingSaveImageDataUrl = 0;
            if ((p3.length <= 0) || (p3[0] != 0)) {
                com.yunke.yunxiaozhi.common.XzLog.toast(this, this.getString(com.yunke.yunxiaozhi.R$string.h5_save_image_permission_denied));
            } else {
                if (!android.text.TextUtils.isEmpty(v1_3)) {
                    this.enqueueSaveImage(v1_3);
                }
            }
        }
        return;
    }

    protected void onResume()
    {
        super.onResume();
        com.just.agentweb.WebLifeCycle v0_0 = this.agentWeb;
        if (v0_0 != null) {
            v0_0.getWebLifeCycle().onResume();
        }
        return;
    }

    public void openCustomerSelect()
    {
        if (!this.isFinishing()) {
            new com.yunke.yunxiaozhi.widget.CustomerSelectDialog(this, this).show();
            return;
        } else {
            return;
        }
    }
}
