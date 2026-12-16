package com.bytedance.android.live.browser.mointor;

import android.graphics.Bitmap;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.IInnerToolService;
import com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveWebViewMonitorInnerHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0006\u0010\u0010\u001a\u00020\u0001J\u0012\u0010\u0011\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J6\u0010\u0012\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u0019\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J&\u0010\u001a\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J.\u0010\u001a\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001f\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\u00142\b\u0010!\u001a\u0004\u0018\u00010\u0014H\u0016J&\u0010\"\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010#\u001a\u0004\u0018\u00010\u001c2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010&\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010(\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010*\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J$\u0010+\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010,\u001a\u00020-H\u0016J\u001c\u0010.\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J$\u0010/\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u000f2\b\u00100\u001a\u0004\u0018\u00010\u00142\u0006\u0010,\u001a\u00020-H\u0016J\u001a\u00101\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J&\u00102\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u00103\u001a\u0004\u0018\u000104H\u0016J\u001a\u00105\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u000f2\u0006\u00106\u001a\u00020\u0017H\u0016J\u0012\u00107\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u00108\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u000fH\u0016R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u00069"}, d2 = {"Lcom/bytedance/android/live/browser/mointor/LiveWebViewMonitorInnerHelper;", "Lcom/bytedance/android/live/browser/webview/monitor/ILiveWebViewMonitorHelperWrapper;", "()V", "<set-?>", "Lcom/bytedance/android/live/browser/IInnerToolService;", "innerToolService", "getInnerToolService", "()Lcom/bytedance/android/live/browser/IInnerToolService;", "setInnerToolService", "(Lcom/bytedance/android/live/browser/IInnerToolService;)V", "buildConfig", "Lcom/bytedance/android/monitor/webview/ITTLiveWebViewMonitorHelper$Config;", "destroy", "", "webView", "Landroid/webkit/WebView;", "getInstance", "goBack", "handleFetchError", "url", "", "method", "statusCode", "", "message", "handleFetchSuccess", "handleRequestError", "webResourceRequest", "Landroid/webkit/WebResourceRequest;", "webResourceError", "Landroid/webkit/WebResourceError;", "errorCode", "errorMessage", "errorUrl", "handleRequestHttpError", "request", "errorResponse", "Landroid/webkit/WebResourceResponse;", "handleViewCreate", "view", "initConfig", "config", "onAttachedToWindow", "onClientOffline", "p2", "", "onLoadUrl", "onOffline", "p1", "onPageFinished", "onPageStarted", "bitmap", "Landroid/graphics/Bitmap;", "onProgressChanged", NotificationCompat.CATEGORY_PROGRESS, "reload", "report", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.d.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveWebViewMonitorInnerHelper implements ILiveWebViewMonitorHelperWrapper {

    /* renamed from: a, reason: collision with root package name */
    public static IInnerToolService f2459a;

    /* renamed from: b, reason: collision with root package name */
    public static final LiveWebViewMonitorInnerHelper f2460b;

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView) {
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, int i) {
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, int i, String str, String str2) {
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, String str) {
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, String str, Bitmap bitmap) {
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, String str, String str2, int i, String str3) {
        l.d(str2, "method");
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void a(WebView webView, String str, boolean z) {
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void b(WebView webView) {
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void b(WebView webView, String str) {
        l.d(str, "url");
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void b(WebView webView, String str, boolean z) {
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void c(WebView webView) {
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void d(WebView webView) {
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void e(WebView webView) {
    }

    @Override // com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper
    public void f(WebView webView) {
    }

    static {
        LiveWebViewMonitorInnerHelper liveWebViewMonitorInnerHelper = new LiveWebViewMonitorInnerHelper();
        f2460b = liveWebViewMonitorInnerHelper;
        BrowserServiceImpl.INSTANCE.a().a(liveWebViewMonitorInnerHelper);
    }

    private LiveWebViewMonitorInnerHelper() {
    }

    @Inject
    public final void a(IInnerToolService iInnerToolService) {
        IInnerToolService iInnerToolService2 = (IInnerToolService) ZeusTransformUtils.wrapperContextForParams(iInnerToolService, IInnerToolService.class, "com.byted.broadcast.lite");
        l.d(iInnerToolService2, "<set-?>");
        f2459a = iInnerToolService2;
    }

    public final ILiveWebViewMonitorHelperWrapper a() {
        IInnerToolService iInnerToolService = f2459a;
        if (iInnerToolService == null) {
            l.c("innerToolService");
        }
        ILiveWebViewMonitorHelperWrapper a2 = iInnerToolService.a();
        return a2 != null ? a2 : (ILiveWebViewMonitorHelperWrapper) ZeusTransformUtils.preCheckCast(this, ILiveWebViewMonitorHelperWrapper.class, "com.byted.broadcast.lite");
    }
}
