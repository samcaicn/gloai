package com.bytedance.android.annie.monitor.web;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.card.web.WebLifecycleCallback;
import com.bytedance.android.annie.service.setting.d;
import com.bytedance.android.monitorV2.webview.m;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;

/* compiled from: AnnieWebMonitorCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u001c\u0010\r\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J.\u0010\u000f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J&\u0010\u0017\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J&\u0010\u001c\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010!\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016J$\u0010\"\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016¨\u0006$"}, d2 = {"Lcom/bytedance/android/annie/monitor/web/AnnieWebMonitorCallback;", "Lcom/bytedance/android/annie/card/web/WebLifecycleCallback;", "()V", "onAttachedToWindow", "", "webView", "Landroid/webkit/WebView;", "onDestroy", "onGoBack", "view", "onLoadUrl", "url", "", "onPageFinished", "Landroid/view/View;", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "isOffline", "", "onProgressChanged", "newProgress", "", "onReceivedError", "request", "Landroid/webkit/WebResourceRequest;", "error", "Landroid/webkit/WebResourceError;", "onReceivedHttpError", "errorResponse", "Landroid/webkit/WebResourceResponse;", "onRelease", "onWebViewCreated", "reload", "shouldInterceptRequest", "Companion", "annie-monitor-web_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.f.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieWebMonitorCallback extends WebLifecycleCallback {

    /* renamed from: b, reason: collision with root package name */
    public static final a f1446b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static boolean f1447c = true;
    private static final g d = h.a((Function0) ZeusTransformUtils.preCheckCast(b.f1448a, Function0.class, "com.byted.broadcast.lite"));

    public AnnieWebMonitorCallback() {
        super(null, 1, null);
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
    public void a(WebView webView) {
        l.d(webView, "webView");
        super.a(webView);
        m.a().h(webView);
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback, com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, String str, Bitmap bitmap, boolean z) {
        if (ZeusTransformUtils.instanceOf(view, WebView.class)) {
            try {
                o.a aVar = o.a;
                m.a().a((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite"), str);
                m.a().a((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite"), "container_version", String.valueOf(190000));
                m.a().a((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite"), "webcast_sdk_version", AnnieEnv.f1249c.e().getD());
                m.a().a((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite"), "use_new_container", "1");
                m.a().a((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite"), "engine_first_open", f1447c ? "yes" : "no");
                Iterator it = f1446b.a().entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    m.a().a((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                }
                f1447c = false;
                o.f(ab.a);
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                o.f(p.a(th));
            }
            super.a(view, str, bitmap, z);
        }
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
    public void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Uri url;
        String path;
        WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, "com.byted.broadcast.lite");
        super.a(webView, webResourceRequest2, webResourceResponse);
        if (Build.VERSION.SDK_INT < 21 || webResourceRequest2 == null || webResourceRequest2.isForMainFrame() || (url = webResourceRequest2.getUrl()) == null || (path = url.getPath()) == null || !n.c(path, "favicon.ico", false, 2, (Object) null)) {
            m.a().a(webView, webResourceRequest2, webResourceResponse);
        }
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
    public void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Uri url;
        String path;
        WebResourceRequest webResourceRequest2 = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(webResourceRequest, WebResourceRequest.class, "com.byted.broadcast.lite");
        super.a(webView, webResourceRequest2, webResourceError);
        if (Build.VERSION.SDK_INT < 21 || webResourceRequest2 == null || webResourceRequest2.isForMainFrame() || (url = webResourceRequest2.getUrl()) == null || (path = url.getPath()) == null || !n.c(path, "favicon.ico", false, 2, (Object) null)) {
            m.a().a(webView, webResourceRequest2, webResourceError);
        }
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback, com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, String str) {
        if (ZeusTransformUtils.instanceOf(view, WebView.class)) {
            super.a(view, str);
            m.a().c((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite"), str);
        }
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
    public void e(WebView webView) {
        super.e(webView);
        m.a().b(webView);
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
    public void a(WebView webView, int i) {
        super.a(webView, i);
        m.a().a(webView, i);
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
    public void d(WebView webView) {
        super.d(webView);
        m.a().j(webView);
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
    public void b(WebView webView) {
        super.b(webView);
        m.a().f(webView);
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
    public void c(WebView webView) {
        super.c(webView);
        m.a().d(webView);
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
    public void c(WebView webView, String str) {
        super.c(webView, str);
        m.a().e(webView, str);
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
    public void a(WebView webView, String str, boolean z) {
        super.a(webView, str, z);
        m.a().a(webView, str, z);
    }

    @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
    public void f(WebView webView) {
        m.a().a(webView);
    }

    /* compiled from: AnnieWebMonitorCallback.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R'\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/monitor/web/AnnieWebMonitorCallback$Companion;", "", "()V", "annieMonitorAbConfig", "", "", "getAnnieMonitorAbConfig", "()Ljava/util/Map;", "annieMonitorAbConfig$delegate", "Lkotlin/Lazy;", "firstOpen", "", "annie-monitor-web_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.f.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, String> a() {
            g gVar = AnnieWebMonitorCallback.d;
            a aVar = AnnieWebMonitorCallback.f1446b;
            return (Map) ZeusTransformUtils.preCheckCast(gVar.a(), Map.class, "com.byted.broadcast.lite");
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: AnnieWebMonitorCallback.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\u0010\u0000\u001aB\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u0001H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.f.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<Map<String, String>> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f1448a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, String> invoke() {
            d<Map<String, String>> dVar = com.bytedance.android.annie.service.setting.a.U;
            l.b(dVar, "AnnieConfigSettingKeys.ANNIE_MONITOR_AB_CONFIG");
            return (Map) ZeusTransformUtils.preCheckCast(dVar.a(), Map.class, "com.byted.broadcast.lite");
        }
    }
}
