package com.bytedance.android.live.browser.webview;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.H5Service;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.live.browser.container.HybridContainerManager;
import com.bytedance.android.live.browser.debug.HybridDebugTool;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor;
import com.bytedance.android.live.browser.mointor.LiveWebViewMonitorInnerHelper;
import com.bytedance.android.live.browser.security.SecurityHelper;
import com.bytedance.android.live.browser.utils.GlobalPropsParams;
import com.bytedance.android.live.browser.utils.HybridParamUtil;
import com.bytedance.android.live.browser.webview.view.RoundRectWebView;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.z;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;

/* compiled from: WebViewRecord.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 O2\u00020\u0001:\u0003OPQB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020;H\u0016J\u0012\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?H\u0002J\u0010\u0010@\u001a\u00020=2\u0006\u00103\u001a\u00020\"H\u0016J\u0018\u0010A\u001a\u00020=2\u0006\u0010B\u001a\u00020\"2\u0006\u0010C\u001a\u00020DH\u0016J0\u0010A\u001a\u00020=\"\u0004\b\u0000\u0010E\"\u0004\b\u0001\u0010F2\u0006\u0010B\u001a\u00020\"2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u0002HE\u0012\u0004\u0012\u0002HF0HH\u0016J\b\u0010I\u001a\u00020=H\u0016J\b\u0010J\u001a\u00020=H\u0016J#\u0010K\u001a\u00020=\"\u0004\b\u0000\u0010L2\u0006\u0010M\u001a\u00020\"2\u0006\u0010>\u001a\u0002HLH\u0016¢\u0006\u0002\u0010NR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\u001a@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010'\u001a\u00060(R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R(\u0010.\u001a\u0004\u0018\u00010-2\b\u0010\u000b\u001a\u0004\u0018\u00010-@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0014\u00103\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/bytedance/android/live/browser/webview/WebViewRecord;", "Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "activity", "Landroid/app/Activity;", "pageFinishedListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "pageErrorListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "(Landroid/app/Activity;Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;)V", "getActivity", "()Landroid/app/Activity;", "<set-?>", "Lcom/bytedance/android/live/browser/H5Service;", "h5Service", "getH5Service", "()Lcom/bytedance/android/live/browser/H5Service;", "setH5Service", "(Lcom/bytedance/android/live/browser/H5Service;)V", "hybridView", "Landroid/view/View;", "getHybridView", "()Landroid/view/View;", "jsBridgeManager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "getJsBridgeManager", "()Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "Lcom/bytedance/android/live/browser/IJsBridgeService;", "jsBridgeService", "getJsBridgeService", "()Lcom/bytedance/android/live/browser/IJsBridgeService;", "setJsBridgeService", "(Lcom/bytedance/android/live/browser/IJsBridgeService;)V", "mActivity", "mContainerID", "", "mOfflineStatus", "", "myWebChromeClient", "Lcom/bytedance/android/live/browser/webview/WebViewRecord$MyWebChromeClient;", "myWebViewClient", "Lcom/bytedance/android/live/browser/webview/WebViewRecord$MyWebViewClient;", "getPageErrorListener", "()Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "setPageErrorListener", "(Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;)V", "Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;", "prefetchProcessor", "getPrefetchProcessor", "()Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;", "setPrefetchProcessor", "(Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;)V", "url", "getUrl", "()Ljava/lang/String;", "webView", "Lcom/bytedance/android/live/browser/webview/view/RoundRectWebView;", "getExposedMethodFactory", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeMethodFactory;", "getWebView", "Landroid/webkit/WebView;", "injectionGlobalProps", "", "params", "Lcom/bytedance/android/live/browser/utils/GlobalPropsParams;", "loadUrl", "registerMethod", "name", "provider", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "reload", "sendJsEvent", "T", "eventName", "(Ljava/lang/String;Ljava/lang/Object;)V", "Companion", "MyWebChromeClient", "MyWebViewClient", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.webview.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebViewRecord implements IWebViewRecord {

    /* renamed from: c, reason: collision with root package name */
    public static final a f3251c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public H5Service f3252a;

    /* renamed from: b, reason: collision with root package name */
    public IJsBridgeService f3253b;
    private final RoundRectWebView d;
    private final c e;
    private final b f;
    private Activity g;
    private int h;
    private String i;
    private IPrefetchProcessor j;
    private final IJsBridgeManager k;
    private final Activity l;
    private IBrowserService.c m;

    public WebViewRecord(Activity activity, IBrowserService.d dVar, IBrowserService.c cVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IBrowserService.d dVar2 = (IBrowserService.d) ZeusTransformUtils.wrapperContextForParams(dVar, IBrowserService.d.class, "com.byted.broadcast.lite");
        IBrowserService.c cVar2 = (IBrowserService.c) ZeusTransformUtils.wrapperContextForParams(cVar, IBrowserService.c.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        Activity wrapperContext2Activity = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
        this.l = wrapperContext2Activity;
        this.m = cVar2;
        c cVar3 = new c(this, dVar2);
        this.e = cVar3;
        b bVar = new b();
        this.f = bVar;
        this.g = ZeusTransformUtils.wrapperContext2Activity(wrapperContext2Activity, "com.byted.broadcast.lite");
        this.i = HybridContainerManager.f2404a.a();
        BrowserServiceImpl.INSTANCE.a().c().a(this);
        k.a();
        RoundRectWebView roundRectWebView = new RoundRectWebView((Context) ZeusTransformUtils.preCheckCast(wrapperContext2Activity, Context.class, "com.byted.broadcast.lite"));
        this.d = roundRectWebView;
        k.a(wrapperContext2Activity.getClass().getName());
        roundRectWebView.setHorizontalScrollBarEnabled(false);
        roundRectWebView.setVerticalScrollBarEnabled(false);
        if (Build.VERSION.SDK_INT >= 21) {
            WebSettings settings = roundRectWebView.getSettings();
            kotlin.jvm.internal.l.b(settings, "webView.settings");
            settings.setMixedContentMode(2);
        }
        H5Service h5Service = this.f3252a;
        if (h5Service == null) {
            kotlin.jvm.internal.l.c("h5Service");
        }
        h5Service.a().a((WebView) ZeusTransformUtils.preCheckCast(roundRectWebView, WebView.class, "com.byted.broadcast.lite"));
        IJsBridgeService iJsBridgeService = this.f3253b;
        if (iJsBridgeService == null) {
            kotlin.jvm.internal.l.c("jsBridgeService");
        }
        this.k = iJsBridgeService.a(wrapperContext2Activity, (WebView) ZeusTransformUtils.preCheckCast(roundRectWebView, WebView.class, "com.byted.broadcast.lite"), (WebViewClient) ZeusTransformUtils.preCheckCast(cVar3, WebViewClient.class, "com.byted.broadcast.lite"), (WebChromeClient) ZeusTransformUtils.preCheckCast(bVar, WebChromeClient.class, "com.byted.broadcast.lite"), 1);
        IPrefetchProcessor iPrefetchProcessor = this.j;
        if (iPrefetchProcessor != null) {
            iPrefetchProcessor.a(getK());
        }
        bVar.a(getK());
        z b2 = getK().b();
        cVar3.a(b2 != null ? b2.a() : null);
        f.a((Context) ZeusTransformUtils.preCheckCast(wrapperContext2Activity, Context.class, "com.byted.broadcast.lite")).a(true).a((WebView) ZeusTransformUtils.preCheckCast(roundRectWebView, WebView.class, "com.byted.broadcast.lite"));
        if (Build.VERSION.SDK_INT < 19 || !com.bytedance.android.livesdk.utils.k.a()) {
            return;
        }
        WebView.setWebContentsDebuggingEnabled(true);
    }

    /* renamed from: getActivity, reason: from getter */
    public final Activity getL() {
        return this.l;
    }

    /* renamed from: g, reason: from getter */
    public final IBrowserService.c getM() {
        return this.m;
    }

    @Inject
    public final void a(H5Service h5Service) {
        kotlin.jvm.internal.l.d(h5Service, "<set-?>");
        this.f3252a = h5Service;
    }

    @Inject
    public final void a(IJsBridgeService iJsBridgeService) {
        IJsBridgeService iJsBridgeService2 = (IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iJsBridgeService2, "<set-?>");
        this.f3253b = iJsBridgeService2;
    }

    @Inject
    public final void a(IPrefetchProcessor iPrefetchProcessor) {
        this.j = (IPrefetchProcessor) ZeusTransformUtils.wrapperContextForParams(iPrefetchProcessor, IPrefetchProcessor.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.hybrid.IHybridComponent
    public String b() {
        String url = this.d.getUrl();
        return url != null ? url : "";
    }

    @Override // com.bytedance.android.live.hybrid.IHybridComponent
    public View c() {
        return (View) ZeusTransformUtils.preCheckCast(this.d, View.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.hybrid.IHybridComponent
    /* renamed from: d, reason: from getter */
    public IJsBridgeManager getK() {
        return this.k;
    }

    @Override // com.bytedance.android.live.browser.webview.IWebViewRecord
    public WebView a() {
        return (WebView) ZeusTransformUtils.preCheckCast(this.d, WebView.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0086 A[EDGE_INSN: B:34:0x0086->B:11:0x0086 BREAK  A[LOOP:0: B:25:0x004b->B:35:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[LOOP:0: B:25:0x004b->B:35:?, LOOP_END, SYNTHETIC] */
    @Override // com.bytedance.android.live.hybrid.IHybridComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r11) {
        /*
            r10 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.d(r11, r0)
            android.net.Uri r1 = android.net.Uri.parse(r11)
            java.lang.String r2 = "Uri.parse(url)"
            kotlin.jvm.internal.l.b(r1, r2)
            java.lang.String r1 = r1.getHost()
            r2 = 0
            r3 = 0
            java.lang.String r4 = "com.byted.broadcast.lite"
            if (r1 == 0) goto L9f
            com.bytedance.android.live.browser.q r5 = r10.f3253b
            if (r5 != 0) goto L22
            java.lang.String r6 = "jsBridgeService"
            kotlin.jvm.internal.l.c(r6)
        L22:
            java.util.List r5 = r5.a()
            java.lang.Class<java.lang.Iterable> r6 = java.lang.Iterable.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r4)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.lang.Class<java.util.Collection> r6 = java.util.Collection.class
            boolean r6 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r5, r6)
            r7 = 1
            if (r6 == 0) goto L47
            java.lang.Class<java.util.Collection> r6 = java.util.Collection.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r4)
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L47
        L45:
            r7 = 0
            goto L86
        L47:
            java.util.Iterator r5 = r5.iterator()
        L4b:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L45
            java.lang.Object r6 = r5.next()
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r8, r4)
            java.lang.String r6 = (java.lang.String) r6
            boolean r8 = kotlin.jvm.internal.l.a(r1, r6)
            if (r8 != 0) goto L83
            java.lang.String r8 = "host"
            kotlin.jvm.internal.l.b(r1, r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r9 = 46
            r8.append(r9)
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            r8 = 2
            boolean r6 = kotlin.e.n.b(r1, r6, r3, r8, r2)
            if (r6 == 0) goto L81
            goto L83
        L81:
            r6 = 0
            goto L84
        L83:
            r6 = 1
        L84:
            if (r6 == 0) goto L4b
        L86:
            if (r7 == 0) goto L89
            goto L8a
        L89:
            r1 = r2
        L8a:
            if (r1 == 0) goto L9f
            java.lang.Class<com.bytedance.android.livehostapi.platform.IHostWebView> r1 = com.bytedance.android.livehostapi.platform.IHostWebView.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.m.e.a(r1)
            java.lang.Class<com.bytedance.android.livehostapi.platform.IHostWebView> r5 = com.bytedance.android.livehostapi.platform.IHostWebView.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r5, r4)
            com.bytedance.android.livehostapi.platform.IHostWebView r1 = (com.bytedance.android.livehostapi.platform.IHostWebView) r1
            java.util.Map r1 = r1.getHeaderMap(r11)
            goto La0
        L9f:
            r1 = r2
        La0:
            com.bytedance.android.live.browser.webview.view.RoundRectWebView r5 = r10.d
            java.lang.Class<android.webkit.WebView> r6 = android.webkit.WebView.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r4)
            android.webkit.WebView r5 = (android.webkit.WebView) r5
            com.bytedance.android.live.browser.webview.util.c.a(r11, r5, r1)
            com.bytedance.android.live.browser.webview.view.RoundRectWebView r1 = r10.d     // Catch: java.lang.Exception -> Lbd
            java.lang.Class<android.webkit.WebView> r5 = android.webkit.WebView.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r5, r4)     // Catch: java.lang.Exception -> Lbd
            android.webkit.WebView r1 = (android.webkit.WebView) r1     // Catch: java.lang.Exception -> Lbd
            java.lang.String r5 = "live/business-start"
            com.bytedance.android.live.browser.webview.util.c.a(r1, r5, r2)     // Catch: java.lang.Exception -> Lbd
            goto Le8
        Lbd:
            r1 = move-exception
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.Class<java.util.Map> r5 = java.util.Map.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r4)
            java.util.Map r2 = (java.util.Map) r2
            r2.put(r0, r11)
            java.lang.String r11 = r1.toString()
            java.lang.String r0 = "error_detail"
            r2.put(r0, r11)
            java.lang.String r11 = "position"
            java.lang.String r0 = "banner_business_start"
            r2.put(r11, r0)
            java.lang.String r11 = "webview_destroy_exception"
            java.lang.String r11 = com.bytedance.android.live.core.monitor.e.b(r11)
            com.bytedance.android.live.core.monitor.f.a(r11, r3, r2)
        Le8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.webview.WebViewRecord.a(java.lang.String):void");
    }

    @Override // com.bytedance.android.live.hybrid.IHybridComponent
    public <P, R> void a(String str, com.bytedance.ies.web.jsbridge2.f<P, R> fVar) {
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(fVar, "method");
        getK().a(str, (com.bytedance.ies.web.jsbridge2.f) fVar);
    }

    @Override // com.bytedance.android.live.hybrid.IHybridComponent
    public void a(String str, e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(bVar2, "provider");
        getK().a(str, bVar2);
    }

    @Override // com.bytedance.android.live.browser.jsbridge.e
    public <T> void a(String str, T t) {
        kotlin.jvm.internal.l.d(str, "eventName");
        if (getK().a().c()) {
            return;
        }
        getK().a().a(str, t);
    }

    @Override // com.bytedance.android.live.hybrid.IHybridComponent
    public void e() {
        getK().c();
        try {
            com.bytedance.android.live.browser.webview.util.c.a((WebView) ZeusTransformUtils.preCheckCast(this.d, WebView.class, "com.byted.broadcast.lite"), "live/business-end", (ValueCallback<String>) null);
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_WEBVIEW_RELEASE_WHEN_DESTROY;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…VIEW_RELEASE_WHEN_DESTROY");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…ELEASE_WHEN_DESTROY.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.d.destroy();
            }
        } catch (Exception e) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("url", this.d.getUrl());
            map.put("error_detail", e.toString());
            com.bytedance.android.live.core.monitor.f.a(com.bytedance.android.live.core.monitor.e.b("webview_destroy_exception"), 0, (Map<String, Object>) map);
        }
    }

    @Override // com.bytedance.android.live.hybrid.IHybridComponent
    public void f() {
        this.d.reload();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(GlobalPropsParams globalPropsParams) {
        if (this.d == null) {
            com.bytedance.android.live.core.b.a.c("WebViewRecord", "injectionGlobalProps: webView is null");
            return;
        }
        String str = "javascript:window.__globalProps=" + HybridParamUtil.b((Object) globalPropsParams);
        if (Build.VERSION.SDK_INT >= 19) {
            com.bytedance.android.live.core.b.a.c("WebViewRecord", "injectionGlobalProps: evaluateJavascript");
            this.d.evaluateJavascript(str, null);
        } else {
            com.bytedance.android.live.core.b.a.c("WebViewRecord", "injectionGlobalProps: loadUrl");
            this.d.loadUrl(str);
        }
    }

    /* compiled from: WebViewRecord.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J&\u0010\u0011\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J(\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0010H\u0016J&\u0010\u0014\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J&\u0010\u001c\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0017J\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001c\u0010 \u001a\u00020!2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/live/browser/webview/WebViewRecord$MyWebViewClient;", "Lcom/bytedance/ies/web/jsbridge/IESWebViewClient;", "mLoadListener", "Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "(Lcom/bytedance/android/live/browser/webview/WebViewRecord;Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;)V", "RETRY_MAX_TIME", "", "mOnEndTime", "", "mOnStartTime", "retryCount", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onReceivedError", "errorCode", "description", "failingUrl", "request", "Landroid/webkit/WebResourceRequest;", "error", "Landroid/webkit/WebResourceError;", "onReceivedHttpError", "errorResponse", "Landroid/webkit/WebResourceResponse;", "shouldInterceptRequest", "shouldOverrideUrlLoading", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.l$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private final class c extends com.bytedance.ies.web.a.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ WebViewRecord f3255a;

        /* renamed from: b, reason: collision with root package name */
        private final int f3256b;

        /* renamed from: c, reason: collision with root package name */
        private long f3257c;
        private long d;
        private final IBrowserService.d e;

        public c(WebViewRecord webViewRecord, IBrowserService.d dVar) {
            IBrowserService.d dVar2 = (IBrowserService.d) ZeusTransformUtils.wrapperContextForParams(dVar, IBrowserService.d.class, "com.byted.broadcast.lite");
            this.f3255a = webViewRecord;
            this.e = dVar2;
            this.f3256b = 1;
        }

        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            WebResourceResponse a2;
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, "com.byted.broadcast.lite"))) {
                SettingKey settingKey = LiveConfigSettingKeys.WEB_OFFLINE_ENABLED;
                kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.WEB_OFFLINE_ENABLED");
                Object value = settingKey.getValue();
                kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.WEB_OFFLINE_ENABLED.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && HybridDebugTool.f2434a.b() && (a2 = com.bytedance.android.livesdk.r.b.a.a(view, url)) != null) {
                    if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("text/html", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(a2.getMimeType(), CharSequence.class, "com.byted.broadcast.lite"))) {
                        this.f3255a.h = 1;
                    }
                    return a2;
                }
            }
            WebResourceResponse a3 = com.bytedance.android.live.browser.offline.c.f2473a.a(url, view);
            return a3 != null ? a3 : super.shouldInterceptRequest(view, url);
        }

        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            String lowerCase;
            if (super.shouldOverrideUrlLoading(view, url)) {
                return true;
            }
            try {
                Uri parse = Uri.parse(url);
                kotlin.jvm.internal.l.b(parse, "uri");
                if (parse.getScheme() == null) {
                    lowerCase = "";
                } else {
                    String scheme = parse.getScheme();
                    if (scheme == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    kotlin.jvm.internal.l.b(scheme, "uri.scheme!!");
                    if (scheme == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    lowerCase = scheme.toLowerCase();
                    kotlin.jvm.internal.l.c(lowerCase, "(this as java.lang.String).toLowerCase()");
                }
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(lowerCase, CharSequence.class, "com.byted.broadcast.lite")) && !kotlin.jvm.internal.l.a("about", lowerCase) && !kotlin.jvm.internal.l.a(lowerCase, "https") && !kotlin.jvm.internal.l.a(lowerCase, "http")) {
                    com.bytedance.android.livesdk.schema.interfaces.b actionHandler = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).actionHandler();
                    if (view == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    return actionHandler.handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), url);
                }
                return false;
            } catch (Exception e) {
                Logger.w("TAG", "view url " + url + " exception: " + e);
                return false;
            }
        }

        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            kotlin.jvm.internal.l.d(view, "view");
            kotlin.jvm.internal.l.d(description, "description");
            kotlin.jvm.internal.l.d(failingUrl, "failingUrl");
            super.onReceivedError(view, errorCode, description, failingUrl);
            if (Build.VERSION.SDK_INT >= 23) {
                return;
            }
            String str = "errorCode:" + errorCode + " description:" + description;
            IBrowserService.c m = this.f3255a.getM();
            if (m != null) {
                m.onReceiveError((WebView) ZeusTransformUtils.preCheckCast(this.f3255a.d, WebView.class, "com.byted.broadcast.lite"), this.f3255a.b(), str);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0054, code lost:
        
            if (r5 != null) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onReceivedError(android.webkit.WebView r5, android.webkit.WebResourceRequest r6, android.webkit.WebResourceError r7) {
            /*
                r4 = this;
                java.lang.Class<android.webkit.WebResourceRequest> r0 = android.webkit.WebResourceRequest.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                android.webkit.WebResourceRequest r6 = (android.webkit.WebResourceRequest) r6
                super.onReceivedError(r5, r6, r7)
                int r5 = android.os.Build.VERSION.SDK_INT
                r0 = 23
                if (r5 < r0) goto L78
                if (r6 == 0) goto L78
                android.net.Uri r5 = r6.getUrl()
                if (r5 == 0) goto L78
                java.lang.String r5 = r5.toString()
                if (r5 == 0) goto L78
                com.bytedance.android.live.browser.webview.l r6 = r4.f3255a
                java.lang.String r6 = r6.b()
                r0 = 0
                r2 = 2
                r3 = 0
                boolean r5 = kotlin.e.n.b(r5, r6, r0, r2, r3)
                r6 = 1
                if (r5 != r6) goto L78
                if (r7 == 0) goto L57
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r6 = "errorCode:"
                r5.append(r6)
                int r6 = r7.getErrorCode()
                r5.append(r6)
                java.lang.String r6 = "  description:"
                r5.append(r6)
                java.lang.CharSequence r6 = r7.getDescription()
                r5.append(r6)
                java.lang.String r5 = r5.toString()
                if (r5 == 0) goto L57
                goto L59
            L57:
                java.lang.String r5 = ""
            L59:
                com.bytedance.android.live.browser.webview.l r6 = r4.f3255a
                com.bytedance.android.live.browser.IBrowserService$c r6 = r6.getM()
                if (r6 == 0) goto L78
                com.bytedance.android.live.browser.webview.l r7 = r4.f3255a
                com.bytedance.android.live.browser.webview.view.RoundRectWebView r7 = com.bytedance.android.live.browser.webview.WebViewRecord.b(r7)
                java.lang.Class<android.webkit.WebView> r0 = android.webkit.WebView.class
                java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r1)
                android.webkit.WebView r7 = (android.webkit.WebView) r7
                com.bytedance.android.live.browser.webview.l r0 = r4.f3255a
                java.lang.String r0 = r0.b()
                r6.onReceiveError(r7, r0, r5)
            L78:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.webview.WebViewRecord.c.onReceivedError(android.webkit.WebView, android.webkit.WebResourceRequest, android.webkit.WebResourceError):void");
        }

        public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
            Uri url;
            String uri;
            WebResourceRequest webResourceRequest = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(request, WebResourceRequest.class, "com.byted.broadcast.lite");
            super.onReceivedHttpError(view, webResourceRequest, errorResponse);
            Integer valueOf = errorResponse != null ? Integer.valueOf(errorResponse.getStatusCode()) : null;
            if (valueOf == null || valueOf.intValue() != 404 || Build.VERSION.SDK_INT < 23 || webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (uri = url.toString()) == null || !kotlin.e.n.b(uri, this.f3255a.b(), false, 2, (Object) null)) {
                return;
            }
            String str = "http error:" + errorResponse.getStatusCode();
            IBrowserService.c m = this.f3255a.getM();
            if (m != null) {
                m.onReceiveError((WebView) ZeusTransformUtils.preCheckCast(this.f3255a.d, WebView.class, "com.byted.broadcast.lite"), this.f3255a.b(), str);
            }
        }

        public void onPageFinished(WebView view, String url) {
            kotlin.jvm.internal.l.d(url, "url");
            super.onPageFinished(view, url);
            LiveWebViewMonitorInnerHelper.f2460b.a().b(view, url);
            if (view != null) {
                IBrowserService.d dVar = this.e;
                if (dVar != null) {
                    dVar.onPageFinished(view, url);
                }
                this.d = System.currentTimeMillis();
            }
        }

        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            this.f3257c = System.currentTimeMillis();
            SecurityHelper.a(view, url);
            super.onPageStarted(view, url, favicon);
            GlobalPropsParams a2 = HybridParamUtil.a((Context) ZeusTransformUtils.preCheckCast((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f3255a.g, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), null, true, url);
            if (a2 != null) {
                if (url != null) {
                    a2.h(url);
                }
                a2.b(this.f3255a.h);
                a2.i(this.f3255a.i);
            }
            this.f3255a.a(a2);
            LiveWebViewMonitorInnerHelper.f2460b.a().a(view, url, favicon);
        }
    }

    /* compiled from: WebViewRecord.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\u001c\u0010\r\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\nH\u0016J\u001c\u0010\u0015\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u0017H\u0016J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u001aR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/browser/webview/WebViewRecord$MyWebChromeClient;", "Landroid/webkit/WebChromeClient;", "()V", "jsBridgeManager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "onConsoleMessage", "", "message", "", "lineNumnber", "", "sourceID", "onGeolocationPermissionsHidePrompt", "onGeolocationPermissionsShowPrompt", "origin", "callback", "Landroid/webkit/GeolocationPermissions$Callback;", "onProgressChanged", "view", "Landroid/webkit/WebView;", NotificationCompat.CATEGORY_PROGRESS, "onShowCustomView", "Landroid/view/View;", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "setJsBridgeManager", "manager", "setJsBridgeManager$livehybrid_impl_release", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.l$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static final class b extends WebChromeClient {

        /* renamed from: a, reason: collision with root package name */
        private IJsBridgeManager f3254a;

        @Override // android.webkit.WebChromeClient
        public void onConsoleMessage(String message, int lineNumnber, String sourceID) {
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int progress) {
            super.onProgressChanged(view, progress);
            LiveWebViewMonitorInnerHelper.f2460b.a().a(view, progress);
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String origin, GeolocationPermissions.Callback callback) {
            GeolocationPermissions.Callback callback2 = (GeolocationPermissions.Callback) ZeusTransformUtils.wrapperContextForParams(callback, GeolocationPermissions.Callback.class, "com.byted.broadcast.lite");
            IJsBridgeManager iJsBridgeManager = this.f3254a;
            if (iJsBridgeManager != null) {
                if (iJsBridgeManager == null) {
                    kotlin.jvm.internal.l.a();
                }
                iJsBridgeManager.a(origin, callback2);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsHidePrompt() {
            IJsBridgeManager iJsBridgeManager = this.f3254a;
            if (iJsBridgeManager != null) {
                if (iJsBridgeManager == null) {
                    kotlin.jvm.internal.l.a();
                }
                iJsBridgeManager.d();
            }
        }

        public final void a(IJsBridgeManager iJsBridgeManager) {
            IJsBridgeManager iJsBridgeManager2 = (IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(iJsBridgeManager2, "manager");
            this.f3254a = iJsBridgeManager2;
        }
    }

    /* compiled from: WebViewRecord.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/browser/webview/WebViewRecord$Companion;", "", "()V", "TAG", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
