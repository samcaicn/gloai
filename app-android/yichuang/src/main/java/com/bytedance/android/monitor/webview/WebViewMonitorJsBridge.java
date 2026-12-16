package com.bytedance.android.monitor.webview;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.bytedance.android.monitor.entity.c;
import com.bytedance.android.monitor.executor.MonitorExecutor;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WebViewMonitorJsBridge {
    private WeakReference<WebView> mWebViewRef;
    private Handler mainHandler = new Handler(Looper.getMainLooper());

    @JavascriptInterface
    public String getVersion() {
        return "1.2.1.3-bugfix";
    }

    public WebViewMonitorJsBridge(WebView webView) {
        this.mWebViewRef = new WeakReference<>(webView);
    }

    @JavascriptInterface
    public void cover(final String str, final String str2) {
        if (i.c().g((WebView) ZeusTransformUtils.preCheckCast(this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            MonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitor.webview.WebViewMonitorJsBridge.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        i.c().a((WebView) ZeusTransformUtils.preCheckCast(WebViewMonitorJsBridge.this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.bytedance.android.monitor.util.e.b(com.bytedance.android.monitor.util.e.a(str), "url"), str2, str);
                    } catch (Throwable th) {
                        com.bytedance.android.monitor.util.c.a(th);
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public void reportDirectly(final String str, final String str2) {
        if (i.c().g((WebView) ZeusTransformUtils.preCheckCast(this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            MonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitor.webview.WebViewMonitorJsBridge.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        i.c().a((WebView) ZeusTransformUtils.preCheckCast(WebViewMonitorJsBridge.this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str2, str);
                    } catch (Throwable th) {
                        com.bytedance.android.monitor.util.c.a(th);
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public void batch(final String str) {
        if (i.c().g((WebView) ZeusTransformUtils.preCheckCast(this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            MonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitor.webview.WebViewMonitorJsBridge.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONArray jSONArray = new JSONArray(str);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String jSONObject2 = jSONObject.toString();
                            String b = com.bytedance.android.monitor.util.e.b(jSONObject, "serviceType");
                            if (b.equals("")) {
                                JSONObject a = com.bytedance.android.monitor.util.e.a(com.bytedance.android.monitor.util.e.b(jSONObject, Api.COL_CAT));
                                i.a().a((WebView) ZeusTransformUtils.preCheckCast(WebViewMonitorJsBridge.this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new c.a(com.bytedance.android.monitor.util.e.b(jSONObject, "eventName")).a(a).c(com.bytedance.android.monitor.util.e.a(com.bytedance.android.monitor.util.e.b(jSONObject, "extra"))).d(com.bytedance.android.monitor.util.e.a(com.bytedance.android.monitor.util.e.b(jSONObject, "timing"))).b(com.bytedance.android.monitor.util.e.a(com.bytedance.android.monitor.util.e.b(jSONObject, "metrics"))).a(com.bytedance.android.monitor.util.e.a(jSONObject, "canSample", (Boolean) true)).a());
                            } else if (!b.equals("perf")) {
                                i.c().a((WebView) ZeusTransformUtils.preCheckCast(WebViewMonitorJsBridge.this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), b, jSONObject2);
                            } else {
                                i.c().a((WebView) ZeusTransformUtils.preCheckCast(WebViewMonitorJsBridge.this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.bytedance.android.monitor.util.e.b(jSONObject, "url"), b, jSONObject2);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public void customReport(final String str, final String str2, final String str3, final boolean z, final String str4, final String str5) {
        if (i.c().g((WebView) ZeusTransformUtils.preCheckCast(this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && !TextUtils.isEmpty(str)) {
            MonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitor.webview.WebViewMonitorJsBridge.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject a = com.bytedance.android.monitor.util.e.a(str3);
                        JSONObject a2 = com.bytedance.android.monitor.util.e.a(str2);
                        JSONObject a3 = com.bytedance.android.monitor.util.e.a(str4);
                        i.a().a((WebView) ZeusTransformUtils.preCheckCast(WebViewMonitorJsBridge.this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new c.a(str).a(a).b(a2).c(a3).d(com.bytedance.android.monitor.util.e.a(str5)).a(z).a());
                    } catch (Throwable th) {
                        com.bytedance.android.monitor.util.c.a(th);
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public void sendInitTimeInfo(final String str) {
        if (i.c().g((WebView) ZeusTransformUtils.preCheckCast(this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            MonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitor.webview.WebViewMonitorJsBridge.5
                @Override // java.lang.Runnable
                public void run() {
                    i.c().a((WebView) ZeusTransformUtils.preCheckCast(WebViewMonitorJsBridge.this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
                }
            });
        }
    }

    @JavascriptInterface
    public void reportPageLatestData(final String str) {
        MonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitor.webview.WebViewMonitorJsBridge.6
            @Override // java.lang.Runnable
            public void run() {
                if (i.c().g((WebView) ZeusTransformUtils.preCheckCast(WebViewMonitorJsBridge.this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    final JSONObject a = com.bytedance.android.monitor.util.e.a(str);
                    String b = com.bytedance.android.monitor.util.e.b(a, "performance");
                    String b2 = com.bytedance.android.monitor.util.e.b(com.bytedance.android.monitor.util.e.a(b), "serviceType");
                    String b3 = com.bytedance.android.monitor.util.e.b(a, "resource");
                    String b4 = com.bytedance.android.monitor.util.e.b(com.bytedance.android.monitor.util.e.a(b3), "serviceType");
                    final String b5 = com.bytedance.android.monitor.util.e.b(a, "url");
                    i.c().a((WebView) ZeusTransformUtils.preCheckCast(WebViewMonitorJsBridge.this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), b5, b2, b);
                    i.c().a((WebView) ZeusTransformUtils.preCheckCast(WebViewMonitorJsBridge.this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), b4, b3);
                    WebViewMonitorJsBridge.this.mainHandler.post(new Runnable() { // from class: com.bytedance.android.monitor.webview.WebViewMonitorJsBridge.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                com.bytedance.android.monitor.h.b.a("TTLiveWebViewMonitorJsBridge", "reportPageLatestData : " + b5);
                                String b6 = com.bytedance.android.monitor.util.e.b(a, "needReport");
                                if (TextUtils.isEmpty(b6) || !b6.equals("true")) {
                                    return;
                                }
                                i.a().b((WebView) ZeusTransformUtils.preCheckCast(WebViewMonitorJsBridge.this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                            } catch (Throwable th) {
                                com.bytedance.android.monitor.util.c.a(th);
                            }
                        }
                    });
                }
            }
        });
    }

    @JavascriptInterface
    public void injectJS() {
        final long currentTimeMillis = System.currentTimeMillis();
        MonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitor.webview.WebViewMonitorJsBridge.7
            @Override // java.lang.Runnable
            public void run() {
                if (i.c().g((WebView) ZeusTransformUtils.preCheckCast(WebViewMonitorJsBridge.this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    i.c().a((WebView) ZeusTransformUtils.preCheckCast(WebViewMonitorJsBridge.this.mWebViewRef.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), currentTimeMillis);
                }
            }
        });
    }
}
