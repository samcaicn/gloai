package com.bytedance.android.monitor.webview;

import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WebUrlDataCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class n {
    private com.bytedance.android.monitor.webview.c.b.b a;
    private com.bytedance.android.monitor.webview.c.b.c b;
    private o c;
    private Map<String, com.bytedance.android.monitor.webview.c.a.b> d = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(WebView webView, String str, String str2, String str3, long j, long j2) {
        com.bytedance.android.monitor.webview.c.b.b bVar = new com.bytedance.android.monitor.webview.c.b.b();
        this.a = bVar;
        bVar.a(new SoftReference<>(webView));
        this.a.a(str);
        this.a.b(str2);
        this.a.c(str3);
        this.a.a(j);
        this.a.b(j2);
        this.a.d(com.bytedance.android.monitor.util.g.a());
        g();
    }

    private void g() {
        a("falconPerf", new com.bytedance.android.monitor.webview.c.b.a(this.a));
    }

    private com.bytedance.android.monitor.webview.c.b.c h() {
        if (this.b == null) {
            this.b = new com.bytedance.android.monitor.webview.c.b.c(this.a, "perf");
        }
        return this.b;
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        h().a(com.bytedance.android.monitor.util.e.a(str2));
    }

    public void a() {
        h().o();
    }

    public void b() {
        h().p();
    }

    public void c() {
        h().m();
    }

    public void d() {
        h().n();
    }

    public void a(int i) {
        h().a(i);
    }

    public void a(long j) {
        h().a(j);
    }

    public void a(String str) {
        h().a(str);
    }

    public void b(String str) {
        h().b(str);
    }

    public boolean c(String str) {
        if (h().l().contains(str)) {
            return ("blank".equals(str) || "performance".equals(str) || "resource_performance".equals(str)) ? false : true;
        }
        return true;
    }

    public String e() {
        return this.a.c();
    }

    public long f() {
        return this.a.d();
    }

    public void a(JSONObject jSONObject) {
        this.a.b(jSONObject);
    }

    public void a(String str, int i) {
        this.a.a(str, Integer.valueOf(i));
    }

    public void a(Map<String, Integer> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 != null) {
            Iterator it = map2.keySet().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                a(str, ((Integer) ZeusTransformUtils.preCheckCast(map2.get(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
            }
        }
    }

    public void a(o oVar) {
        this.c = oVar;
    }

    public void a(WebView webView) {
        b(webView);
        c(webView);
    }

    public void b(WebView webView) {
        com.bytedance.android.monitor.webview.c.b.c h = h();
        a(webView, h);
        h().O_();
        this.c.a(webView, h);
    }

    private void c(WebView webView) {
        Iterator<com.bytedance.android.monitor.webview.c.a.b> it = this.d.values().iterator();
        while (it.hasNext()) {
            com.bytedance.android.monitor.webview.c.a.b bVar = (com.bytedance.android.monitor.webview.c.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.monitor.webview.c.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar.N_() && ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.monitor.webview.c.a.c.class)) {
                a(webView, (com.bytedance.android.monitor.webview.c.a.c) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.monitor.webview.c.a.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                bVar.O_();
            }
        }
    }

    public void a(WebView webView, final String str, JSONObject jSONObject, final JSONObject jSONObject2) {
        com.bytedance.android.monitor.webview.c.b.b bVar = this.a;
        com.bytedance.android.monitor.webview.c.a.c cVar = new com.bytedance.android.monitor.webview.c.a.c(bVar, str, bVar.c) { // from class: com.bytedance.android.monitor.webview.n.1
            @Override // com.bytedance.android.monitor.webview.c.a.c, com.bytedance.android.monitor.b.g
            /* renamed from: k */
            public com.bytedance.android.monitor.webview.c.a.a getC() {
                if (jSONObject2 == null) {
                    return null;
                }
                return new com.bytedance.android.monitor.webview.c.a.a(str) { // from class: com.bytedance.android.monitor.webview.n.1.1
                    @Override // com.bytedance.android.monitor.webview.c.a.a
                    public void b() {
                    }

                    {
                        d();
                    }

                    @Override // com.bytedance.android.monitor.b.a
                    public void a(JSONObject jSONObject3) {
                        com.bytedance.android.monitor.util.e.a(jSONObject3, jSONObject2);
                    }
                };
            }
        };
        cVar.a(jSONObject);
        a(webView, cVar);
    }

    public void a(WebView webView, com.bytedance.android.monitor.webview.c.a.c cVar) {
        com.bytedance.android.monitor.b.e i;
        if (webView == null || cVar == null || !cVar.N_() || (i = i.c().i(webView)) == null) {
            return;
        }
        i.a(cVar);
    }

    private void a(String str, com.bytedance.android.monitor.webview.c.a.b bVar) {
        this.d.put(str, (com.bytedance.android.monitor.webview.c.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.monitor.webview.c.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
