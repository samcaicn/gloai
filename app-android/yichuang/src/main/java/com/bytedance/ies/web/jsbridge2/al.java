package com.bytedance.ies.web.jsbridge2;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: WebViewBridge.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class al extends b {
    static final /* synthetic */ boolean a = true;
    private String b;
    private WebView c;
    private boolean m;
    private boolean n;

    @Override // com.bytedance.ies.web.jsbridge2.b
    public Context getContext(l lVar) {
        if (lVar.f != null) {
            return lVar.f;
        }
        if (lVar.a != null) {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lVar.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override // com.bytedance.ies.web.jsbridge2.b
    public String b() {
        if (ZeusTransformUtils.instanceOf(this.c, u.class)) {
            String safeUrl = ((u) ZeusTransformUtils.preCheckCast(this.c, u.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSafeUrl();
            return TextUtils.isEmpty(safeUrl) ? this.c.getUrl() : safeUrl;
        }
        l.a(this.m, this.n, this.c);
        return this.c.getUrl();
    }

    @Override // com.bytedance.ies.web.jsbridge2.b
    public void a(l lVar) {
        this.m = lVar.g;
        this.n = lVar.t;
        this.c = lVar.a;
        this.b = lVar.d;
        if (Build.VERSION.SDK_INT < 17 || lVar.o) {
            return;
        }
        if (!a && this.c == null) {
            throw new AssertionError();
        }
        this.c.addJavascriptInterface(this, this.b);
    }

    @Override // com.bytedance.ies.web.jsbridge2.b
    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    @Override // com.bytedance.ies.web.jsbridge2.b
    public void c() {
        super.c();
        this.c.removeJavascriptInterface(this.b);
    }

    @Override // com.bytedance.ies.web.jsbridge2.b
    public void a(String str, x xVar) {
        if (xVar != null && !TextUtils.isEmpty(xVar.h)) {
            String str2 = xVar.h;
            a(str, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Base64.encodeToString(String.format("iframe[src=\"%s\"", str2).getBytes(), 2), str, Base64.encodeToString(str2.getBytes(), 2)));
            return;
        }
        super.a(str, xVar);
    }

    @Override // com.bytedance.ies.web.jsbridge2.b
    public void a(String str) {
        a(str, "javascript:" + this.b + "._handleMessageFromToutiao(" + str + ")");
    }

    private void a(String str, final String str2) {
        if (this.i || TextUtils.isEmpty(str2)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.ies.web.jsbridge2.al.1
            @Override // java.lang.Runnable
            public void run() {
                if (al.this.i) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 19) {
                    j.a("Invoking Jsb using evaluateJavascript: " + str2);
                    al.this.c.evaluateJavascript(str2, null);
                    return;
                }
                j.a("Invoking Jsb using loadUrl: " + str2);
                al.this.c.loadUrl(str2);
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            j.a("Received call on sub-thread, posting to main thread: " + str2);
            this.g.post(runnable);
            return;
        }
        runnable.run();
    }
}
