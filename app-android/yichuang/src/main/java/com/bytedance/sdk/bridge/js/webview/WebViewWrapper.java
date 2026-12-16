package com.bytedance.sdk.bridge.js.webview;

import android.app.Activity;
import android.content.Context;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: WebViewWrapper.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0017J\u001a\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0017J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\fH\u0016J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0002\b\u0014J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\fH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/sdk/bridge/js/webview/WebViewWrapper;", "Lcom/bytedance/sdk/bridge/js/webview/IWebView;", AppConstants.HOST_WEBVIEW, "Landroid/webkit/WebView;", "(Landroid/webkit/WebView;)V", "webviewWeakReference", "Ljava/lang/ref/WeakReference;", "addJavascriptInterface", "", "object", "", "name", "", "evaluateJavascript", "script", "resultCallback", "getActivity", "Landroid/app/Activity;", "getUrl", "getWebView", "getWebView$js_bridge_release", "loadUrl", "url", "js-bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.js.d.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WebViewWrapper implements IWebView {
    private final WeakReference<WebView> a;

    public WebViewWrapper(WebView webView) {
        l.d(webView, AppConstants.HOST_WEBVIEW);
        this.a = new WeakReference<>(webView);
    }

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public Activity getActivity() {
        WebView webView = (WebView) ZeusTransformUtils.preCheckCast(this.a.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context = webView != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        return (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(context, Activity.class) ? context : null, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public String a() {
        WebView webView = (WebView) ZeusTransformUtils.preCheckCast(this.a.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (webView != null) {
            return webView.getUrl();
        }
        return null;
    }

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public void a(String str) {
        l.d(str, "url");
        WebView webView = (WebView) ZeusTransformUtils.preCheckCast(this.a.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public void a(String str, Object obj) {
        l.d(str, "script");
        if (ZeusTransformUtils.instanceOf(obj, ValueCallback.class)) {
            WebView webView = (WebView) ZeusTransformUtils.preCheckCast(this.a.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (webView != null) {
                webView.evaluateJavascript(str, (ValueCallback) ZeusTransformUtils.preCheckCast(obj, ValueCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            return;
        }
        WebView webView2 = (WebView) ZeusTransformUtils.preCheckCast(this.a.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (webView2 != null) {
            webView2.evaluateJavascript(str, null);
        }
    }

    public final WebView b() {
        return (WebView) ZeusTransformUtils.preCheckCast(this.a.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
