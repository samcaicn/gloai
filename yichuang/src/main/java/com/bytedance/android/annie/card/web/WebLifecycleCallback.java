package com.bytedance.android.annie.card.web;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.card.base.IBaseLifecycleCallback;
import com.bytedance.android.annie.log.AnnieLog;
import com.bytedance.android.annie.log.BaseLogModel;
import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.ies.web.jsbridge2.x;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: WebLifecycleCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 a2\u00020\u0001:\u0001aB\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0003J$\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\fH\u0002J\u0012\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J6\u0010\u0016\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0016J&\u0010\u001e\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u001f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010 \u001a\u0004\u0018\u00010\fH\u0016J\b\u0010!\u001a\u00020\bH\u0016J\u0018\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\b2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010(\u001a\u00020\bH\u0016J\u0012\u0010)\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010*\u001a\u00020\bH\u0016J\b\u0010+\u001a\u00020\bH\u0016J\"\u0010,\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010\f2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010/H\u0016J\u0010\u00100\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u001fH\u0016J\b\u00101\u001a\u00020\bH\u0016J\u001c\u00102\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u00010\f2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u00106\u001a\u00020\bH\u0016J\u0012\u00107\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u00108\u001a\u00020\bH\u0016J\b\u00109\u001a\u00020\bH\u0016J\b\u0010:\u001a\u00020\bH\u0016J&\u0010;\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u001f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010<\u001a\u0004\u0018\u00010\fH\u0016J\u001c\u0010=\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u001c\u0010>\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u001c\u0010?\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u001f2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J.\u0010@\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u001f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010C\u001a\u00020\u000eH\u0016J\u001a\u0010D\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010E\u001a\u00020FH\u0016J&\u0010G\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010H\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010KH\u0016J&\u0010L\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010H\u001a\u0004\u0018\u00010I2\b\u0010M\u001a\u0004\u0018\u00010NH\u0016J&\u0010O\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010J\u001a\u0004\u0018\u00010RH\u0016J\u001c\u0010S\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010T\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010U\u001a\u00020\bH\u0016J\u0012\u0010U\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0016J4\u0010V\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020Y0XH\u0016J\u001c\u0010Z\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u001f2\b\u00104\u001a\u0004\u0018\u00010[H\u0016J\u001a\u0010\\\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u001f2\u0006\u0010C\u001a\u00020\u000eH\u0016J\"\u0010\\\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u001f2\u0006\u0010C\u001a\u00020\u000e2\u0006\u0010]\u001a\u00020\fH\u0016J\u0010\u0010^\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u0012\u0010_\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001c\u0010`\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010H\u001a\u0004\u0018\u00010IH\u0016J$\u0010`\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010C\u001a\u00020\u000eH\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0003¨\u0006b"}, d2 = {"Lcom/bytedance/android/annie/card/web/WebLifecycleCallback;", "Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;", "mBaseLifecycle", "(Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;)V", "getMBaseLifecycle", "()Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;", "setMBaseLifecycle", "doUpdateVisitedHistory", "", "view", "Landroid/webkit/WebView;", "url", "", "isReload", "", "logWebLifecycle", "period", "onAttachedToWindow", "webView", "onBeforeGlobalPropsInitialize", "onBeforeInitialPropsInitialize", "onBeforeJsbRegister", "onBeforeLoadRequest", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "type", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "extraParam", "", "", "onBeforeTemplateLoad", "Landroid/view/View;", "path", "onBeforeWebViewCreated", "onBridgeCallback", "data", "Lorg/json/JSONObject;", NotificationCompat.CATEGORY_CALL, "Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "onBridgeInvoke", "onCardLoadStart", "onDestroy", "onEngineLoadEnd", "onEngineLoadStart", "onEvaluateJavascript", "script", "resultCallback", "Landroid/webkit/ValueCallback;", "onFirstScreen", "onGeolocationPermissionsHidePrompt", "onGeolocationPermissionsShowPrompt", "origin", "callback", "Landroid/webkit/GeolocationPermissions$Callback;", "onGlobalPropsInitialized", "onGoBack", "onHideCustomView", "onInitialPropsInitialized", "onJsbRegistered", "onLoadFailed", "reason", "onLoadResource", "onLoadUrl", "onPageFinished", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "isOffline", "onProgressChanged", "newProgress", "", "onReceivedError", "request", "Landroid/webkit/WebResourceRequest;", "error", "Landroid/webkit/WebResourceError;", "onReceivedHttpError", "errorResponse", "Landroid/webkit/WebResourceResponse;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "onReceivedTitle", "title", "onRelease", "onRequestFinish", "performInfo", "", "", "onShowCustomView", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "onTemplateLoaded", "resFrom", "onWebViewCreated", "reload", "shouldInterceptRequest", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.web.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class WebLifecycleCallback implements IBaseLifecycleCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1406a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private IBaseLifecycleCallback f1407b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WebLifecycleCallback() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.card.web.WebLifecycleCallback.<init>():void");
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(x xVar) {
        l.d(xVar, NotificationCompat.CATEGORY_CALL);
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(JSONObject jSONObject, x xVar) {
        l.d(jSONObject, "data");
        l.d(xVar, NotificationCompat.CATEGORY_CALL);
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void b(View view) {
        l.d(view, "view");
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void k() {
    }

    public WebLifecycleCallback(IBaseLifecycleCallback iBaseLifecycleCallback) {
        this.f1407b = (IBaseLifecycleCallback) ZeusTransformUtils.wrapperContextForParams(iBaseLifecycleCallback, IBaseLifecycleCallback.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ WebLifecycleCallback(IBaseLifecycleCallback iBaseLifecycleCallback, int i, g gVar) {
        this((i & 1) != 0 ? (IBaseLifecycleCallback) ZeusTransformUtils.preCheckCast((Object) null, IBaseLifecycleCallback.class, "com.byted.broadcast.lite") : (IBaseLifecycleCallback) ZeusTransformUtils.wrapperContextForParams(iBaseLifecycleCallback, IBaseLifecycleCallback.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view) {
        l.d(view, "hybridView");
        IBaseLifecycleCallback.a.a(this, view);
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, Set<String> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        l.d(view, "hybridView");
        l.d(set2, "stateKeys");
        IBaseLifecycleCallback.a.a(this, view, (Set<String>) set2);
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(boolean z) {
        IBaseLifecycleCallback.a.a(this, z);
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void d() {
        IBaseLifecycleCallback.a.a(this);
    }

    public void a(WebView webView) {
        l.d(webView, "webView");
        if (this.f1407b != null) {
            return;
        }
        a("onWebViewCreated");
        ab abVar = ab.a;
    }

    public void a(WebView webView, String str, boolean z) {
        if (this.f1407b != null) {
            return;
        }
        a("shouldInterceptRequest");
        ab abVar = ab.a;
    }

    public void a(WebView webView, WebResourceRequest webResourceRequest) {
        if (this.f1407b != null) {
            return;
        }
        a("shouldInterceptRequest");
        ab abVar = ab.a;
    }

    public void a(WebView webView, String str) {
        if (this.f1407b != null) {
            return;
        }
        a("onReceivedTitle");
        ab abVar = ab.a;
    }

    public void a(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        if (this.f1407b != null) {
            return;
        }
        a("onShowCustomView");
        ab abVar = ab.a;
    }

    public void m() {
        if (this.f1407b != null) {
            return;
        }
        a("onHideCustomView");
        ab abVar = ab.a;
    }

    public void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        a("onReceivedError");
    }

    public void b(WebView webView, String str) {
        if (this.f1407b != null) {
            return;
        }
        a("onLoadResource");
        ab abVar = ab.a;
    }

    public void a(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (this.f1407b != null) {
            return;
        }
        a("onReceivedHttpError");
        ab abVar = ab.a;
    }

    public void b(WebView webView, String str, boolean z) {
        if (this.f1407b != null) {
            return;
        }
        a("doUpdateVisitedHistory");
        ab abVar = ab.a;
    }

    public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (this.f1407b != null) {
            return;
        }
        a("onReceivedSslError");
        ab abVar = ab.a;
    }

    public void a(WebView webView, int i) {
        if (this.f1407b != null) {
            return;
        }
        a("onProgressChanged");
        ab abVar = ab.a;
    }

    public void b(WebView webView) {
        if (this.f1407b != null) {
            return;
        }
        a("onGoBack");
        ab abVar = ab.a;
    }

    public void c(WebView webView, String str) {
        if (this.f1407b != null) {
            return;
        }
        a("onLoadUrl");
        ab abVar = ab.a;
    }

    public void c(WebView webView) {
        a("reload");
    }

    public void d(WebView webView) {
        if (this.f1407b != null) {
            return;
        }
        a("onAttachedToWindow");
        ab abVar = ab.a;
    }

    public void e(WebView webView) {
        if (this.f1407b != null) {
            return;
        }
        a("onDestory");
        ab abVar = ab.a;
    }

    public void f(WebView webView) {
        if (this.f1407b != null) {
            return;
        }
        a("onRelease");
        ab abVar = ab.a;
    }

    public void l() {
        if (this.f1407b != null) {
            return;
        }
        a("onGeolocationPermissionsHidePrompt");
        ab abVar = ab.a;
    }

    public void a(String str, GeolocationPermissions.Callback callback) {
        if (this.f1407b != null) {
            return;
        }
        a("onGeolocationPermissionsShowPrompt");
        ab abVar = ab.a;
    }

    public void a(String str, ValueCallback<String> valueCallback) {
        if (this.f1407b != null) {
            return;
        }
        a("onEvaluateJavascript");
        ab abVar = ab.a;
    }

    private final void a(String str) {
        AnnieLog.f1429a.b(new BaseLogModel("Annie_Web-Lifecycle", LogLevel.INFO, null, str, 4, null));
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void e() {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.e();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void f() {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.f();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void g() {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.g();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void h() {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.h();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void i() {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.i();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void j() {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.j();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, String str, String str2) {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(view, str, str2);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, boolean z) {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(view, z);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, boolean z, String str) {
        l.d(str, "resFrom");
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(view, z, str);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(annieResType, "resType");
        l.d(bVar, "type");
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(str, annieResType, bVar, map2);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void b(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Long> map) {
        Map<String, Long> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(annieResType, "resType");
        l.d(bVar, "type");
        l.d(map2, "performInfo");
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.b(str, annieResType, bVar, map2);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, String str, Bitmap bitmap, boolean z) {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(view, str, bitmap, z);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a(View view, String str) {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a(view, str);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void a() {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.a();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void b() {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.b();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void c() {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.c();
        }
    }

    @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
    public void b(View view, String str, String str2) {
        IBaseLifecycleCallback iBaseLifecycleCallback = this.f1407b;
        if (iBaseLifecycleCallback != null) {
            iBaseLifecycleCallback.b(view, str, str2);
        }
    }

    /* compiled from: WebLifecycleCallback.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/annie/card/web/WebLifecycleCallback$Companion;", "", "()V", "TAG", "", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
