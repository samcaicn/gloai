package com.bytedance.android.monitor.webview;

import android.webkit.WebView;
import com.bytedance.android.monitor.executor.MonitorExecutor;
import com.bytedance.android.monitor.webview.b.a;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* compiled from: WebviewCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class o {
    private Map<WebView, String> a = new WeakHashMap();
    private Map<WebView, Long> b = new WeakHashMap();
    private Map<WebView, Boolean> c = new WeakHashMap();
    private Map<WebView, Long> d = new WeakHashMap();
    private Map<WebView, Long> e = new WeakHashMap();
    private Map<WebView, Long> f = new WeakHashMap();
    private Map<WebView, Boolean> g = new WeakHashMap();
    private Map<WebView, Boolean> h = new WeakHashMap();
    private Map<WebView, Map<String, Integer>> i = new WeakHashMap();
    private Map<WebView, List<a.InterfaceC0024a>> j = new WeakHashMap();

    public void a(WebView webView) {
        this.d.put(webView, Long.valueOf(System.currentTimeMillis()));
        com.bytedance.android.monitor.h.b.a("WebviewCache", "handleViewCreate: " + webView);
    }

    public void a(WebView webView, boolean z) {
        this.h.put(webView, Boolean.valueOf(z));
    }

    public boolean b(WebView webView) {
        Boolean bool = this.h.get(webView);
        if (bool != null) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(bool, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        }
        return false;
    }

    public void c(WebView webView) {
        this.e.put(webView, Long.valueOf(System.currentTimeMillis()));
        com.bytedance.android.monitor.h.b.a("WebviewCache", "handleViewAttach: " + webView);
    }

    public void d(WebView webView) {
        this.f.put(webView, Long.valueOf(System.currentTimeMillis()));
        com.bytedance.android.monitor.h.b.a("WebviewCache", "handleViewDetach: " + webView);
    }

    public Map<WebView, Long> a() {
        return this.b;
    }

    public boolean e(WebView webView) {
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.c.get(webView), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public void a(WebView webView, String str) {
        if (this.b.get(webView) != null) {
            this.c.put(webView, true);
        }
        this.b.put(webView, Long.valueOf(System.currentTimeMillis()));
        this.a.put(webView, str);
        com.bytedance.android.monitor.h.b.a("WebviewCache", "handleLoadUrl: " + webView);
    }

    public String f(WebView webView) {
        return (String) ZeusTransformUtils.preCheckCast(this.a.get(webView), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void g(WebView webView) {
        this.g.put(webView, true);
    }

    public boolean h(WebView webView) {
        Boolean bool = this.g.get(webView);
        if (bool != null) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(bool, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        }
        return false;
    }

    public Map<String, Integer> i(WebView webView) {
        return (Map) ZeusTransformUtils.preCheckCast(this.i.remove(webView), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public JSONObject j(WebView webView) {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.monitor.util.e.a(jSONObject, "attach_ts", this.e.get(webView));
        com.bytedance.android.monitor.util.e.a(jSONObject, "detach_ts", this.f.get(webView));
        com.bytedance.android.monitor.util.e.a(jSONObject, "container_init_ts", this.d.get(webView));
        com.bytedance.android.monitor.util.e.a(jSONObject, "container_reuse", (Object) Boolean.valueOf(e(webView)));
        return jSONObject;
    }

    public void a(final WebView webView, final com.bytedance.android.monitor.webview.c.a.c cVar) {
        MonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitor.webview.o.1
            @Override // java.lang.Runnable
            public void run() {
                List list = (List) ZeusTransformUtils.preCheckCast(o.this.j.get(webView), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        a.InterfaceC0024a interfaceC0024a = (a.InterfaceC0024a) ZeusTransformUtils.preCheckCast(it.next(), a.InterfaceC0024a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (interfaceC0024a != null) {
                            interfaceC0024a.a(cVar);
                        }
                    }
                }
            }
        });
    }
}
