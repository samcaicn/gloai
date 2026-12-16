package com.bytedance.android.monitorV2.webview;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.bytedance.android.monitorV2.ValidationReport;
import com.bytedance.android.monitorV2.constant.MonitorGlobalSp;
import com.bytedance.android.monitorV2.entity.c;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.executor.HybridMonitorExecutor;
import com.bytedance.android.monitorV2.util.JsConfigConvertUtils;
import com.bytedance.applog.server.Api;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class WebViewMonitorJsBridge {
    private static final String TAG = "WebViewMonitorJsBridge";
    private Handler mainHandler = new Handler(Looper.getMainLooper());
    private WebViewDataManager webViewDataManager;

    @JavascriptInterface
    public String getVersion() {
        return "1.5.3-rc.10";
    }

    public WebViewMonitorJsBridge(WebViewDataManager webViewDataManager) {
        this.webViewDataManager = webViewDataManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NavigationDataManager getNavigationManager() {
        return this.webViewDataManager.getJ();
    }

    @JavascriptInterface
    public void cover(final String str, final String str2) {
        com.bytedance.android.monitorV2.l.b.b(TAG, "cover: eventType: " + str2);
        this.mainHandler.post(new Runnable() { // from class: com.bytedance.android.monitorV2.webview.WebViewMonitorJsBridge.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.android.monitorV2.util.f.c(com.bytedance.android.monitorV2.util.f.a(str), "url");
                    WebViewMonitorJsBridge.this.webViewDataManager.a(str, str2);
                } catch (Throwable th) {
                    com.bytedance.android.monitorV2.util.c.a(th);
                }
            }
        });
    }

    @JavascriptInterface
    public void reportDirectly(final String str, final String str2) {
        com.bytedance.android.monitorV2.l.b.b(TAG, "reportDirectly: eventType: " + str2);
        this.mainHandler.post(new Runnable() { // from class: com.bytedance.android.monitorV2.webview.WebViewMonitorJsBridge.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    NavigationDataManager navigationManager = WebViewMonitorJsBridge.this.getNavigationManager();
                    if (navigationManager != null) {
                        navigationManager.b(str2, str);
                    }
                } catch (Throwable th) {
                    com.bytedance.android.monitorV2.util.c.a(th);
                }
            }
        });
    }

    @JavascriptInterface
    public void batch(final String str) {
        com.bytedance.android.monitorV2.l.b.b(TAG, "batch: " + str);
        this.mainHandler.post(new Runnable() { // from class: com.bytedance.android.monitorV2.webview.WebViewMonitorJsBridge.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        WebViewMonitorJsBridge.this.webViewDataManager.a(jSONArray.getJSONObject(i));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @JavascriptInterface
    public void customReport(String str, String str2, String str3, boolean z, String str4, String str5, String str6) {
        int parseInt;
        com.bytedance.android.monitorV2.l.b.b(TAG, "customReport: event: " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str4)) {
            parseInt = z ? 2 : 0;
        } else {
            parseInt = Integer.parseInt(str4);
        }
        try {
            JSONObject a = com.bytedance.android.monitorV2.util.f.a(str3);
            com.bytedance.android.monitorV2.entity.c a2 = new c.a(str).a(a).b(com.bytedance.android.monitorV2.util.f.a(str2)).c(com.bytedance.android.monitorV2.util.f.a(str5)).e(com.bytedance.android.monitorV2.util.f.a(str6)).a(parseInt).a();
            final CustomEvent customEvent = new CustomEvent();
            customEvent.a(a2);
            customEvent.k();
            this.mainHandler.post(new Runnable() { // from class: com.bytedance.android.monitorV2.webview.WebViewMonitorJsBridge.4
                @Override // java.lang.Runnable
                public void run() {
                    NavigationDataManager navigationManager = WebViewMonitorJsBridge.this.getNavigationManager();
                    if (navigationManager != null) {
                        navigationManager.a(customEvent);
                    }
                }
            });
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    @JavascriptInterface
    public void sendInitTimeInfo(final String str) {
        com.bytedance.android.monitorV2.l.b.b(TAG, "sendInitTimeInfo: " + str);
        this.mainHandler.post(new Runnable() { // from class: com.bytedance.android.monitorV2.webview.WebViewMonitorJsBridge.5
            @Override // java.lang.Runnable
            public void run() {
                NavigationDataManager navigationManager = WebViewMonitorJsBridge.this.getNavigationManager();
                if (navigationManager != null) {
                    navigationManager.b(str);
                }
            }
        });
    }

    @JavascriptInterface
    public void reportPageLatestData(final String str) {
        com.bytedance.android.monitorV2.l.b.b(TAG, "report latest page data");
        HybridMonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitorV2.webview.WebViewMonitorJsBridge.6
            @Override // java.lang.Runnable
            public void run() {
                final JSONObject a = com.bytedance.android.monitorV2.util.f.a(str);
                final JSONObject a2 = com.bytedance.android.monitorV2.util.f.a(com.bytedance.android.monitorV2.util.f.c(a, "performance"));
                com.bytedance.android.monitorV2.util.f.c(a2, "serviceType");
                final JSONObject a3 = com.bytedance.android.monitorV2.util.f.a(com.bytedance.android.monitorV2.util.f.c(a, "resource"));
                com.bytedance.android.monitorV2.util.f.c(a3, "serviceType");
                final String c = com.bytedance.android.monitorV2.util.f.c(a, "url");
                final JSONObject a4 = com.bytedance.android.monitorV2.util.f.a(com.bytedance.android.monitorV2.util.f.c(a, "cacheData"));
                com.bytedance.android.monitorV2.util.f.c(a4, "serviceType");
                WebViewMonitorJsBridge.this.mainHandler.post(new Runnable() { // from class: com.bytedance.android.monitorV2.webview.WebViewMonitorJsBridge.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.bytedance.android.monitorV2.l.b.a(WebViewMonitorJsBridge.TAG, "reportPageLatestData : " + c);
                            WebViewMonitorJsBridge.this.webViewDataManager.a(a2);
                            WebViewMonitorJsBridge.this.webViewDataManager.a(a3);
                            NavigationDataManager navigationManager = WebViewMonitorJsBridge.this.getNavigationManager();
                            if (navigationManager != null) {
                                navigationManager.h();
                            }
                            if (a4.length() > 0) {
                                WebViewMonitorJsBridge.this.webViewDataManager.a(a4);
                            }
                            String c2 = com.bytedance.android.monitorV2.util.f.c(a, "needReport");
                            if (TextUtils.isEmpty(c2)) {
                                return;
                            }
                            c2.equals("true");
                        } catch (Throwable th) {
                            com.bytedance.android.monitorV2.util.c.a(th);
                        }
                    }
                });
            }
        });
    }

    @JavascriptInterface
    public void injectJS() {
        com.bytedance.android.monitorV2.l.b.b(TAG, "inject js");
        this.mainHandler.post(new Runnable() { // from class: com.bytedance.android.monitorV2.webview.WebViewMonitorJsBridge.7
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                NavigationDataManager navigationManager = WebViewMonitorJsBridge.this.getNavigationManager();
                if (navigationManager != null) {
                    navigationManager.b(currentTimeMillis);
                }
            }
        });
    }

    @JavascriptInterface
    public void config(String str) {
        com.bytedance.android.monitorV2.l.b.b(TAG, "config: " + str);
        final JSONObject a = com.bytedance.android.monitorV2.util.f.a(str);
        final String c = com.bytedance.android.monitorV2.util.f.c(a, "bid");
        this.mainHandler.post(new Runnable() { // from class: com.bytedance.android.monitorV2.webview.WebViewMonitorJsBridge.8
            @Override // java.lang.Runnable
            public void run() {
                NavigationDataManager navigationManager = WebViewMonitorJsBridge.this.getNavigationManager();
                if (navigationManager != null) {
                    navigationManager.a(c);
                    navigationManager.a(JsConfigConvertUtils.a.a(a));
                }
            }
        });
    }

    @JavascriptInterface
    public void terminatedPreCollect(String str) {
        com.bytedance.android.monitorV2.l.b.b(TAG, "terminatedPreCollect: " + str);
        this.mainHandler.post(new Runnable() { // from class: com.bytedance.android.monitorV2.webview.WebViewMonitorJsBridge.9
            @Override // java.lang.Runnable
            public void run() {
                NavigationDataManager navigationManager = WebViewMonitorJsBridge.this.getNavigationManager();
                if (navigationManager != null) {
                    navigationManager.getS().a();
                }
            }
        });
    }

    @JavascriptInterface
    public String getInfo() {
        com.bytedance.android.monitorV2.l.b.b(TAG, "getInfo");
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "need_report", (Object) Boolean.valueOf(MonitorGlobalSp.a("monitor_validation_switch", false)));
        com.bytedance.android.monitorV2.util.f.a(jSONObject, Api.KEY_SDK_VERSION, "1.5.3-rc.10");
        return jSONObject.toString();
    }

    @JavascriptInterface
    public void reportVerifiedData(String str) {
        com.bytedance.android.monitorV2.l.b.b(TAG, "reportVerifiedData" + str);
        if (MonitorGlobalSp.a("monitor_validation_switch", false)) {
            ValidationReport.a.a(com.bytedance.android.monitorV2.util.f.a(str));
        }
    }
}
