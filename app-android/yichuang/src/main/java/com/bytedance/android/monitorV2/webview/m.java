package com.bytedance.android.monitorV2.webview;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.android.monitorV2.webview.util.EventTransUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationHandler;
import org.json.JSONObject;

/* compiled from: WebViewMonitorHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class m implements c {
    private static c a = new m();
    private boolean b = false;
    private boolean c = true;
    private boolean d = true;
    private WebViewMonitorHelperImpl e = new WebViewMonitorHelperImpl();
    private boolean f = false;

    @Override // com.bytedance.android.monitorV2.webview.c
    public void a(WebView webView) {
    }

    @Override // com.bytedance.android.monitorV2.webview.a.b
    public void a(WebView webView, String str, boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(WebView webView) {
    }

    private m() {
        ContainerStandardApi.a.a(HotsoonAd.AdType.TYPE_WEB, this);
        c();
    }

    private void c() {
        try {
            Class forName = ZeusTransformUtils.forName("com.bytedance.lynx.webview.TTWebSdk", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            forName.getDeclaredMethod("registerGlobalWebViewHandler", InvocationHandler.class).invoke(null, new g());
            forName.getDeclaredMethod("registerGlobalWebViewHandler", InvocationHandler.class).invoke(null, new f());
            forName.getDeclaredMethod("registerGlobalWebViewHandler", InvocationHandler.class).invoke(null, new e());
            this.b = true;
        } catch (Throwable th) {
            this.b = false;
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    private com.bytedance.android.monitorV2.hybridSetting.entity.e d() {
        return HybridMultiMonitor.getInstance().getHybridSettingManager().c();
    }

    public static c a() {
        return a;
    }

    private boolean e() {
        boolean z = this.c && d().a() && d().b();
        if (this.f != z) {
            com.bytedance.android.monitorV2.l.b.b("WebViewMonitorHelper", "monitor enabled: " + z);
            this.f = z;
        }
        return z;
    }

    public boolean b() {
        return this.b && this.d && d().f();
    }

    @Override // com.bytedance.android.monitorV2.webview.a.e
    public void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.android.monitorV2.l.b.b("WebViewMonitorHelper", "handleRequestError: " + com.bytedance.android.monitorV2.l.b.a(webView) + ", error: " + webResourceError);
        if (b() && this.e.f(webView)) {
            return;
        }
        b(webView, webResourceRequest2, webResourceError);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        CommonEvent commonEvent = new CommonEvent("nativeError");
        commonEvent.k();
        try {
            if (!e()) {
                commonEvent.a(HybridEvent.c.SWITCH_OFF);
                return;
            }
            if (webView != null && webResourceRequest2 != null && webResourceError != null && Build.VERSION.SDK_INT >= 23) {
                if (!this.e.e(webView)) {
                    commonEvent.a(HybridEvent.c.SWITCH_OFF);
                    return;
                } else {
                    a(webView, commonEvent, EventTransUtils.a(webResourceRequest2.getUrl().toString(), Boolean.valueOf(webResourceRequest2.isForMainFrame()), Integer.valueOf(webResourceError.getErrorCode()), webResourceError.getDescription().toString(), 0));
                    return;
                }
            }
            commonEvent.a(HybridEvent.c.PARAM_EXCEPTION);
        } catch (Throwable th) {
            commonEvent.a(HybridEvent.c.CATCH_EXCEPTION);
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(WebView webView, int i, String str, String str2) {
        CommonEvent commonEvent = new CommonEvent("nativeError");
        commonEvent.k();
        try {
            if (!e()) {
                commonEvent.a(HybridEvent.c.SWITCH_OFF);
                return;
            }
            if (webView != null && str != null && str2 != null && Build.VERSION.SDK_INT < 23) {
                if (!this.e.e(webView)) {
                    commonEvent.a(HybridEvent.c.SWITCH_OFF);
                    return;
                } else {
                    a(webView, commonEvent, EventTransUtils.a(str2, true, Integer.valueOf(i), str, 0));
                    return;
                }
            }
            commonEvent.a(HybridEvent.c.PARAM_EXCEPTION);
        } catch (Throwable th) {
            commonEvent.a(HybridEvent.c.CATCH_EXCEPTION);
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.a.e
    public void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.android.monitorV2.l.b.b("WebViewMonitorHelper", "handleRequestHttpError: " + com.bytedance.android.monitorV2.l.b.a(webView) + ", request: " + webResourceRequest2);
        if (b() && this.e.f(webView)) {
            return;
        }
        b(webView, webResourceRequest2, webResourceResponse);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        CommonEvent commonEvent = new CommonEvent("nativeError");
        commonEvent.k();
        try {
            if (!e()) {
                commonEvent.a(HybridEvent.c.SWITCH_OFF);
                return;
            }
            if (webView != null && webResourceRequest2 != null && webResourceResponse != null && Build.VERSION.SDK_INT >= 21) {
                if (!this.e.e(webView)) {
                    commonEvent.a(HybridEvent.c.SWITCH_OFF);
                    return;
                } else {
                    a(webView, commonEvent, EventTransUtils.a(webResourceRequest2.getUrl().toString(), Boolean.valueOf(webResourceRequest2.isForMainFrame()), 0, webResourceResponse.getReasonPhrase(), Integer.valueOf(webResourceResponse.getStatusCode())));
                    return;
                }
            }
            commonEvent.a(HybridEvent.c.PARAM_EXCEPTION);
        } catch (Throwable th) {
            commonEvent.a(HybridEvent.c.CATCH_EXCEPTION);
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        StringBuilder sb;
        CommonEvent commonEvent = new CommonEvent("nativeError");
        commonEvent.k();
        try {
            if (!e()) {
                commonEvent.a(HybridEvent.c.SWITCH_OFF);
                return;
            }
            if (webView != null && renderProcessGoneDetail != null && !TextUtils.isEmpty(webView.getUrl())) {
                if (!this.e.e(webView)) {
                    commonEvent.a(HybridEvent.c.SWITCH_OFF);
                    return;
                }
                this.e.a(webView, renderProcessGoneDetail);
                String str = "";
                if (Build.VERSION.SDK_INT >= 26) {
                    if (renderProcessGoneDetail.didCrash()) {
                        sb = new StringBuilder();
                        sb.append("cause by ");
                        sb.append("crash");
                    } else {
                        sb = new StringBuilder();
                        sb.append("cause by ");
                        sb.append("system");
                    }
                    str = sb.toString();
                }
                a(webView, commonEvent, EventTransUtils.a(webView.getUrl(), null, -10000, str, null));
                return;
            }
            commonEvent.a(HybridEvent.c.PARAM_EXCEPTION);
        } catch (Throwable th) {
            commonEvent.a(HybridEvent.c.CATCH_EXCEPTION);
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.a.d
    public void a(WebView webView, com.bytedance.android.monitorV2.entity.d dVar) {
        com.bytedance.android.monitorV2.l.b.b("WebViewMonitorHelper", "handleJSBError: " + com.bytedance.android.monitorV2.l.b.a(webView));
        CommonEvent commonEvent = new CommonEvent("jsbError");
        commonEvent.k();
        try {
            if (!e()) {
                commonEvent.a(HybridEvent.c.SWITCH_OFF);
                return;
            }
            if (webView == null) {
                commonEvent.a(HybridEvent.c.PARAM_EXCEPTION);
                return;
            }
            if (!this.e.e(webView)) {
                commonEvent.a(HybridEvent.c.SWITCH_OFF);
            } else if (!d().d()) {
                commonEvent.a(HybridEvent.c.SWITCH_OFF);
            } else {
                a(webView, commonEvent, EventTransUtils.a(dVar));
            }
        } catch (Throwable th) {
            commonEvent.a(HybridEvent.c.CATCH_EXCEPTION);
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.a.d
    public void a(WebView webView, com.bytedance.android.monitorV2.entity.e eVar) {
        com.bytedance.android.monitorV2.l.b.b("WebViewMonitorHelper", "handleJSBInfo: " + com.bytedance.android.monitorV2.l.b.a(webView));
        CommonEvent commonEvent = new CommonEvent("jsbPerf");
        commonEvent.k();
        try {
            if (!e()) {
                commonEvent.a(HybridEvent.c.SWITCH_OFF);
                return;
            }
            if (webView == null) {
                commonEvent.a(HybridEvent.c.PARAM_EXCEPTION);
                return;
            }
            if (!this.e.e(webView)) {
                commonEvent.a(HybridEvent.c.SWITCH_OFF);
            } else if (!d().d()) {
                commonEvent.a(HybridEvent.c.SWITCH_OFF);
            } else {
                a(webView, commonEvent, EventTransUtils.a(eVar));
            }
        } catch (Throwable th) {
            commonEvent.a(HybridEvent.c.CATCH_EXCEPTION);
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    public void a(WebView webView, String str, JSONObject jSONObject) {
        com.bytedance.android.monitorV2.l.b.b("WebViewMonitorHelper", "handleNativeInfo: eventTYpe: " + str);
        CommonEvent commonEvent = new CommonEvent(str);
        commonEvent.k();
        try {
            if (!e()) {
                commonEvent.a(HybridEvent.c.SWITCH_OFF);
                return;
            }
            if (webView == null) {
                commonEvent.a(HybridEvent.c.PARAM_EXCEPTION);
            } else if (!this.e.e(webView)) {
                commonEvent.a(HybridEvent.c.SWITCH_OFF);
            } else {
                a(webView, commonEvent, jSONObject);
            }
        } catch (Throwable th) {
            commonEvent.a(HybridEvent.c.CATCH_EXCEPTION);
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    void a(WebView webView, CommonEvent commonEvent, JSONObject jSONObject) {
        this.e.a(webView, commonEvent, jSONObject);
    }

    @Override // com.bytedance.android.monitorV2.webview.a.e
    public void b(WebView webView) {
        com.bytedance.android.monitorV2.l.b.b("WebViewMonitorHelper", "destroy: " + com.bytedance.android.monitorV2.l.b.a(webView));
        if (b() && this.e.f(webView)) {
            return;
        }
        c(webView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(WebView webView) {
        try {
            if (e()) {
                k(webView);
            }
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.a.e
    public void d(WebView webView) {
        com.bytedance.android.monitorV2.l.b.b("WebViewMonitorHelper", "reload: " + com.bytedance.android.monitorV2.l.b.a(webView));
        if (b() && this.e.f(webView)) {
            return;
        }
        e(webView);
    }

    @Override // com.bytedance.android.monitorV2.webview.a.e
    public void f(WebView webView) {
        com.bytedance.android.monitorV2.l.b.b("WebViewMonitorHelper", "goBack: " + com.bytedance.android.monitorV2.l.b.a(webView));
        if (b() && this.e.f(webView)) {
            return;
        }
        g(webView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(WebView webView) {
        try {
            if (e() && this.e.e(webView)) {
                this.e.c(webView);
            }
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.a.e
    public void a(WebView webView, String str) {
        com.bytedance.android.monitorV2.l.b.b("WebViewMonitorHelper", "onPageStarted:" + str);
        if (b() && this.e.f(webView)) {
            return;
        }
        b(webView, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(WebView webView, String str) {
        CommonEvent commonEvent = new CommonEvent("navigationStart");
        try {
            commonEvent.k();
            if (webView == null) {
                return;
            }
            if (!this.e.e(webView)) {
                commonEvent.a(HybridEvent.c.SWITCH_OFF);
            } else {
                commonEvent.getD().a = str;
                a(webView, commonEvent);
            }
        } catch (Throwable th) {
            commonEvent.a(HybridEvent.c.CATCH_EXCEPTION);
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.a.e
    public void c(WebView webView, String str) {
        com.bytedance.android.monitorV2.l.b.b("WebViewMonitorHelper", "onPageFinished: " + str);
        if (b() && this.e.f(webView)) {
            return;
        }
        d(webView, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(WebView webView, String str) {
        try {
            if (this.e.e(webView)) {
                g(webView, str);
            }
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.a.e
    public void a(WebView webView, int i) {
        if (b() && this.e.f(webView)) {
            return;
        }
        b(webView, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(WebView webView, int i) {
        try {
            if (e()) {
                c(webView, i);
            }
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    private void c(WebView webView, int i) {
        if (webView == null) {
            return;
        }
        try {
            if (this.e.e(webView)) {
                this.e.a(webView, i);
            }
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.a.e
    public void e(WebView webView, String str) {
        com.bytedance.android.monitorV2.l.b.b("WebViewMonitorHelper", "onLoadUrl: " + str);
        if (b() && this.e.f(webView)) {
            return;
        }
        f(webView, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(WebView webView, String str) {
        try {
            if (e() && this.e.e(webView) && !str.contains("javascript:")) {
                this.e.a(webView, str);
            }
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.a.a
    public void a(WebView webView, String str, String str2) {
        if (e() && this.e.e(webView)) {
            this.e.a(webView, str, str2);
        }
    }

    private void a(WebView webView, CommonEvent commonEvent) {
        try {
            this.e.a(webView, commonEvent);
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    private void g(WebView webView, String str) {
        try {
            this.e.b(webView, str);
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.a.e
    public void h(WebView webView) {
        com.bytedance.android.monitorV2.l.b.b("WebViewMonitorHelper", "handleViewCreate: " + com.bytedance.android.monitorV2.l.b.a(webView));
        if (b() && this.e.f(webView)) {
            return;
        }
        i(webView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(WebView webView) {
        try {
            if (e() && webView != null) {
                this.e.a(webView);
            }
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    private void k(WebView webView) {
        try {
            this.e.d(webView);
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.webview.a.e
    public void j(WebView webView) {
        com.bytedance.android.monitorV2.l.b.b("WebViewMonitorHelper", webView.getClass().getSimpleName() + " attachToWindow, container: " + ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getClass().getName() + ", isTTWebEnable: " + b());
        if (b() && this.e.f(webView)) {
            return;
        }
        l(webView);
    }

    private void l(WebView webView) {
        try {
            if (e() && webView != null && this.e.e(webView)) {
                this.e.b(webView);
            }
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    @Override // com.bytedance.android.monitorV2.standard.ContainerStandardAction
    public void a(View view, String str, JSONObject jSONObject) {
        if (ZeusTransformUtils.instanceOf(view, WebView.class)) {
            a((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, jSONObject);
        } else {
            com.bytedance.android.monitorV2.l.b.c("WebViewMonitorHelper", "handleNativeInfo: view not match WebView");
        }
    }
}
