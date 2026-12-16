package com.bytedance.android.monitor.webview.c.b;

import android.app.Activity;
import android.content.Context;
import android.webkit.WebView;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.entity.e;
import com.bytedance.android.monitor.executor.MonitorExecutor;
import com.bytedance.android.monitor.webview.i;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: WebNativeCommon.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends e {
    private SoftReference<WebView> l;
    private String m;
    private long n;
    private JSONObject o = new JSONObject();
    private JSONObject p = new JSONObject();

    public void b(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.bytedance.android.monitor.util.e.a(this.o, str, com.bytedance.android.monitor.util.e.e(jSONObject, str));
        }
    }

    public void a(String str, Object obj) {
        com.bytedance.android.monitor.util.e.a(this.p, str, obj);
    }

    public SoftReference<WebView> b() {
        SoftReference<WebView> softReference = this.l;
        return softReference != null ? softReference : new SoftReference<>(null);
    }

    public void a(SoftReference<WebView> softReference) {
        this.l = softReference;
        f();
        this.f = i.c().f((WebView) ZeusTransformUtils.preCheckCast(softReference.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private void f() {
        MonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitor.webview.c.b.b.1
            @Override // java.lang.Runnable
            public void run() {
                Activity activity;
                WebView webView = (WebView) ZeusTransformUtils.preCheckCast(b.this.l.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (webView == null || (activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.monitor.util.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                    return;
                }
                HybridMonitor.getInstance().wrapTouchTraceCallback(activity);
                b.this.m = activity.getClass().getName();
            }
        });
    }

    public void a(String str) {
        this.c = str;
    }

    public void b(String str) {
        this.d = str;
    }

    public String c() {
        return this.a;
    }

    public void c(String str) {
        this.a = str;
    }

    public long d() {
        return this.e;
    }

    public void a(long j) {
        this.e = j;
    }

    public long e() {
        return this.n;
    }

    public void b(long j) {
        this.n = j;
    }

    public void d(String str) {
        this.b = str;
    }

    @Override // com.bytedance.android.monitor.entity.e, com.bytedance.android.monitor.b.a
    public void a(JSONObject jSONObject) {
        super.a(jSONObject);
        com.bytedance.android.monitor.util.e.a(jSONObject, "js_dependency_version", "2.2.1");
        com.bytedance.android.monitor.util.e.a(jSONObject, "native_page", this.m);
        com.bytedance.android.monitor.util.e.a(jSONObject, "webview_type", this.d);
        com.bytedance.android.monitor.util.e.a(jSONObject, this.o);
        com.bytedance.android.monitor.util.e.a(jSONObject, this.p);
        JSONObject optJSONObject = jSONObject.optJSONObject("debug_context");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
            com.bytedance.android.monitor.util.e.a(jSONObject, "debug_context", optJSONObject);
        }
        com.bytedance.android.monitor.util.e.a(optJSONObject, "is_ttweb_enable", (Object) Boolean.valueOf(((i) ZeusTransformUtils.preCheckCast(i.a(), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()));
    }
}
