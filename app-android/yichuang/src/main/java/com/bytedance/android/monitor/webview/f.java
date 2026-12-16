package com.bytedance.android.monitor.webview;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.monitor.executor.MonitorExecutor;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.e.b.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* compiled from: TTLiveWebViewMonitorCacheInfoHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f implements d {
    private static volatile f a;
    private o b = new o();
    private m c = new m();
    private Map<WebView, List<n>> d = new WeakHashMap();

    private f() {
    }

    public static f a() {
        if (a == null) {
            synchronized (f.class) {
                if (a == null) {
                    a = new f();
                }
            }
        }
        return a;
    }

    private synchronized n l(WebView webView) {
        List list = (List) ZeusTransformUtils.preCheckCast(this.d.get(webView), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list == null || list.size() <= 0) {
            return null;
        }
        return (n) ZeusTransformUtils.preCheckCast(list.get(list.size() - 1), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private synchronized n f(WebView webView, String str) {
        List list = (List) ZeusTransformUtils.preCheckCast(this.d.get(webView), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list != null && list.size() > 0) {
            for (int size = list.size() - 1; size >= 0; size--) {
                n nVar = (n) ZeusTransformUtils.preCheckCast(list.get(size), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (nVar != null && nVar.e().equals(str)) {
                    return nVar;
                }
            }
        }
        return null;
    }

    private synchronized List<n> m(WebView webView) {
        return (List) ZeusTransformUtils.preCheckCast(this.d.remove(webView), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private n g(WebView webView, String str) {
        com.bytedance.android.monitor.h.b.a("MonitorCacheInfoHandler", "buildNewNavigation cache new url : " + str);
        n nVar = new n(webView, HotsoonAd.AdType.TYPE_WEB, ((com.bytedance.android.monitor.webview.b.e) ZeusTransformUtils.preCheckCast(i.c(), com.bytedance.android.monitor.webview.b.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).v(webView) ? "ttweb" : HotsoonAd.AdType.TYPE_WEB, str, com.bytedance.android.monitor.util.i.a(), ((Long) ZeusTransformUtils.preCheckCast(this.b.a().get(webView), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
        nVar.a(o(webView));
        nVar.a(this.b);
        List<n> list = (List) ZeusTransformUtils.preCheckCast(this.d.get(webView), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list == null) {
            list = new ArrayList<>();
            this.d.put(webView, list);
        }
        list.add(nVar);
        return nVar;
    }

    private synchronized void a(WebView webView, n nVar) {
        List list = (List) ZeusTransformUtils.preCheckCast(this.d.get(webView), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list != null) {
            list.remove(nVar);
        }
    }

    @Override // com.bytedance.android.monitor.webview.d
    public boolean a(WebView webView) {
        return this.b.b(webView);
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void b(WebView webView) {
        this.b.a(webView);
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void c(WebView webView) {
        this.b.c(webView);
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void d(WebView webView) {
        this.b.d(webView);
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void a(WebView webView, String str) {
        this.b.a(webView, str);
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void b(WebView webView, String str) {
        String h = h(webView);
        if (!TextUtils.isEmpty(h)) {
            i(webView);
        }
        if (str.equals(h) && k(webView).f() == com.bytedance.android.monitor.util.i.a()) {
            com.bytedance.android.monitor.h.b.a("MonitorCacheInfoHandler", "handlePageStart : clickStart is same");
            return;
        }
        if (str == null || !str.equals("about:blank")) {
            g(webView, str);
            n l = l(webView);
            if (l != null) {
                l.a();
                l.c();
            }
            n(webView);
            com.bytedance.android.monitor.h.b.a("MonitorCacheInfoHandler", "handlePageStart: " + webView + "   url : " + str);
        }
    }

    private void n(WebView webView) {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.monitor.util.e.a(jSONObject, "invoke_ts", System.currentTimeMillis());
        a(webView, "navigationStart", jSONObject);
        com.bytedance.android.monitor.h.b.a("MonitorCacheInfoHandler", "handlePv");
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void c(WebView webView, String str) {
        n l = l(webView);
        if (l != null) {
            l.d();
        }
        com.bytedance.android.monitor.h.b.a("MonitorCacheInfoHandler", "handlePageFinish: " + webView);
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void a(WebView webView, int i) {
        n l = l(webView);
        if (l != null) {
            l.a(i);
        }
    }

    @Override // com.bytedance.android.monitor.webview.d
    public boolean g(WebView webView) {
        return l(webView) != null;
    }

    @Override // com.bytedance.android.monitor.webview.d
    public String h(WebView webView) {
        n l = l(webView);
        if (l != null) {
            return l.e();
        }
        return null;
    }

    public n k(WebView webView) {
        return l(webView);
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void a(final WebView webView, final String str, final boolean z, final int i, final String str2, final int i2) {
        MonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitor.webview.f.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                com.bytedance.android.monitor.util.e.a(jSONObject, "event_type", "nativeError");
                com.bytedance.android.monitor.util.e.a(jSONObject, "error_code", i);
                com.bytedance.android.monitor.util.e.a(jSONObject, "error_msg", str2);
                com.bytedance.android.monitor.util.e.a(jSONObject, "scene", z ? "main_frame" : "child_resource");
                com.bytedance.android.monitor.util.e.a(jSONObject, "error_url", str);
                com.bytedance.android.monitor.util.e.a(jSONObject, "http_status", i2);
                f.this.a(webView, "nativeError", jSONObject);
                com.bytedance.android.monitor.h.b.a("MonitorCacheInfoHandler", "handleRequestError: ");
            }
        });
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void e(WebView webView) {
        this.b.g(webView);
    }

    @Override // com.bytedance.android.monitor.webview.d
    public boolean f(WebView webView) {
        return this.b.h(webView);
    }

    private Map<String, Integer> o(WebView webView) {
        return this.b.i(webView);
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void a(WebView webView, a.C0058a c0058a, com.bytedance.android.monitor.webview.b.f fVar) {
        com.bytedance.android.monitor.webview.b.f fVar2 = (com.bytedance.android.monitor.webview.b.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.monitor.webview.b.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (c0058a == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.monitor.util.e.a(jSONObject, "event_type", "blank");
        boolean z = false;
        com.bytedance.android.monitor.util.e.a(jSONObject, "is_blank", c0058a.a == 1 ? 1 : 0);
        com.bytedance.android.monitor.util.e.a(jSONObject, "detect_type", 0);
        com.bytedance.android.monitor.util.e.a(jSONObject, "cost_time", c0058a.c);
        if (c0058a.a == 3) {
            com.bytedance.android.monitor.util.e.a(jSONObject, "error_code", c0058a.d);
            com.bytedance.android.monitor.util.e.a(jSONObject, "error_msg", c0058a.e);
        }
        if (fVar2 != null) {
            fVar2.a(webView, c0058a.c);
            fVar2.a((View) webView, c0058a.a);
        }
        n f = f(webView, webView.getUrl());
        if (f == null) {
            f = g(webView, webView.getUrl());
            z = true;
        }
        a(webView, "blank", jSONObject);
        if (z) {
            a(webView, f);
        }
        com.bytedance.android.monitor.h.b.a("MonitorCacheInfoHandler", "handleBlankDetect: ");
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void a(final WebView webView, final com.bytedance.android.monitor.entity.d dVar) {
        MonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitor.webview.f.2
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                com.bytedance.android.monitor.util.e.a(jSONObject, "event_type", "fetchError");
                com.bytedance.android.monitor.util.e.a(jSONObject, "error_no", dVar.h);
                com.bytedance.android.monitor.util.e.a(jSONObject, "error_msg", dVar.g);
                com.bytedance.android.monitor.util.e.a(jSONObject, "method", dVar.a);
                com.bytedance.android.monitor.util.e.a(jSONObject, "url", dVar.b);
                com.bytedance.android.monitor.util.e.a(jSONObject, "status_code", dVar.c);
                com.bytedance.android.monitor.util.e.a(jSONObject, "request_error_code", dVar.d);
                com.bytedance.android.monitor.util.e.a(jSONObject, "request_error_msg", dVar.e);
                com.bytedance.android.monitor.util.e.a(jSONObject, "jsb_ret", dVar.i);
                com.bytedance.android.monitor.util.e.a(jSONObject, "hit_prefetch", dVar.f);
                f.this.a(webView, "fetchError", jSONObject);
                com.bytedance.android.monitor.h.b.a("MonitorCacheInfoHandler", "handleFetchError: ");
            }
        });
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void i(WebView webView) {
        n l = l(webView);
        if (l != null) {
            l.b();
        }
        com.bytedance.android.monitor.h.b.a("MonitorCacheInfoHandler", "handlePageExit: " + webView);
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void d(WebView webView, String str) {
        n l = l(webView);
        if (l != null) {
            l.a(str);
        }
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void a(WebView webView, long j) {
        n l = l(webView);
        if (l != null) {
            l.a(j);
        }
    }

    @Override // com.bytedance.android.monitor.webview.d
    public com.bytedance.android.monitor.webview.b.b j(final WebView webView) {
        return new com.bytedance.android.monitor.webview.b.b() { // from class: com.bytedance.android.monitor.webview.f.3
            @Override // com.bytedance.android.monitor.webview.b.b
            public String a() {
                return i.c().f(webView);
            }

            @Override // com.bytedance.android.monitor.webview.b.b
            public String b() {
                return i.c().e(webView);
            }

            @Override // com.bytedance.android.monitor.webview.b.b
            public String c() {
                n k = f.this.k(webView);
                if (k == null) {
                    return f.this.b.f(webView);
                }
                return k.e();
            }
        };
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void a(WebView webView, String str, String str2, String str3) {
        n f = f(webView, str);
        if (f != null) {
            f.a(str2, str3);
        }
        com.bytedance.android.monitor.h.b.a("MonitorCacheInfoHandler", "cover: " + str);
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void e(WebView webView, String str) {
        n l;
        if ("loc_after_detach".equals(str)) {
            List<n> m = m(webView);
            if (m != null) {
                Iterator<n> it = m.iterator();
                while (it.hasNext()) {
                    n nVar = (n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    nVar.a(p(webView));
                    nVar.a(webView);
                }
            }
        } else if (("loc_after_tti".equals(str) || "loc_force".equals(str)) && (l = l(webView)) != null) {
            l.a(p(webView));
            l.b(webView);
        }
        this.b.a(webView, true);
    }

    private JSONObject p(WebView webView) {
        return this.b.j(webView);
    }

    @Override // com.bytedance.android.monitor.webview.d
    public void a(WebView webView, String str, String str2) {
        String b = com.bytedance.android.monitor.util.e.b(com.bytedance.android.monitor.util.e.a(str2), "url");
        if (TextUtils.isEmpty(b)) {
            n l = l(webView);
            if (l != null) {
                l.a(webView, str, com.bytedance.android.monitor.util.e.a(str2), null);
                l.b(str);
                return;
            }
            return;
        }
        n f = f(webView, b);
        if (f == null || !f.c(str)) {
            return;
        }
        f.a(webView, str, com.bytedance.android.monitor.util.e.a(str2), null);
        f.b(str);
    }

    public void a(WebView webView, String str, JSONObject jSONObject) {
        n l = l(webView);
        if (l == null || !l.c(str)) {
            return;
        }
        l.a(p(webView));
        l.a(webView, str, null, jSONObject);
        l.b(str);
    }
}
