package com.alipay.sdk.widget;

import android.app.Activity;
import android.content.Intent;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.net.Uri;
import android.net.http.Headers;
import android.net.http.SslError;
import android.telephony.OplusTelephonyConstant;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ThreadedRenderer;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.webkit.JsPromptResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.alipay.sdk.widget.WebViewWindow;
import com.bytedance.geckox.net.Api;
import glide.c_.b.j.n;
import glide.c_.b.k.i;
import glide.c_.b.k.k;
import glide.c_.b.k.r;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class j extends g implements WebViewWindow.a, WebViewWindow.b, WebViewWindow.c {

    /* renamed from: b, reason: collision with root package name */
    public boolean f9338b;

    /* renamed from: c, reason: collision with root package name */
    public String f9339c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9340d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f9341e;

    /* renamed from: f, reason: collision with root package name */
    public WebViewWindow f9342f;

    /* renamed from: g, reason: collision with root package name */
    public r f9343g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public abstract class a implements Animation.AnimationListener {
        public a(j jVar) {
        }

        public /* synthetic */ a(j jVar, glide.c_.b.k.h hVar) {
            this(jVar);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public j(Activity activity) {
        super(activity);
        this.f9338b = true;
        this.f9339c = "GET";
        this.f9340d = false;
        this.f9342f = null;
        this.f9343g = new r();
        u();
    }

    @Override // com.alipay.sdk.widget.WebViewWindow.a
    public boolean a(WebViewWindow webViewWindow, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (str2.startsWith("<head>") && str2.contains("sdk_result_code:")) {
            this.f9335a.runOnUiThread(new glide.c_.b.k.h(this));
        }
        jsPromptResult.cancel();
        return true;
    }

    @Override // com.alipay.sdk.widget.WebViewWindow.b
    public boolean b(WebViewWindow webViewWindow, SslErrorHandler sslErrorHandler, SslError sslError) {
        glide.c_.b.a.k.a.c(OplusTelephonyConstant.APN_TYPE_NET, "SSLError", "2-" + ((Object) sslError));
        if (!this.f9341e) {
            this.f9335a.runOnUiThread(new k(this, sslErrorHandler));
            return true;
        }
        sslErrorHandler.proceed();
        this.f9341e = false;
        return true;
    }

    @Override // com.alipay.sdk.widget.WebViewWindow.b
    public boolean c(WebViewWindow webViewWindow, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.startsWith("alipayjsbridge://")) {
            r(str.substring(17));
            return true;
        }
        if (TextUtils.equals(str, "sdklite://h5quit")) {
            p(false);
            return true;
        }
        if (str.startsWith("http://") || str.startsWith(Api.SCHEMA_HTTPS)) {
            this.f9342f.f(str);
            return true;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            this.f9335a.startActivity(intent);
            return true;
        } catch (Throwable th) {
            glide.c_.b.a.k.a.f("biz", th);
            return true;
        }
    }

    @Override // com.alipay.sdk.widget.WebViewWindow.c
    public void d(WebViewWindow webViewWindow) {
        webViewWindow.getWebView().reload();
        webViewWindow.getRefreshButton().setVisibility(4);
    }

    @Override // com.alipay.sdk.widget.WebViewWindow.a
    public void e(WebViewWindow webViewWindow, String str) {
        if (str.startsWith("http") || webViewWindow.getUrl().endsWith(str)) {
            return;
        }
        this.f9342f.getTitle().lambda$setTextAsync$0(str);
    }

    @Override // com.alipay.sdk.widget.WebViewWindow.b
    public boolean f(WebViewWindow webViewWindow, int i2, String str, String str2) {
        glide.c_.b.a.k.a.c(OplusTelephonyConstant.APN_TYPE_NET, "SSLError", "onReceivedError:" + str2);
        webViewWindow.getRefreshButton().setVisibility(0);
        return false;
    }

    @Override // com.alipay.sdk.widget.WebViewWindow.b
    public boolean g(WebViewWindow webViewWindow, String str) {
        webViewWindow.f("javascript:window.prompt('<head>'+document.getElementsByTagName('html')[0].innerHTML+'</head>');(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener('h5PageFinished');");
        webViewWindow.getRefreshButton().setVisibility(0);
        return true;
    }

    @Override // com.alipay.sdk.widget.WebViewWindow.c
    public void h(WebViewWindow webViewWindow) {
        v();
    }

    @Override // com.alipay.sdk.widget.g
    public void i() {
        this.f9342f.c();
        this.f9343g.d();
    }

    @Override // com.alipay.sdk.widget.g
    public void j(String str) {
        if ("POST".equals(this.f9339c)) {
            this.f9342f.g(str, null);
        } else {
            this.f9342f.f(str);
        }
    }

    @Override // com.alipay.sdk.widget.g
    public boolean l() {
        if (this.f9340d) {
            return true;
        }
        v();
        return true;
    }

    public final void n(String str, String str2, String str3) {
        JSONObject z = n.z(str3);
        if ("title".equals(str) && z.has("title")) {
            this.f9342f.getTitle().lambda$setTextAsync$0(z.optString("title", ""));
            return;
        }
        if (Headers.REFRESH.equals(str)) {
            this.f9342f.getWebView().reload();
            return;
        }
        if (NavigationBarInflaterView.BACK.equals(str)) {
            w();
            return;
        }
        if ("exit".equals(str)) {
            glide.c_.b.a.j.c(z.optString("result", null));
            p(z.optBoolean("success", false));
            return;
        }
        if ("backButton".equals(str)) {
            this.f9342f.getBackButton().setVisibility(z.optBoolean(ThreadedRenderer.OVERDRAW_PROPERTY_SHOW, true) ? 0 : 4);
            return;
        }
        if ("refreshButton".equals(str)) {
            this.f9342f.getRefreshButton().setVisibility(z.optBoolean(ThreadedRenderer.OVERDRAW_PROPERTY_SHOW, true) ? 0 : 4);
        } else {
            if (!"pushWindow".equals(str) || z.optString("url", null) == null) {
                return;
            }
            t(z.optString("url"), z.optString("title", ""));
        }
    }

    public void o(String str, String str2, boolean z) {
        this.f9339c = str2;
        this.f9342f.getTitle().lambda$setTextAsync$0(str);
        this.f9338b = z;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f9340d) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void p(boolean z) {
        glide.c_.b.a.j.d(z);
        this.f9335a.finish();
    }

    public final void r(String str) {
        Map<String, String> w = n.w(str);
        if (str.startsWith("callNativeFunc")) {
            n(w.get("func"), w.get("cbId"), w.get("data"));
            return;
        }
        if (str.startsWith("onBack")) {
            w();
            return;
        }
        if (str.startsWith("setTitle") && w.containsKey("title")) {
            this.f9342f.getTitle().lambda$setTextAsync$0(w.get("title"));
            return;
        }
        if (str.startsWith("onRefresh")) {
            this.f9342f.getWebView().reload();
            return;
        }
        if (str.startsWith("showBackButton") && w.containsKey("bshow")) {
            this.f9342f.getBackButton().setVisibility(TextUtils.equals("true", w.get("bshow")) ? 0 : 4);
        } else if (str.startsWith("onExit")) {
            glide.c_.b.a.j.c(w.get("result"));
            p(TextUtils.equals("true", w.get("bsucc")));
        } else if (str.startsWith("onLoadJs")) {
            this.f9342f.f("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n");
        }
    }

    public final boolean t(String str, String str2) {
        WebViewWindow webViewWindow = this.f9342f;
        try {
            WebViewWindow webViewWindow2 = new WebViewWindow(this.f9335a);
            this.f9342f = webViewWindow2;
            webViewWindow2.setChromeProxy(this);
            this.f9342f.setWebClientProxy(this);
            this.f9342f.setWebEventProxy(this);
            if (!TextUtils.isEmpty(str2)) {
                this.f9342f.getTitle().lambda$setTextAsync$0(str2);
            }
            this.f9340d = true;
            this.f9343g.b(webViewWindow);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new glide.c_.b.k.j(this, webViewWindow, str));
            this.f9342f.setAnimation(translateAnimation);
            addView(this.f9342f);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final boolean u() {
        try {
            WebViewWindow webViewWindow = new WebViewWindow(this.f9335a);
            this.f9342f = webViewWindow;
            webViewWindow.setChromeProxy(this);
            this.f9342f.setWebClientProxy(this);
            this.f9342f.setWebEventProxy(this);
            addView(this.f9342f);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void v() {
        if (this.f9338b) {
            this.f9335a.finish();
        } else {
            this.f9342f.f("javascript:window.AlipayJSBridge.callListener('h5BackAction');");
        }
    }

    public final void w() {
        WebView webView = this.f9342f.getWebView();
        if (webView.canGoBack()) {
            webView.goBack();
            return;
        }
        r rVar = this.f9343g;
        if (rVar == null || rVar.c()) {
            p(false);
        } else {
            x();
        }
    }

    public final boolean x() {
        if (this.f9343g.c()) {
            this.f9335a.finish();
        } else {
            this.f9340d = true;
            WebViewWindow webViewWindow = this.f9342f;
            this.f9342f = this.f9343g.a();
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new i(this, webViewWindow));
            webViewWindow.setAnimation(translateAnimation);
            removeView(webViewWindow);
            addView(this.f9342f);
        }
        return true;
    }
}
