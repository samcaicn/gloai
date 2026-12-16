package com.bytedance.android.annie.card.web;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.os.EnvironmentCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.d.subscribe.GsonUtil;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.card.base.BaseHybridComponent;
import com.bytedance.android.annie.card.base.IBaseLifecycleCallback;
import com.bytedance.android.annie.card.base.IRequestInterceptor;
import com.bytedance.android.annie.card.web.WebViewFactory;
import com.bytedance.android.annie.card.web.base.IRoundRectHandler;
import com.bytedance.android.annie.card.web.base.IScrollChangeHandler;
import com.bytedance.android.annie.card.web.base.ISecLinkHandler;
import com.bytedance.android.annie.card.web.base.PermissionUtil;
import com.bytedance.android.annie.card.web.base.WebSettingManager;
import com.bytedance.android.annie.card.web.base.WebViewUtil;
import com.bytedance.android.annie.card.web.resource.WebResourceMonitorCallback;
import com.bytedance.android.annie.card.web.resource.WebResourceProvider;
import com.bytedance.android.annie.card.web.security.SecurityHelper;
import com.bytedance.android.annie.param.AnnieContext;
import com.bytedance.android.annie.param.AnnieParamHelper;
import com.bytedance.android.annie.param.GlobalPropsParams;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.scheme.vo.BaseHybridParamVo;
import com.bytedance.android.annie.scheme.vo.CardParamVo;
import com.bytedance.android.annie.scheme.vo.WebHybridParamVo;
import com.bytedance.android.annie.service.monitor.ComponentMonitorProvider;
import com.bytedance.android.annie.service.pia.IPiaService;
import com.bytedance.android.annie.service.prefetch.PrefetchService;
import com.bytedance.android.annie.service.scheme.AnnieSchemeHandlerService;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.common.util.HoneyCombV11Compat;
import com.bytedance.ies.web.jsbridge2.s;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.o;
import kotlin.p;

/* compiled from: WebComponent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 ^2\u00020\u0001:\u0003\\]^B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u00100\u001a\u00020\u000eH\u0016J\b\u00101\u001a\u000202H\u0016J\u001a\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00162\b\u00106\u001a\u0004\u0018\u00010\u0016H\u0002J\b\u00107\u001a\u00020%H\u0002J\b\u00108\u001a\u00020\u000bH\u0016J\n\u00109\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010:\u001a\u00020;H\u0002J\n\u0010<\u001a\u0004\u0018\u00010=H\u0016J\b\u0010>\u001a\u000202H\u0016J\b\u0010?\u001a\u00020@H\u0016J\b\u0010A\u001a\u000202H\u0002J*\u0010B\u001a\u0002022\b\u00105\u001a\u0004\u0018\u00010\u00162\u0016\u0010C\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0015H\u0016J\u0006\u0010D\u001a\u000202J\u0006\u0010E\u001a\u000202J\b\u0010F\u001a\u000202H\u0016J\b\u0010G\u001a\u000202H\u0016J\u0010\u0010H\u001a\u0002022\u0006\u0010I\u001a\u00020\u0007H\u0016J\b\u0010J\u001a\u000202H\u0016J\u0010\u0010K\u001a\u0002022\u0006\u0010L\u001a\u00020!H\u0016J\u0010\u0010M\u001a\u0002022\u0006\u0010N\u001a\u00020OH\u0016J(\u0010M\u001a\u0002022\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u00020O2\u0006\u0010R\u001a\u00020O2\u0006\u0010S\u001a\u00020OH\u0016J\u001e\u0010T\u001a\u0002022\u0014\u0010U\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0015H\u0016J\u0010\u0010V\u001a\u0002022\u0006\u0010W\u001a\u00020\u0005H\u0016J\u0018\u0010X\u001a\u0002022\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020ZH\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0012\u001a\u0004\b*\u0010+R\u001b\u0010-\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u0012\u001a\u0004\b.\u0010\u0010¨\u0006_"}, d2 = {"Lcom/bytedance/android/annie/card/web/WebComponent;", "Lcom/bytedance/android/annie/card/base/BaseHybridComponent;", "mContext", "Landroid/content/Context;", "mCardParamVo", "Lcom/bytedance/android/annie/scheme/vo/CardParamVo;", "mInitializeLifecycle", "Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;", "monitorProvider", "Lcom/bytedance/android/annie/service/monitor/ComponentMonitorProvider;", "annieContext", "Lcom/bytedance/android/annie/param/AnnieContext;", "(Landroid/content/Context;Lcom/bytedance/android/annie/scheme/vo/CardParamVo;Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;Lcom/bytedance/android/annie/service/monitor/ComponentMonitorProvider;Lcom/bytedance/android/annie/param/AnnieContext;)V", "disableForestCdn", "", "getDisableForestCdn", "()Z", "disableForestCdn$delegate", "Lkotlin/Lazy;", "mClearHistory", "mInitData", "", "", "", "mInjectJs", "mIsFirstLoad", "mIsOffline", "mJSBridgeManger", "Lcom/bytedance/android/annie/bridge/JSBridgeManager;", "mLifecycleCallbacks", "", "Lcom/bytedance/android/annie/card/web/WebLifecycleCallback;", "mScrollChangeListener", "Lcom/bytedance/android/annie/api/card/IHybridComponent$IOnScrollChangeListener;", "mWebChromeClient", "Landroid/webkit/WebChromeClient;", "mWebView", "Landroid/webkit/WebView;", "mWebViewClient", "Landroid/webkit/WebViewClient;", "resourceProvider", "Lcom/bytedance/android/annie/card/web/resource/WebResourceProvider;", "getResourceProvider", "()Lcom/bytedance/android/annie/card/web/resource/WebResourceProvider;", "resourceProvider$delegate", "useForest", "getUseForest", "useForest$delegate", "canGoBack", ILivePushWrapper.ClickTypeWrapper.CLOSE, "", "createInjectJs", "Lcom/bytedance/android/annie/card/web/InjectDataHolder;", "url", "scheme", "createWebView", "getAnnieContext", "getJSBridgeManger", "getQueryItems", "Lcom/google/gson/JsonObject;", "getView", "Landroid/view/View;", "goBack", "hybridType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "injectGlobalProps", "load", "renderData", "onDestory", "onHideCustomView", "onPause", "onResume", "registerLifecycleCallback", "callback", "release", "setOnScrollChangeListener", "l", "setRadius", "radius", "", "topLeft", "topRight", "bottomRight", "bottomLeft", "updateData", "data", "updateHybridParams", "params", "updateScreenMetrics", "width", "", "height", "AnnieWebChromeClient", "AnnieWebViewClient", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.web.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebComponent extends BaseHybridComponent {

    /* renamed from: b, reason: collision with root package name */
    public static final c f1389b = new c(null);

    /* renamed from: c, reason: collision with root package name */
    private final WebView f1390c;
    private final JSBridgeManager d;
    private final WebViewClient e;
    private final WebChromeClient f;
    private boolean g;
    private boolean h;
    private final List<WebLifecycleCallback> i;
    private IHybridComponent.d j;
    private boolean k;
    private String l;
    private final kotlin.g m;
    private final kotlin.g n;
    private final kotlin.g o;
    private Map<String, ? extends Object> p;
    private final Context q;
    private CardParamVo r;
    private final IBaseLifecycleCallback s;
    private final ComponentMonitorProvider t;
    private final AnnieContext u;

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean k() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.m.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.n.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebResourceProvider m() {
        return (WebResourceProvider) ZeusTransformUtils.preCheckCast(this.o.a(), WebResourceProvider.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void a(int i, int i2) {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(Map<String, ? extends Object> map) {
        l.d((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), "data");
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void d() {
    }

    /* compiled from: WebComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e extends m implements Function0<Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final e f1402a = new e();

        e() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        public final boolean a() {
            return ResourceLoaderHelper.f1522a.a();
        }
    }

    /* compiled from: WebComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g extends m implements Function0<Boolean> {
        g() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        public final boolean a() {
            BaseHybridParamVo commonHybridParam;
            WebHybridParamVo f1562b = WebComponent.this.r.getF1562b();
            return ResourceLoaderHelper.a((f1562b == null || (commonHybridParam = f1562b.getCommonHybridParam()) == null) ? null : commonHybridParam.getUrl());
        }
    }

    public WebComponent(Context context, CardParamVo cardParamVo, IBaseLifecycleCallback iBaseLifecycleCallback, ComponentMonitorProvider componentMonitorProvider, AnnieContext annieContext) {
        BaseHybridParamVo commonHybridParam;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IBaseLifecycleCallback iBaseLifecycleCallback2 = (IBaseLifecycleCallback) ZeusTransformUtils.wrapperContextForParams(iBaseLifecycleCallback, IBaseLifecycleCallback.class, "com.byted.broadcast.lite");
        ComponentMonitorProvider componentMonitorProvider2 = (ComponentMonitorProvider) ZeusTransformUtils.wrapperContextForParams(componentMonitorProvider, ComponentMonitorProvider.class, "com.byted.broadcast.lite");
        l.d(context2, "mContext");
        l.d(cardParamVo, "mCardParamVo");
        l.d(iBaseLifecycleCallback2, "mInitializeLifecycle");
        l.d(componentMonitorProvider2, "monitorProvider");
        l.d(annieContext, "annieContext");
        this.q = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.r = cardParamVo;
        this.s = iBaseLifecycleCallback2;
        this.t = componentMonitorProvider2;
        this.u = annieContext;
        this.d = new JSBridgeManager();
        this.e = (WebViewClient) ZeusTransformUtils.preCheckCast(new b(), WebViewClient.class, "com.byted.broadcast.lite");
        this.f = (WebChromeClient) ZeusTransformUtils.preCheckCast(new a(), WebChromeClient.class, "com.byted.broadcast.lite");
        this.g = true;
        this.h = true;
        this.i = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.l = "";
        this.m = h.a((Function0) ZeusTransformUtils.preCheckCast(new g(), Function0.class, "com.byted.broadcast.lite"));
        this.n = h.a((Function0) ZeusTransformUtils.preCheckCast(e.f1402a, Function0.class, "com.byted.broadcast.lite"));
        this.o = h.a((Function0) ZeusTransformUtils.preCheckCast(new f(), Function0.class, "com.byted.broadcast.lite"));
        a(iBaseLifecycleCallback2);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(componentMonitorProvider2.a(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            a((IBaseLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), IBaseLifecycleCallback.class, "com.byted.broadcast.lite"));
        }
        if (k()) {
            a((IBaseLifecycleCallback) ZeusTransformUtils.preCheckCast(new WebResourceMonitorCallback(l()), IBaseLifecycleCallback.class, "com.byted.broadcast.lite"));
        }
        WebView n = n();
        this.f1390c = n;
        n.setWebViewClient(this.e);
        n.setWebChromeClient(this.f);
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it2.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).e();
        }
        WebHybridParamVo f1562b = this.r.getF1562b();
        String url = (f1562b == null || (commonHybridParam = f1562b.getCommonHybridParam()) == null) ? null : commonHybridParam.getUrl();
        JSBridgeManager jSBridgeManager = this.d;
        IHybridComponent iHybridComponent = (IHybridComponent) ZeusTransformUtils.preCheckCast(this, IHybridComponent.class, "com.byted.broadcast.lite");
        WebView webView = this.f1390c;
        Context context3 = this.q;
        WebViewClient webViewClient = this.e;
        WebChromeClient webChromeClient = this.f;
        List<s> a2 = this.t.a((View) ZeusTransformUtils.preCheckCast(webView, View.class, "com.byted.broadcast.lite"));
        WebHybridParamVo f1562b2 = this.r.getF1562b();
        jSBridgeManager.a(iHybridComponent, webView, context3, webViewClient, webChromeClient, (List<? extends s>) a2, f1562b2 != null && f1562b2.getDisableHostJsbMethod(), url);
        Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it3.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it3.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).f();
        }
        PrefetchService.f1797a.a((IHybridComponent) ZeusTransformUtils.preCheckCast(this, IHybridComponent.class, "com.byted.broadcast.lite"));
        ((IPiaService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IPiaService.class), IPiaService.class, "com.byted.broadcast.lite")).a(this.f1390c, this.d.b());
    }

    /* compiled from: WebComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/card/web/resource/WebResourceProvider;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f extends m implements Function0<WebResourceProvider> {
        f() {
            super(0);
        }

        /* compiled from: WebComponent.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J4\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¨\u0006\u0011¸\u0006\u0000"}, d2 = {"com/bytedance/android/annie/card/web/WebComponent$resourceProvider$2$1$1", "Lcom/bytedance/android/annie/card/base/IRequestInterceptor;", "intercept", "", "url", "", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "type", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "extraParam", "", "", "loadFinish", "performanceInfo", "", "", "annie_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.card.web.b$f$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a implements IRequestInterceptor {
            a() {
            }

            @Override // com.bytedance.android.annie.card.base.IRequestInterceptor
            public void a(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Object> map) {
                Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
                l.d(str, "url");
                l.d(annieResType, "resType");
                l.d(bVar, "type");
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a(str, annieResType, bVar, map2);
                }
            }

            @Override // com.bytedance.android.annie.card.base.IRequestInterceptor
            public void b(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Long> map) {
                Map<String, Long> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
                l.d(str, "url");
                l.d(annieResType, "resType");
                l.d(bVar, "type");
                l.d(map2, "performanceInfo");
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).b(str, annieResType, bVar, map2);
                }
            }
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WebResourceProvider invoke() {
            WebResourceProvider webResourceProvider = new WebResourceProvider(WebComponent.this.k(), WebComponent.this.l());
            webResourceProvider.a((IRequestInterceptor) ZeusTransformUtils.preCheckCast(new a(), IRequestInterceptor.class, "com.byted.broadcast.lite"));
            return webResourceProvider;
        }
    }

    private final WebView n() {
        WebView a2;
        BaseHybridParamVo commonHybridParam;
        WebHybridParamVo f1562b = this.r.getF1562b();
        if (f1562b != null && (commonHybridParam = f1562b.getCommonHybridParam()) != null && commonHybridParam.getS()) {
            WebViewFactory webViewFactory = WebViewFactory.f1414a;
            WebViewFactory.b bVar = WebViewFactory.b.PIA;
            Context context = this.q;
            WebHybridParamVo f1562b2 = this.r.getF1562b();
            if (f1562b2 == null) {
                l.a();
            }
            a2 = webViewFactory.a(bVar, context, f1562b2, this.i);
        } else {
            WebViewFactory webViewFactory2 = WebViewFactory.f1414a;
            WebViewFactory.b bVar2 = WebViewFactory.b.ANNIE;
            Context context2 = this.q;
            WebHybridParamVo f1562b3 = this.r.getF1562b();
            if (f1562b3 == null) {
                l.a();
            }
            a2 = webViewFactory2.a(bVar2, context2, f1562b3, this.i);
        }
        IScrollChangeHandler iScrollChangeHandler = (IScrollChangeHandler) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(a2, IScrollChangeHandler.class) ? null : a2, IScrollChangeHandler.class, "com.byted.broadcast.lite");
        if (iScrollChangeHandler != null) {
            iScrollChangeHandler.setOnScrollChangeListener((IScrollChangeHandler.a) ZeusTransformUtils.preCheckCast(new d(), IScrollChangeHandler.a.class, "com.byted.broadcast.lite"));
        }
        a2.setBackgroundColor(ZeusTransformUtils.getResources(this.q, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.annie_transparent, "color", "annie_transparent")));
        WebSettingManager.a(a2, this.r.getF1562b(), this.q);
        return a2;
    }

    /* compiled from: WebComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/annie/card/web/WebComponent$createWebView$1", "Lcom/bytedance/android/annie/card/web/base/IScrollChangeHandler$OnScrollChangeListener;", "onScrollChange", "", "v", "Landroid/webkit/WebView;", "scrollX", "", "scrollY", "oldScrollX", "oldScrollY", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements IScrollChangeHandler.a {
        d() {
        }

        @Override // com.bytedance.android.annie.card.web.base.IScrollChangeHandler.a
        public void a(WebView webView, int i, int i2, int i3, int i4) {
            IHybridComponent.d dVar = WebComponent.this.j;
            if (dVar != null) {
                dVar.a((IHybridComponent) ZeusTransformUtils.preCheckCast(WebComponent.this, IHybridComponent.class, "com.byted.broadcast.lite"), i, i2, i3, i4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        if (n.a((CharSequence) ZeusTransformUtils.preCheckCast(this.l, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1390c.evaluateJavascript(this.l, null);
        } else {
            this.f1390c.loadUrl(this.l);
        }
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    /* renamed from: g, reason: from getter */
    public JSBridgeManager getD() {
        return this.d;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public View h() {
        return (View) ZeusTransformUtils.preCheckCast(this.f1390c, View.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public IHybridComponent.b b() {
        return IHybridComponent.b.H5;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public boolean e() {
        return this.f1390c.canGoBack();
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public void f() {
        this.f1390c.goBack();
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.d dVar) {
        IHybridComponent.d dVar2 = (IHybridComponent.d) ZeusTransformUtils.wrapperContextForParams(dVar, IHybridComponent.d.class, "com.byted.broadcast.lite");
        l.d(dVar2, "l");
        this.j = dVar2;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void a(CardParamVo cardParamVo) {
        l.d(cardParamVo, "params");
        super.a(cardParamVo);
        this.r = cardParamVo;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(String str, Map<String, ? extends Object> map) {
        BaseHybridParamVo commonHybridParam;
        String url;
        WebHybridParamVo f1562b;
        BaseHybridParamVo commonHybridParam2;
        WebHybridParamVo f1562b2;
        BaseHybridParamVo commonHybridParam3;
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a();
        }
        this.p = map2;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || n.a(charSequence)) && (f1562b2 = this.r.getF1562b()) != null && (commonHybridParam3 = f1562b2.getCommonHybridParam()) != null) {
            commonHybridParam3.c(str);
        }
        WebHybridParamVo f1562b3 = this.r.getF1562b();
        if (f1562b3 != null && (commonHybridParam = f1562b3.getCommonHybridParam()) != null && (url = commonHybridParam.getUrl()) != null) {
            if (this.h) {
                this.h = false;
            } else {
                this.f1390c.clearCache(false);
            }
            CardParamVo cardParamVo = this.r;
            this.f1390c.addJavascriptInterface(b(url, (cardParamVo == null || (f1562b = cardParamVo.getF1562b()) == null || (commonHybridParam2 = f1562b.getCommonHybridParam()) == null) ? null : commonHybridParam2.getOriginSchema()), "__globalprops");
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it2.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).b();
            }
            WebView webView = this.f1390c;
            Map<String, String> a2 = WebSettingManager.f1374a.a(this.r.getF1562b());
            WebHybridParamVo f1562b4 = this.r.getF1562b();
            WebViewUtil.a(url, webView, a2, f1562b4 != null ? f1562b4.getJ() : null);
        }
        Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it3.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it3.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).c();
        }
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IRadiusLayout
    public void setRadius(float radius) {
        WebView webView = this.f1390c;
        if (!ZeusTransformUtils.instanceOf(webView, IRoundRectHandler.class)) {
            webView = null;
        }
        IRoundRectHandler iRoundRectHandler = (IRoundRectHandler) ZeusTransformUtils.preCheckCast(webView, IRoundRectHandler.class, "com.byted.broadcast.lite");
        if (iRoundRectHandler != null) {
            iRoundRectHandler.setRadius(radius);
        }
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IRadiusLayout
    public void a(float f2, float f3, float f4, float f5) {
        WebView webView = this.f1390c;
        if (!ZeusTransformUtils.instanceOf(webView, IRoundRectHandler.class)) {
            webView = null;
        }
        IRoundRectHandler iRoundRectHandler = (IRoundRectHandler) ZeusTransformUtils.preCheckCast(webView, IRoundRectHandler.class, "com.byted.broadcast.lite");
        if (iRoundRectHandler != null) {
            iRoundRectHandler.a(f2, f3, f4, f5);
        }
    }

    private final InjectDataHolder b(String str, String str2) {
        String b2;
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).i();
        }
        String b3 = GsonUtil.f962a.b(a(str, str2));
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it2.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).j();
        }
        Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it3.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it3.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).g();
        }
        GlobalPropsParams a2 = f1389b.a(this.q, str2, str, p(), getF1344b(), this.u, false);
        Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        Map<String, Object> a3 = AnnieParamHelper.f1456a.a(a2);
        if (a3 != null) {
            map.putAll(a3);
        }
        AnnieEnv.f1249c.a(map);
        String b4 = GsonUtil.f962a.b(map);
        Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it4.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it4.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).h();
        }
        if (this.p == null) {
            b2 = "{}";
        } else {
            GsonUtil gsonUtil = GsonUtil.f962a;
            Map<String, ? extends Object> map2 = this.p;
            if (map2 == null) {
                l.a();
            }
            b2 = gsonUtil.b(map2);
        }
        this.l = "javascript:window.__globalProps=" + b4 + ";window.initialProps=" + b3 + ";window.injectInitData=" + b2;
        return new InjectDataHolder(b4, b3, b2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void a(IBaseLifecycleCallback iBaseLifecycleCallback) {
        IBaseLifecycleCallback iBaseLifecycleCallback2 = (IBaseLifecycleCallback) ZeusTransformUtils.wrapperContextForParams(iBaseLifecycleCallback, IBaseLifecycleCallback.class, "com.byted.broadcast.lite");
        l.d(iBaseLifecycleCallback2, "callback");
        if (ZeusTransformUtils.instanceOf(iBaseLifecycleCallback2, WebLifecycleCallback.class)) {
            this.i.add(iBaseLifecycleCallback2);
        } else {
            this.i.add(new WebLifecycleCallback(iBaseLifecycleCallback2));
        }
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void i() {
        WebSettings settings = this.f1390c.getSettings();
        l.b(settings, "mWebView.settings");
        settings.setBlockNetworkLoads(false);
        HoneyCombV11Compat.resumeWebView(this.f1390c);
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void j() {
        WebSettings settings = this.f1390c.getSettings();
        l.b(settings, "mWebView.settings");
        settings.setBlockNetworkLoads(true);
        HoneyCombV11Compat.pauseWebView(this.f1390c);
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public void b_() {
        super.b_();
        WebViewUtil.a(this.f1390c, "live/business-end", (ValueCallback<String>) null);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).f(this.f1390c);
        }
        this.f1390c.destroy();
        m().b();
    }

    private final JsonObject p() {
        BaseHybridParamVo commonHybridParam;
        String originSchema;
        JsonObject jsonObject = new JsonObject();
        try {
            WebHybridParamVo f1562b = this.r.getF1562b();
            if (f1562b != null && (commonHybridParam = f1562b.getCommonHybridParam()) != null && (originSchema = commonHybridParam.getOriginSchema()) != null) {
                Uri parse = Uri.parse(originSchema);
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                l.b(queryParameterNames, "queryParameterNames");
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(queryParameterNames, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    jsonObject.addProperty(str, parse.getQueryParameter(str));
                }
            }
        } catch (Throwable unused) {
        }
        return jsonObject;
    }

    /* compiled from: WebComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JD\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/annie/card/web/WebComponent$Companion;", "", "()V", "createGlobalProps", "Lcom/bytedance/android/annie/param/GlobalPropsParams;", "context", "Landroid/content/Context;", "originSchema", "", "url", "queryItems", "Lcom/google/gson/JsonObject;", "containerId", "annieContext", "Lcom/bytedance/android/annie/param/AnnieContext;", "isOffline", "", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final GlobalPropsParams a(Context context, String str, String str2, JsonObject jsonObject, String str3, AnnieContext annieContext, boolean z) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(jsonObject, "queryItems");
            l.d(str3, "containerId");
            l.d(annieContext, "annieContext");
            AnnieEnv annieEnv = AnnieEnv.f1249c;
            if (str == null) {
                str = "";
            }
            GlobalPropsParams a2 = annieEnv.a(context2, str, !PermissionUtil.f1373a.a(), str2);
            Bundle f1455c = annieContext.getF1455c();
            Long valueOf = f1455c != null ? Long.valueOf(f1455c.getLong("open_time")) : null;
            if (str2 == null) {
                str2 = "";
            }
            a2.h(str2);
            a2.b(jsonObject);
            a2.b(z ? 1 : 0);
            a2.i(str3);
            if (valueOf != null) {
                a2.j(String.valueOf(valueOf.longValue()));
            }
            return a2;
        }
    }

    /* compiled from: WebComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\r\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J&\u0010\u0010\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J.\u0010\u0010\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\u0019\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J&\u0010\u001c\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u001fH\u0016J\u001e\u0010 \u001a\u0004\u0018\u00010\u001b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001e\u0010 \u001a\u0004\u0018\u00010\u001b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010!\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\""}, d2 = {"Lcom/bytedance/android/annie/card/web/WebComponent$AnnieWebViewClient;", "Lcom/bytedance/ies/web/jsbridge/IESWebViewClient;", "(Lcom/bytedance/android/annie/card/web/WebComponent;)V", "doUpdateVisitedHistory", "", "view", "Landroid/webkit/WebView;", "url", "", "isReload", "", "onLoadResource", "onPageFinished", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onReceivedError", "request", "Landroid/webkit/WebResourceRequest;", "error", "Landroid/webkit/WebResourceError;", "errorCode", "", "description", "failingUrl", "onReceivedHttpError", "errorResponse", "Landroid/webkit/WebResourceResponse;", "onReceivedSslError", "handler", "Landroid/webkit/SslErrorHandler;", "Landroid/net/http/SslError;", "shouldInterceptRequest", "shouldOverrideUrlLoading", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class b extends com.bytedance.ies.web.a.c {
        public b() {
        }

        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            WebComponent.this.o();
            SecurityHelper.a(view, url);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a((View) ZeusTransformUtils.preCheckCast(view, View.class, "com.byted.broadcast.lite"), url, favicon, WebComponent.this.k);
            }
            WebComponent.this.k = false;
        }

        public void onPageFinished(WebView view, String url) {
            if (WebComponent.this.g) {
                if (view != null) {
                    view.clearHistory();
                }
                WebComponent.this.g = false;
            }
            super.onPageFinished(view, url);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a((View) ZeusTransformUtils.preCheckCast(view, View.class, "com.byted.broadcast.lite"), url);
            }
        }

        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            WebView webView = WebComponent.this.f1390c;
            if (!ZeusTransformUtils.instanceOf(webView, ISecLinkHandler.class)) {
                webView = null;
            }
            ISecLinkHandler iSecLinkHandler = (ISecLinkHandler) ZeusTransformUtils.preCheckCast(webView, ISecLinkHandler.class, "com.byted.broadcast.lite");
            if (iSecLinkHandler != null) {
                iSecLinkHandler.a(view, url);
            }
            boolean z = true;
            if (super.shouldOverrideUrlLoading(view, url)) {
                return true;
            }
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence != null && !n.a(charSequence)) {
                z = false;
            }
            if (z) {
                return false;
            }
            try {
                Uri parse = Uri.parse(url);
                l.b(parse, "uri");
                String scheme = parse.getScheme();
                l.b(scheme, "uri.scheme");
                if (!n.b(scheme, "http", false, 2, (Object) null)) {
                    return AnnieSchemeHandlerService.f1876a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(WebComponent.this.q, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), parse);
                }
            } catch (Exception unused) {
            }
            return false;
        }

        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            Object f;
            WebResourceResponse webResourceResponse = null;
            if (url != null) {
                boolean z = false;
                try {
                    o.a aVar = o.a;
                    Uri parse = Uri.parse(url);
                    l.b(parse, "Uri.parse(s)");
                    String path = parse.getPath();
                    l.b(path, "Uri.parse(s).path");
                    f = o.f(Boolean.valueOf(n.c(path, ".html", false, 2, (Object) null)));
                } catch (Throwable th) {
                    o.a aVar2 = o.a;
                    f = o.f(p.a(th));
                }
                if (o.b(f)) {
                    f = false;
                }
                boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(f, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                if (booleanValue) {
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a((View) null, url, (String) null);
                    }
                }
                kotlin.n<String, WebResourceResponse> a2 = WebComponent.this.m().a(url);
                String str = (String) ZeusTransformUtils.preCheckCast(a2.c(), String.class, "com.byted.broadcast.lite");
                webResourceResponse = (WebResourceResponse) ZeusTransformUtils.preCheckCast(a2.d(), WebResourceResponse.class, "com.byted.broadcast.lite");
                if (booleanValue) {
                    WebComponent webComponent = WebComponent.this;
                    if ((!l.a(str, "cdn")) && (!l.a(str, EnvironmentCompat.MEDIA_UNKNOWN))) {
                        z = true;
                    }
                    webComponent.k = z;
                    Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it2.hasNext()) {
                        ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it2.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a((View) ZeusTransformUtils.preCheckCast(view, View.class, "com.byted.broadcast.lite"), WebComponent.this.k);
                    }
                    Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it3.hasNext()) {
                        ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it3.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a((View) ZeusTransformUtils.preCheckCast(view, View.class, "com.byted.broadcast.lite"), WebComponent.this.k, str);
                    }
                }
                Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it4.hasNext()) {
                    ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it4.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a(view, url, WebComponent.this.k);
                }
            }
            return webResourceResponse;
        }

        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            WebResourceRequest webResourceRequest = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(request, WebResourceRequest.class, "com.byted.broadcast.lite");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a(view, webResourceRequest);
            }
            return super.shouldInterceptRequest(view, webResourceRequest);
        }

        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            WebResourceRequest webResourceRequest = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(request, WebResourceRequest.class, "com.byted.broadcast.lite");
            super.onReceivedError(view, webResourceRequest, error);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a(view, webResourceRequest, error);
            }
        }

        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).b((View) ZeusTransformUtils.preCheckCast(view, View.class, "com.byted.broadcast.lite"), failingUrl, description);
            }
        }

        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).b(view, url);
            }
        }

        public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
            WebResourceRequest webResourceRequest = (WebResourceRequest) ZeusTransformUtils.wrapperContextForParams(request, WebResourceRequest.class, "com.byted.broadcast.lite");
            super.onReceivedHttpError(view, webResourceRequest, errorResponse);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a(view, webResourceRequest, errorResponse);
            }
        }

        public void doUpdateVisitedHistory(WebView view, String url, boolean isReload) {
            super.doUpdateVisitedHistory(view, url, isReload);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).b(view, url, isReload);
            }
        }

        public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
            super.onReceivedSslError(view, handler, error);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a(view, handler, error);
            }
        }
    }

    /* compiled from: WebComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\u001a\u0010\r\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u0012\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\u0014\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u0016H\u0016¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/annie/card/web/WebComponent$AnnieWebChromeClient;", "Landroid/webkit/WebChromeClient;", "(Lcom/bytedance/android/annie/card/web/WebComponent;)V", "getDefaultVideoPoster", "Landroid/graphics/Bitmap;", "onGeolocationPermissionsHidePrompt", "", "onGeolocationPermissionsShowPrompt", "origin", "", "callback", "Landroid/webkit/GeolocationPermissions$Callback;", "onHideCustomView", "onProgressChanged", "view", "Landroid/webkit/WebView;", "newProgress", "", "onReceivedTitle", "title", "onShowCustomView", "Landroid/view/View;", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class a extends WebChromeClient {
        public a() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int newProgress) {
            super.onProgressChanged(view, newProgress);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a(view, newProgress);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView view, String title) {
            super.onReceivedTitle(view, title);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a(view, title);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
            WebChromeClient.CustomViewCallback customViewCallback = (WebChromeClient.CustomViewCallback) ZeusTransformUtils.wrapperContextForParams(callback, WebChromeClient.CustomViewCallback.class, "com.byted.broadcast.lite");
            super.onShowCustomView(view, customViewCallback);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a(view, customViewCallback);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            super.onHideCustomView();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).m();
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsHidePrompt() {
            super.onGeolocationPermissionsHidePrompt();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).l();
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String origin, GeolocationPermissions.Callback callback) {
            GeolocationPermissions.Callback callback2 = (GeolocationPermissions.Callback) ZeusTransformUtils.wrapperContextForParams(callback, GeolocationPermissions.Callback.class, "com.byted.broadcast.lite");
            super.onGeolocationPermissionsShowPrompt(origin, callback2);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(WebComponent.this.i, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((WebLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), WebLifecycleCallback.class, "com.byted.broadcast.lite")).a(origin, callback2);
            }
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            BaseHybridParamVo commonHybridParam;
            WebHybridParamVo f1562b = WebComponent.this.r.getF1562b();
            if (f1562b != null && (commonHybridParam = f1562b.getCommonHybridParam()) != null && commonHybridParam.getHidePoster()) {
                return Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565);
            }
            return super.getDefaultVideoPoster();
        }
    }
}
