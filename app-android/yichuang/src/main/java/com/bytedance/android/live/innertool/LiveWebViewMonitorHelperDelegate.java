package com.bytedance.android.live.innertool;

import android.graphics.Bitmap;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper;
import com.bytedance.android.monitor.d.d;
import com.bytedance.android.monitor.webview.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveWebViewMonitorHelperDelegate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J6\u0010\n\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u0011\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\u0012\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J.\u0010\u0012\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0016J&\u0010\u001a\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010\u001e\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\"\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J$\u0010#\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010$\u001a\u00020%H\u0016J\u001c\u0010&\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J$\u0010'\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\b\u0010(\u001a\u0004\u0018\u00010\f2\u0006\u0010$\u001a\u00020%H\u0016J\u001a\u0010)\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J&\u0010*\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u001a\u0010-\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\u0006\u0010.\u001a\u00020\u000fH\u0016J\u0012\u0010/\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u00100\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\bH\u0016¨\u00061"}, d2 = {"Lcom/bytedance/android/live/innertool/LiveWebViewMonitorHelperDelegate;", "Lcom/bytedance/android/live/browser/webview/monitor/ILiveWebViewMonitorHelperWrapper;", "()V", "buildConfig", "Lcom/bytedance/android/monitor/webview/ITTLiveWebViewMonitorHelper$Config;", "destroy", "", "webView", "Landroid/webkit/WebView;", "goBack", "handleFetchError", "url", "", "method", "statusCode", "", "message", "handleFetchSuccess", "handleRequestError", "webResourceRequest", "Landroid/webkit/WebResourceRequest;", "webResourceError", "Landroid/webkit/WebResourceError;", "errorCode", "errorMessage", "errorUrl", "handleRequestHttpError", "request", "errorResponse", "Landroid/webkit/WebResourceResponse;", "handleViewCreate", "view", "initConfig", "config", "onAttachedToWindow", "onClientOffline", "p2", "", "onLoadUrl", "onOffline", "p1", "onPageFinished", "onPageStarted", "bitmap", "Landroid/graphics/Bitmap;", "onProgressChanged", NotificationCompat.CATEGORY_PROGRESS, "reload", "report", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.innertool.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveWebViewMonitorHelperDelegate implements ILiveWebViewMonitorHelperWrapper {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveWebViewMonitorHelperDelegate f4301a = new LiveWebViewMonitorHelperDelegate();

    private LiveWebViewMonitorHelperDelegate() {
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView) {
        i.a().j(webView);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, int i) {
        i.a().a(webView, i);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, String str) {
        i.a().f(webView, str);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, String str, Bitmap bitmap) {
        i.a().a(webView, str, bitmap);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void b(WebView webView, String str) {
        l.d(str, "url");
        i.a().d(webView, str);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, String str, boolean z) {
        i.a().b(webView, str, z);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void b(WebView webView) {
        i.a().a(webView);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void b(WebView webView, String str, boolean z) {
        i.a().a(webView, str, z);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void c(WebView webView) {
        i.a().n(webView);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void d(WebView webView) {
        i.a().p(webView);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void e(WebView webView) {
        i.a().l(webView);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        i.a().a(webView, (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, "com.byted.broadcast.lite"), webResourceError);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, int i, String str, String str2) {
        i.a().a(webView, i, str, str2);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        i.a().a(webView, (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, "com.byted.broadcast.lite"), webResourceResponse);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void f(WebView webView) {
        i.a().r(webView);
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, String str, String str2, int i, String str3) {
        l.d(str2, "method");
        d dVar = new d();
        dVar.b = str;
        dVar.d = i;
        dVar.e = str3;
        dVar.a = str2;
        i.a().a(webView, dVar);
    }
}
