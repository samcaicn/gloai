package com.bytedance.android.monitor.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.entity.c;
import com.bytedance.android.monitor.webview.c;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TTLiveWebViewMonitorHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i implements c, e {
    private static c a = null;
    private static e b = null;
    private static String c = "ttlive_web_view_tag";
    private static String d = "ttlive_web_view_last_url_tag";
    private static String e = "ttlive_web_view_auto_report_tag";
    private static Map<String, String> i = new HashMap();
    private com.bytedance.android.monitor.webview.d.a m;
    private Map<String, c.a> f = new HashMap();
    private Map<String, c.a> g = new HashMap();
    private Set<String> h = new HashSet();
    private b j = new b(null);
    private com.bytedance.android.monitor.webview.a.a k = new com.bytedance.android.monitor.webview.a.a();
    private boolean l = false;
    private boolean n = true;
    private boolean o = false;
    private Handler p = new Handler(Looper.getMainLooper());

    @Override // com.bytedance.android.monitor.webview.b.c
    public void a(WebView webView, String str, boolean z) {
    }

    @Override // com.bytedance.android.monitor.webview.b.c
    public void b(WebView webView, String str, boolean z) {
    }

    static {
        i iVar = new i();
        a = iVar;
        b = iVar;
    }

    private i() {
        e();
    }

    private void e() {
        try {
            Class forName = ZeusTransformUtils.forName("com.bytedance.lynx.webview.TTWebSdk", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Class<?> forName2 = ZeusTransformUtils.forName("com.bytedance.lynx.webview.monitors.IWebViewDelegate", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Class<?> forName3 = ZeusTransformUtils.forName("com.bytedance.lynx.webview.monitors.IWebViewClientDelegate", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Class<?> forName4 = ZeusTransformUtils.forName("com.bytedance.lynx.webview.monitors.IWebChromeClientDelegate", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            forName.getDeclaredMethod("registerGlobalWebViewDelegate", forName2).invoke(null, new l().a());
            forName.getDeclaredMethod("registerGlobalWebViewClientDelegate", forName3).invoke(null, new k().a());
            forName.getDeclaredMethod("registerGlobalWebChromeClientDelegate", forName4).invoke(null, new j().a());
            this.l = true;
        } catch (Exception e2) {
            this.l = false;
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    private com.bytedance.android.monitor.i.d f() {
        return HybridMonitor.getInstance().getSettingManager().b();
    }

    public static c a() {
        return a;
    }

    /* compiled from: TTLiveWebViewMonitorHelper.java */
    /* renamed from: com.bytedance.android.monitor.webview.i$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ i a;

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.m != null) {
                this.a.m.a();
            }
        }
    }

    private boolean g() {
        return this.n && f().a;
    }

    public boolean b() {
        return this.o && this.l;
    }

    public static e c() {
        return b;
    }

    @Override // com.bytedance.android.monitor.webview.b.i
    public void a(WebView webView, com.bytedance.android.monitor.entity.d dVar) {
        c.a C;
        d dVar2;
        try {
            if (g() && webView != null && g(webView) && y(webView) && (C = C(webView)) != null && a(C.o) && f().c && (dVar2 = C.b) != null) {
                dVar2.a(webView, dVar);
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.b.i
    public void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (b()) {
            return;
        }
        b(webView, webResourceRequest2, webResourceError);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        c.a C;
        d dVar;
        WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (g() && webView != null && webResourceRequest2 != null && webResourceError != null && Build.VERSION.SDK_INT >= 23 && g(webView) && y(webView) && (C = C(webView)) != null && a(C.m) && (dVar = C.b) != null) {
                dVar.a(webView, webResourceRequest2.getUrl().toString(), webResourceRequest2.isForMainFrame(), webResourceError.getErrorCode(), webResourceError.getDescription().toString(), 0);
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.b.i
    public void a(WebView webView, int i2, String str, String str2) {
        if (b()) {
            return;
        }
        b(webView, i2, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(WebView webView, int i2, String str, String str2) {
        c.a C;
        d dVar;
        try {
            if (g() && webView != null && str != null && str2 != null && Build.VERSION.SDK_INT < 23 && g(webView) && y(webView) && (C = C(webView)) != null && a(C.m) && (dVar = C.b) != null) {
                dVar.a(webView, str2, true, i2, str, 0);
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    private boolean a(boolean z) {
        return HybridMonitor.isDebuggable() || z;
    }

    @Override // com.bytedance.android.monitor.webview.b.i
    public void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (b()) {
            return;
        }
        b(webView, webResourceRequest2, webResourceResponse);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        c.a C;
        d dVar;
        WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (g() && webView != null && webResourceRequest2 != null && webResourceResponse != null && Build.VERSION.SDK_INT >= 21 && g(webView) && y(webView) && (C = C(webView)) != null && a(C.m) && (dVar = C.b) != null) {
                dVar.a(webView, webResourceRequest2.getUrl().toString(), webResourceRequest2.isForMainFrame(), 0, webResourceResponse.getReasonPhrase(), webResourceResponse.getStatusCode());
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.b.i
    public void j(WebView webView) {
        if (b()) {
            return;
        }
        k(webView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(WebView webView) {
        d dVar;
        try {
            if (g() && webView != null) {
                if (g(webView)) {
                    c.a C = C(webView);
                    if (C == null || (dVar = C.b) == null) {
                    } else {
                        dVar.b(webView);
                    }
                } else {
                    f a2 = f.a();
                    if (a2 != null) {
                        a2.b(webView);
                    }
                }
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    private boolean y(WebView webView) {
        d dVar;
        c.a C = C(webView);
        if (C == null || (dVar = C.b) == null) {
            return false;
        }
        return dVar.g(webView);
    }

    @Override // com.bytedance.android.monitor.webview.b.i
    public void l(WebView webView) {
        if (b()) {
            return;
        }
        m(webView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(WebView webView) {
        try {
            if (g() && g(webView)) {
                a(webView, false, 100L);
                a(webView, x(webView));
                A(webView);
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.b.i
    public void n(WebView webView) {
        if (b()) {
            return;
        }
        o(webView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(WebView webView) {
        try {
            if (g() && g(webView)) {
                n(webView, d);
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.b.i
    public void p(WebView webView) {
        if (b()) {
            return;
        }
        q(webView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(WebView webView) {
        try {
            if (g() && g(webView)) {
                a(webView, false, 30L);
                a(webView, x(webView));
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(WebView webView, boolean z, long j) throws InterruptedException {
        c.a C = C(webView);
        if (C != null && g(webView) && a(C.p)) {
            String format = String.format(" javascript: (function () {\n    var target = {}\n    if (typeof SlardarHybrid !== 'undefined' && typeof jsIESLiveTimingMonitor !== 'undefined'){\n    var performacess = SlardarHybrid('getLatestPerformance');\n    var resourcess = SlardarHybrid('getLatestResource');\n    target.performance = performacess;\n    target.resource = resourcess;\n    target.needReport = %s;\n    jsIESLiveTimingMonitor.reportPageLatestData(target);}\n })()", z ? "true" : "false");
            if (webView == null || Build.VERSION.SDK_INT < 19) {
                return;
            }
            webView.evaluateJavascript(format, null);
        }
    }

    public void a(c.a aVar) {
        try {
            c.a c2 = c(aVar);
            String[] strArr = c2.f;
            if (strArr != null && strArr.length != 0) {
                for (String str : strArr) {
                    this.g.put(str, c2);
                }
            }
            String[] strArr2 = c2.e;
            if (strArr2 != null && strArr2.length != 0) {
                for (String str2 : strArr2) {
                    this.f.put(str2, c2);
                }
            }
            this.h.clear();
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    private c.a c(c.a aVar) {
        c.a aVar2 = new c.a();
        aVar.b(aVar.z);
        aVar2.b = aVar.b != null ? aVar.b : f.a();
        aVar2.g = aVar.g != null ? aVar.g : "WebViewMonitor";
        aVar2.a = aVar.a;
        aVar2.i = aVar.i;
        aVar2.h = aVar.h;
        aVar2.k = aVar.k;
        aVar2.r = aVar.r;
        aVar2.s = aVar.s;
        aVar2.t = aVar.t;
        aVar2.w = h();
        aVar2.q = aVar.q;
        aVar2.u = aVar.u;
        aVar2.f = aVar.f;
        aVar2.e = aVar.e;
        aVar2.c = aVar.c;
        aVar2.d = aVar.d;
        aVar2.z = aVar.z;
        aVar2.v = TextUtils.isEmpty(aVar.v) ? g.b() : aVar.v;
        aVar2.x = aVar.x;
        aVar2.l = aVar.l;
        aVar2.m = aVar.m;
        aVar2.o = aVar.o;
        aVar2.n = aVar.n;
        aVar2.p = aVar.p;
        if (!TextUtils.isEmpty(aVar.j)) {
            JSONObject a2 = com.bytedance.android.monitor.util.e.a(aVar.j);
            aVar2.e = com.bytedance.android.monitor.util.e.e(a2, "webview_classes") == null ? aVar2.e : c(aVar.j);
            aVar2.q = com.bytedance.android.monitor.util.e.e(a2, "webview_is_need_monitor") == null ? aVar2.q : b(aVar.j);
            aVar2.v = TextUtils.isEmpty(aVar.j) ? aVar2.v : new g(aVar.j).a();
            aVar2.l = com.bytedance.android.monitor.util.e.e(a2, "webview_is_open_blankdetect") == null ? aVar2.l : com.bytedance.android.monitor.util.e.a(a2, "webview_is_open_blankdetect", (Boolean) false);
            aVar2.n = com.bytedance.android.monitor.util.e.e(a2, "webview_is_open_jsb") == null ? aVar2.n : com.bytedance.android.monitor.util.e.a(a2, "webview_is_open_jsb", (Boolean) false);
            aVar2.o = com.bytedance.android.monitor.util.e.e(a2, "webview_is_open_fetch") == null ? aVar2.o : com.bytedance.android.monitor.util.e.a(a2, "webview_is_open_fetch", (Boolean) false);
            aVar2.u = com.bytedance.android.monitor.util.e.e(a2, "webview_is_inject_js") == null ? aVar2.u : com.bytedance.android.monitor.util.e.a(a2, "webview_is_inject_js", (Boolean) false);
            aVar2.p = com.bytedance.android.monitor.util.e.e(a2, "webview_is_update_page_data") == null ? aVar2.p : com.bytedance.android.monitor.util.e.a(a2, "webview_is_update_page_data", (Boolean) false);
        }
        return aVar2;
    }

    private String h() {
        if (this.m == null) {
            return null;
        }
        try {
            File file = new File(this.m.b() + "/slardar.js");
            if (file.exists()) {
                return file.getAbsolutePath();
            }
            return null;
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
            return null;
        }
    }

    @Override // com.bytedance.android.monitor.webview.b.c
    public void b(c.a aVar) {
        try {
            a(aVar);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.b.d
    public c.a d() {
        return new c.a();
    }

    @Override // com.bytedance.android.monitor.webview.b.i
    public void a(WebView webView, String str, Bitmap bitmap) {
        try {
            b(webView, str);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    public void b(WebView webView, String str) {
        if (b()) {
            return;
        }
        c(webView, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(WebView webView, String str) {
        try {
            if (!g()) {
                this.k.a(str);
            } else {
                j(webView, str);
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.b.i
    public void d(WebView webView, String str) {
        if (b()) {
            return;
        }
        e(webView, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(WebView webView, String str) {
        try {
            if (!g()) {
                this.k.a(webView, str);
            } else if (g(webView)) {
                l(webView, str);
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.b.i
    public void a(WebView webView, int i2) {
        if (b()) {
            return;
        }
        b(webView, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(WebView webView, int i2) {
        try {
            if (g()) {
                d(webView, i2);
                c(webView, i2);
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.b.i
    public void r(WebView webView) {
        if (b()) {
            return;
        }
        s(webView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(WebView webView) {
        try {
            if (g() && g(webView)) {
                c(webView);
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    private void c(WebView webView, int i2) {
        c.a C;
        d dVar;
        if (webView == null) {
            return;
        }
        try {
            if (!g(webView) || !y(webView) || (C = C(webView)) == null || (dVar = C.b) == null) {
                return;
            }
            dVar.a(webView, i2);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.b.i
    public void f(WebView webView, String str) {
        if (b()) {
            return;
        }
        g(webView, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(WebView webView, String str) {
        d dVar;
        try {
            if (g() && g(webView) && !str.contains("javascript:")) {
                n(webView, d);
                com.bytedance.android.monitor.h.b.a("TTLiveWebViewMonitorHelper", "onLoadUrl : " + str);
                if (h(webView, str)) {
                    a(webView, false, 30L);
                    a(webView, C(webView).d);
                }
                E(webView);
                c.a C = C(webView);
                if (C == null || (dVar = C.b) == null) {
                    return;
                }
                dVar.a(webView, str);
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.b.g
    public void a(WebView webView, String str, String str2, String str3, String str4, String str5, String str6) {
        a(webView, str, str2, com.bytedance.android.monitor.util.e.a(str3), com.bytedance.android.monitor.util.e.a(str4), com.bytedance.android.monitor.util.e.a(str5), (JSONObject) null, true);
    }

    public void a(WebView webView, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, boolean z) {
        b(webView, str, str2, jSONObject, jSONObject2, jSONObject3, jSONObject4, z);
    }

    private void b(WebView webView, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, boolean z) {
        String str3;
        JSONObject jSONObject5;
        String str4;
        try {
            if (webView != null) {
                com.bytedance.android.monitor.webview.b.b t = t(webView);
                if (t != null) {
                    JSONObject jSONObject6 = jSONObject4 == null ? new JSONObject() : jSONObject4;
                    com.bytedance.android.monitor.util.e.a(jSONObject6, "virtual_aid", t.a());
                    String b2 = t.b();
                    if (TextUtils.isEmpty(str)) {
                        jSONObject5 = jSONObject6;
                        str3 = t.c();
                    } else {
                        str3 = str;
                        jSONObject5 = jSONObject6;
                    }
                    str4 = b2;
                } else {
                    str3 = str;
                    jSONObject5 = jSONObject4;
                    str4 = "";
                }
                c.a C = C(webView);
                a(C != null ? C.i : null, str4, str3, str2, jSONObject, jSONObject2, jSONObject3, jSONObject5, z);
                return;
            }
            a("", str, str2, jSONObject, jSONObject2, jSONObject3, jSONObject4, z);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    public void a(String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, boolean z) {
        a(null, str, str2, str3, jSONObject, jSONObject2, jSONObject3, jSONObject4, z);
    }

    private void a(com.bytedance.android.monitor.webview.a aVar, String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, boolean z) {
        com.bytedance.android.monitor.webview.a aVar2 = (com.bytedance.android.monitor.webview.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.monitor.webview.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jSONObject4 == null) {
            jSONObject4 = new JSONObject();
        }
        com.bytedance.android.monitor.util.e.a(jSONObject4, "platform", 0);
        HybridMonitor.getInstance().customReport(new c.a(str3).b(str).a(str2).a(jSONObject).b(jSONObject2).c(jSONObject3).e(jSONObject4).a(z).a(aVar2).a());
    }

    @Override // com.bytedance.android.monitor.webview.b.g
    public void a(WebView webView, com.bytedance.android.monitor.entity.c cVar) {
        com.bytedance.android.monitor.webview.b.b t;
        if (webView != null && (t = t(webView)) != null) {
            if (TextUtils.isEmpty(cVar.b())) {
                cVar.b(t.b());
            }
            if (TextUtils.isEmpty(cVar.a())) {
                cVar.a(t.c());
            }
            if (TextUtils.isEmpty(cVar.i())) {
                cVar.c(t.a());
            }
            c.a C = C(webView);
            if (C != null && C.i != null) {
                cVar.a(C.i);
            }
        }
        com.bytedance.android.monitor.util.e.a(cVar.h(), "platform", 0);
        HybridMonitor.getInstance().customReport(cVar);
    }

    public com.bytedance.android.monitor.webview.b.b t(WebView webView) {
        c.a C;
        d dVar;
        try {
            if (g() && g(webView) && (C = C(webView)) != null && (dVar = C.b) != null) {
                return dVar.j(webView);
            }
            return null;
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
        return null;
    }

    public String u(WebView webView) {
        if (webView == null) {
            return "";
        }
        return webView.hashCode() + "";
    }

    @Override // com.bytedance.android.monitor.webview.b.h
    public void b(WebView webView, long j) {
        if (j <= 0 || webView == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        Uri parse = Uri.parse(webView.getUrl());
        com.bytedance.android.monitor.util.e.a(jSONObject, "url", parse.toString());
        com.bytedance.android.monitor.util.e.a(jSONObject, "host", parse.getHost());
        com.bytedance.android.monitor.util.e.a(jSONObject, "path", parse.getPath());
        com.bytedance.android.monitor.util.e.a(jSONObject, "hybrid_monitor_switch", (g() && g(webView)) ? "true" : "false");
        com.bytedance.android.monitor.util.e.a(jSONObject, "js_inject_switch", (g() && B(webView)) ? "true" : "false");
        com.bytedance.android.monitor.util.e.a(jSONObject, "container_type", HotsoonAd.AdType.TYPE_WEB);
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.android.monitor.util.e.a(jSONObject2, "web_page_cost", j);
        a(webView, webView.getUrl(), "performance_test", jSONObject.toString(), jSONObject2.toString(), null, Room.USER_FROM_TIMELINE);
    }

    @Override // com.bytedance.android.monitor.webview.b.e
    public boolean v(WebView webView) {
        try {
            return ((Boolean) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.bytedance.lynx.webview.TTWebSdk", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDeclaredMethod("isTTWebView", WebView.class).invoke(null, webView), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
            return false;
        }
    }

    /* compiled from: TTLiveWebViewMonitorHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class a implements Runnable {
        private WebView b;

        /* synthetic */ a(i iVar, WebView webView, AnonymousClass1 anonymousClass1) {
            this(webView);
        }

        private a(WebView webView) {
            this.b = webView;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.b(this.b);
        }
    }

    @Override // com.bytedance.android.monitor.webview.c
    public void b(WebView webView) {
        try {
            if (z(webView)) {
                return;
            }
            D(webView);
            a(webView, x(webView));
            i(webView, "loc_after_detach");
            n(webView, d);
            n(webView, e);
            n(webView, c);
            I(webView);
            G(webView);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    private boolean z(WebView webView) {
        c.a C;
        d dVar;
        if (webView == null) {
            return false;
        }
        try {
            if (!g(webView) || (C = C(webView)) == null || (dVar = C.b) == null) {
                return false;
            }
            return dVar.a(webView);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
            return false;
        }
    }

    private boolean h(WebView webView, String str) {
        c.a C;
        d dVar;
        if ((!TextUtils.isEmpty(str) && !"about:blank".equals(str)) || (C = C(webView)) == null || (dVar = C.b) == null) {
            return false;
        }
        String h = dVar.h(webView);
        return (TextUtils.isEmpty(h) || h.equals("about:blank")) ? false : true;
    }

    private void a(WebView webView, com.bytedance.android.monitor.webview.b.f fVar) {
        c.a C;
        d dVar;
        com.bytedance.android.monitor.webview.b.f fVar2 = (com.bytedance.android.monitor.webview.b.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.monitor.webview.b.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (webView != null) {
            try {
                if (webView.getUrl() == null || webView.getUrl().equals("about:blank") || !g(webView) || (C = C(webView)) == null || !a(C.l) || !f().b || (dVar = C.b) == null || w(webView)) {
                    return;
                }
                dVar.a(webView, com.bytedance.e.b.a.a(webView), fVar2);
            } catch (Exception e2) {
                com.bytedance.android.monitor.util.c.a(e2);
            }
        }
    }

    private void A(WebView webView) {
        d dVar;
        try {
            c.a C = C(webView);
            if (C == null || (dVar = C.b) == null) {
                return;
            }
            dVar.e(webView);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.c
    public void a(final WebView webView) {
        AnonymousClass1 anonymousClass1 = null;
        try {
            if (webView == null) {
                b((WebView) null);
            } else {
                a aVar = new a(this, webView, anonymousClass1);
                if (w(webView)) {
                    this.p.post(aVar);
                } else {
                    this.p.post(new Runnable() { // from class: com.bytedance.android.monitor.webview.i.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                i.this.a(webView, true, 30L);
                            } catch (Exception unused) {
                            }
                        }
                    });
                    this.p.postDelayed(aVar, 500L);
                }
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.e
    public void c(WebView webView) {
        d dVar;
        try {
            c.a C = C(webView);
            if (C == null || (dVar = C.b) == null) {
                return;
            }
            dVar.c(webView);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.e
    public void d(WebView webView) {
        d dVar;
        try {
            c.a C = C(webView);
            if (C == null || (dVar = C.b) == null) {
                return;
            }
            dVar.d(webView);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.e
    public String e(WebView webView) {
        c.a C = C(webView);
        return C != null ? C.z : "";
    }

    @Override // com.bytedance.android.monitor.webview.e
    public String f(WebView webView) {
        c.a C = C(webView);
        return C != null ? C.a : "";
    }

    @Override // com.bytedance.android.monitor.webview.e
    public boolean g(WebView webView) {
        try {
            c.a C = C(webView);
            if (C == null) {
                return false;
            }
            return C.q;
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
            return false;
        }
    }

    private boolean B(WebView webView) {
        try {
            c.a C = C(webView);
            if (C == null) {
                return false;
            }
            return C.u;
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
            return false;
        }
    }

    public boolean w(WebView webView) {
        d dVar;
        c.a C = C(webView);
        if (C == null || (dVar = C.b) == null) {
            return false;
        }
        return dVar.f(webView);
    }

    @Override // com.bytedance.android.monitor.webview.e
    public void a(WebView webView, String str, String str2, String str3) {
        d dVar;
        try {
            c.a C = C(webView);
            if (C == null || (dVar = C.b) == null) {
                return;
            }
            dVar.a(webView, str, str2, str3);
            i(webView, "loc_after_tti");
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.e
    public void a(WebView webView, String str, String str2) {
        d dVar;
        try {
            c.a C = C(webView);
            if (C == null || (dVar = C.b) == null) {
                return;
            }
            dVar.a(webView, str, str2);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.e
    public void a(WebView webView, String str) {
        d dVar;
        try {
            c.a C = C(webView);
            if (C == null || (dVar = C.b) == null) {
                return;
            }
            dVar.d(webView, str);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.e
    public void a(WebView webView, long j) {
        d dVar;
        try {
            c.a C = C(webView);
            if (C == null || (dVar = C.b) == null) {
                return;
            }
            dVar.a(webView, j);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    @Override // com.bytedance.android.monitor.webview.e
    public boolean h(WebView webView) {
        try {
            c.a C = C(webView);
            if (C != null) {
                return C.r;
            }
            return false;
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
            return false;
        }
    }

    @Override // com.bytedance.android.monitor.webview.e
    public com.bytedance.android.monitor.b.e i(WebView webView) {
        try {
            c.a C = C(webView);
            if (C == null) {
                return null;
            }
            return C.h;
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
            return null;
        }
    }

    public com.bytedance.android.monitor.webview.b.f x(WebView webView) {
        try {
            c.a C = C(webView);
            if (C == null) {
                return null;
            }
            return C.d;
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
            return null;
        }
    }

    private boolean a(String str, String str2) {
        Class<?> a2 = a(str);
        Class<?> a3 = a(str2);
        if (a2 == null || a3 == null) {
            return false;
        }
        return a3.isAssignableFrom(a2);
    }

    private Class<?> a(String str) {
        try {
            return ZeusTransformUtils.forName(str, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Throwable th) {
            com.bytedance.android.monitor.util.c.a(th);
            return null;
        }
    }

    private boolean b(String str) {
        return com.bytedance.android.monitor.util.e.a(com.bytedance.android.monitor.util.e.a(str), "webview_is_need_monitor", (Boolean) false);
    }

    private String[] c(String str) {
        JSONArray d2;
        String[] strArr = new String[0];
        if (TextUtils.isEmpty(str) || (d2 = com.bytedance.android.monitor.util.e.d(com.bytedance.android.monitor.util.e.a(str), "webview_classes")) == null) {
            return strArr;
        }
        String[] strArr2 = new String[d2.length()];
        for (int i2 = 0; i2 < d2.length(); i2++) {
            try {
                strArr2[i2] = d2.getString(i2);
            } catch (JSONException unused) {
            }
        }
        return strArr2;
    }

    private c.a C(WebView webView) {
        c.a aVar;
        if (webView == null) {
            return null;
        }
        c.a aVar2 = (c.a) ZeusTransformUtils.preCheckCast(this.g.get(u(webView)), c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 != null) {
            return aVar2;
        }
        String name = webView.getClass().getName();
        c.a aVar3 = (c.a) ZeusTransformUtils.preCheckCast(this.f.get(name), c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar3 != null) {
            return aVar3;
        }
        if (this.h.contains(name)) {
            return null;
        }
        Iterator it = new HashSet(this.f.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (a(name, str) && (aVar = (c.a) ZeusTransformUtils.preCheckCast(this.f.get(str), c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                this.f.put(name, aVar);
                return aVar;
            }
        }
        this.h.add(name);
        return null;
    }

    private void i(WebView webView, String str) {
        d dVar;
        c.a C = C(webView);
        if (C == null || C.t == null || (dVar = C.b) == null) {
            return;
        }
        if ("loc_force".equals(str) || "loc_after_detach".equals(str) || C.t.equals(str)) {
            dVar.e(webView, str);
        }
    }

    private void j(WebView webView, String str) {
        if (g(webView)) {
            String str2 = e;
            if (!str2.equals(m(webView, str2))) {
                F(webView);
                String str3 = e;
                b(webView, str3, str3);
            }
            k(webView, str);
        }
    }

    private void k(WebView webView, String str) {
        d dVar;
        try {
            c.a C = C(webView);
            if (C == null || (dVar = C.b) == null) {
                return;
            }
            dVar.b(webView, str);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    private void l(WebView webView, String str) {
        d dVar;
        try {
            c.a C = C(webView);
            if (C == null || (dVar = C.b) == null) {
                return;
            }
            dVar.c(webView, str);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    private void D(WebView webView) {
        d dVar;
        try {
            c.a C = C(webView);
            if (C == null || (dVar = C.b) == null) {
                return;
            }
            dVar.i(webView);
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    private void E(WebView webView) {
        if (Build.VERSION.SDK_INT < 19 || !g(webView)) {
            return;
        }
        String str = c;
        if (str.equals(m(webView, str))) {
            return;
        }
        WebViewMonitorJsBridge webViewMonitorJsBridge = new WebViewMonitorJsBridge(webView);
        if (!webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        webView.addJavascriptInterface(webViewMonitorJsBridge, "iesJsBridgeTransferMonitor");
        String str2 = c;
        b(webView, str2, str2);
    }

    private void F(WebView webView) {
        b bVar = this.j;
        if (bVar != null) {
            bVar.a(webView);
        }
    }

    private void G(WebView webView) {
        b bVar = this.j;
        if (bVar != null) {
            bVar.b(webView);
        }
    }

    private void d(WebView webView, int i2) {
        if (g(webView) && i2 >= 15 && webView != null) {
            if (!webView.getSettings().getJavaScriptEnabled()) {
                webView.getSettings().setJavaScriptEnabled(true);
            }
            H(webView);
        }
    }

    private void H(WebView webView) {
        boolean z;
        try {
            if (Build.VERSION.SDK_INT >= 19) {
                String url = webView.getUrl();
                if (url == null || !url.equals("about:blank")) {
                    String m = m(webView, d);
                    if (TextUtils.isEmpty(url) || url.equals(m)) {
                        return;
                    }
                    c.a C = C(webView);
                    String b2 = C == null ? g.b() : C.v;
                    String str = C == null ? "" : C.w;
                    if (C != null && !a(C.u)) {
                        z = false;
                        if (z && f().e) {
                            webView.evaluateJavascript(com.bytedance.android.monitor.webview.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, b2, z), null);
                        }
                        b(webView, d, url);
                        com.bytedance.android.monitor.h.b.a("WebViewMonitorHelper", "injectJsScript : " + url);
                    }
                    z = true;
                    if (z) {
                        webView.evaluateJavascript(com.bytedance.android.monitor.webview.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, b2, z), null);
                    }
                    b(webView, d, url);
                    com.bytedance.android.monitor.h.b.a("WebViewMonitorHelper", "injectJsScript : " + url);
                }
            }
        } catch (Exception e2) {
            com.bytedance.android.monitor.util.c.a(e2);
        }
    }

    private void b(WebView webView, String str, String str2) {
        i.put(str + u(webView), str2);
    }

    private String m(WebView webView, String str) {
        String u = u(webView);
        String str2 = (String) ZeusTransformUtils.preCheckCast(i.get(str + u), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str2 == null) {
            return null;
        }
        return str2.replaceAll(u, "");
    }

    private void n(WebView webView, String str) {
        i.remove(str + u(webView));
    }

    private void I(WebView webView) {
        this.g.remove(u(webView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TTLiveWebViewMonitorHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b implements View.OnAttachStateChangeListener {
        private b() {
        }

        /* synthetic */ b(AnonymousClass1 anonymousClass1) {
            this();
        }

        public void a(WebView webView) {
            if (webView != null) {
                webView.removeOnAttachStateChangeListener(this);
                webView.addOnAttachStateChangeListener(this);
            }
        }

        public void b(WebView webView) {
            if (webView != null) {
                webView.removeOnAttachStateChangeListener(this);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (ZeusTransformUtils.instanceOf(view, WebView.class)) {
                i.c().c((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (ZeusTransformUtils.instanceOf(view, WebView.class)) {
                WebView webView = (WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                i.c().d(webView);
                c(webView);
            }
        }

        public void c(WebView webView) {
            if (i.c().h(webView)) {
                i.a().a(webView);
            }
        }
    }
}
