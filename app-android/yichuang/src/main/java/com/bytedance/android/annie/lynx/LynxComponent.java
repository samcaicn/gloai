package com.bytedance.android.annie.lynx;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.d.subscribe.GsonUtil;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.card.base.BaseHybridComponent;
import com.bytedance.android.annie.card.base.IBaseLifecycleCallback;
import com.bytedance.android.annie.card.base.IRequestInterceptor;
import com.bytedance.android.annie.config.CommonParamsProvider;
import com.bytedance.android.annie.lynx.bridge.LynxBridgeImpl;
import com.bytedance.android.annie.lynx.config.LynxInitialize;
import com.bytedance.android.annie.lynx.resource.ILoadTemplateCallback;
import com.bytedance.android.annie.lynx.resource.LynxDynamicComponentProvider;
import com.bytedance.android.annie.lynx.resource.LynxExternalJSProvider;
import com.bytedance.android.annie.lynx.resource.LynxTemplateProvider;
import com.bytedance.android.annie.monitor.ILynxMethodInvocationListener;
import com.bytedance.android.annie.param.AnnieContext;
import com.bytedance.android.annie.param.AnnieParamHelper;
import com.bytedance.android.annie.param.GlobalPropsParams;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.scheme.vo.BaseHybridParamVo;
import com.bytedance.android.annie.scheme.vo.CardParamVo;
import com.bytedance.android.annie.scheme.vo.LynxHybridParamVo;
import com.bytedance.android.annie.service.latch.LatchService;
import com.bytedance.android.annie.service.monitor.ComponentMonitorProvider;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.android.annie.service.prefetch.PrefetchService;
import com.bytedance.android.annie.util.ResUtil;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.crash.Npth;
import com.bytedance.ies.web.jsbridge2.ak;
import com.bytedance.ies.web.jsbridge2.s;
import com.bytedance.ies.web.jsbridge2.x;
import com.google.gson.JsonObject;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.j;
import com.lynx.tasm.n;
import com.lynx.tasm.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.o;
import kotlin.p;
import kotlin.t;

/* compiled from: LynxComponent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ë\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018*\u0001\u0015\b\u0000\u0018\u0000 ^2\u00020\u00012\u00020\u0002:\u0003]^_B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000fH\u0002J\b\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020%H\u0002J\b\u00100\u001a\u00020\u001cH\u0002J\b\u00101\u001a\u00020\fH\u0016J\n\u00102\u001a\u0004\u0018\u00010\u001eH\u0016J\u0012\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u000fH\u0002J>\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u000108072\u0006\u00109\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u000f2\u0016\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u000108\u0018\u00010;H\u0002J\n\u0010<\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020'H\u0002J\n\u0010@\u001a\u0004\u0018\u00010AH\u0016J\u0014\u0010B\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'0CH\u0002J4\u0010D\u001a\u00020.2\b\u0010E\u001a\u0004\u0018\u00010F2\u0006\u0010,\u001a\u00020\u000f2\u0018\b\u0002\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u000108\u0018\u00010;H\u0002J\b\u0010G\u001a\u00020HH\u0016J\b\u0010I\u001a\u00020.H\u0002J*\u0010J\u001a\u00020.2\b\u0010,\u001a\u0004\u0018\u00010\u000f2\u0016\u0010K\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u000108\u0018\u00010;H\u0016J\b\u0010L\u001a\u00020.H\u0016J\b\u0010M\u001a\u00020\u001cH\u0016J\b\u0010N\u001a\u00020.H\u0016J\b\u0010O\u001a\u00020.H\u0002J*\u0010P\u001a\u00020.2\u0006\u0010,\u001a\u00020\u000f2\u0018\b\u0002\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u000108\u0018\u00010;H\u0003J\u0010\u0010Q\u001a\u00020.2\u0006\u0010R\u001a\u00020\bH\u0016J\b\u0010S\u001a\u00020.H\u0016J4\u0010T\u001a\u00020.2\b\u0010U\u001a\u0004\u0018\u00010F2\u0006\u0010,\u001a\u00020\u000f2\u0018\b\u0002\u0010:\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u000108\u0018\u00010;H\u0002J\u001e\u0010V\u001a\u00020.2\u0014\u0010W\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u0001080;H\u0016J\u0010\u0010X\u001a\u00020.2\u0006\u0010Y\u001a\u00020\u0006H\u0016J\u0018\u0010Z\u001a\u00020.2\u0006\u0010[\u001a\u00020'2\u0006\u0010\\\u001a\u00020'H\u0016R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\"\u001a\u00060#R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Lcom/bytedance/android/annie/lynx/LynxComponent;", "Lcom/bytedance/android/annie/card/base/BaseHybridComponent;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "mContext", "Landroid/content/Context;", "mCardParamVo", "Lcom/bytedance/android/annie/scheme/vo/CardParamVo;", "mInitializeLifecycle", "Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;", "monitorProvider", "Lcom/bytedance/android/annie/service/monitor/ComponentMonitorProvider;", "mAnnieContext", "Lcom/bytedance/android/annie/param/AnnieContext;", "(Landroid/content/Context;Lcom/bytedance/android/annie/scheme/vo/CardParamVo;Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;Lcom/bytedance/android/annie/service/monitor/ComponentMonitorProvider;Lcom/bytedance/android/annie/param/AnnieContext;)V", "commonParamsStr", "", "dynamicComponentProvider", "Lcom/bytedance/android/annie/lynx/resource/LynxDynamicComponentProvider;", "externalJsProvider", "Lcom/bytedance/android/annie/lynx/resource/LynxExternalJSProvider;", "intercept", "com/bytedance/android/annie/lynx/LynxComponent$intercept$1", "Lcom/bytedance/android/annie/lynx/LynxComponent$intercept$1;", "mBridgeImpl", "Lcom/bytedance/android/annie/lynx/bridge/LynxBridgeImpl;", "mGlobalPropsParams", "Lcom/bytedance/android/annie/param/GlobalPropsParams;", "mIsOffline", "", "mJSBridgeManager", "Lcom/bytedance/android/annie/bridge/JSBridgeManager;", "mLifecycleCallbacks", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/bytedance/android/annie/lynx/LynxLifecycleCallback;", "mLynxJsBridgeListenerProxy", "Lcom/bytedance/android/annie/lynx/LynxComponent$LynxJsbListener;", "mLynxView", "Lcom/lynx/tasm/LynxView;", "mPresetWidth", "", "templateProvider", "Lcom/bytedance/android/annie/lynx/resource/LynxTemplateProvider;", "useForestLoader", "appendUrlQuery", "url", ILivePushWrapper.ClickTypeWrapper.CLOSE, "", "createLynxView", "enableAdapterFontScale", "getAnnieContext", "getJSBridgeManger", "getQueryItem", "Lcom/google/gson/JsonObject;", "scheme", "getRenderData", "", "", "isOffline", "otherParams", "", "getSchema", "getThreadStrategy", "Lcom/lynx/tasm/ThreadStrategyForRendering;", "strategy", "getView", "Landroid/view/View;", "getViewPort", "Lkotlin/Pair;", "handleLocalTemplate", "templateFromLocal", "", "hybridType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "initTemplateProviderCallback", "load", "renderData", "onPause", "onPreDraw", "onResume", "preLynxViewCreate", "realLoad", "registerLifecycleCallback", "lifecycleCallback", "release", "renderTemplate", "template", "updateData", "data", "updateHybridParams", "params", "updateScreenMetrics", "width", "height", "AnnieLynxViewClient", "Companion", "LynxJsbListener", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.lynx.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LynxComponent extends BaseHybridComponent implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: b, reason: collision with root package name */
    public static final b f1641b = new b(null);

    /* renamed from: c, reason: collision with root package name */
    private final LynxView f1642c;
    private final JSBridgeManager d;
    private LynxBridgeImpl e;
    private final ConcurrentLinkedQueue<LynxLifecycleCallback> f;
    private int g;
    private boolean h;
    private final c i;
    private final LynxTemplateProvider j;
    private final LynxDynamicComponentProvider k;
    private final LynxExternalJSProvider l;
    private final boolean m;
    private String n;
    private GlobalPropsParams o;
    private final e p;
    private final Context q;
    private CardParamVo r;
    private final IBaseLifecycleCallback s;
    private final ComponentMonitorProvider t;
    private final AnnieContext u;

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void d() {
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void i() {
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void j() {
    }

    public LynxComponent(Context context, CardParamVo cardParamVo, IBaseLifecycleCallback iBaseLifecycleCallback, ComponentMonitorProvider componentMonitorProvider, AnnieContext annieContext) {
        BaseHybridParamVo commonHybridParam;
        String url;
        BaseHybridParamVo commonHybridParam2;
        String url2;
        LynxHybridParamVo f1561a;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IBaseLifecycleCallback iBaseLifecycleCallback2 = (IBaseLifecycleCallback) ZeusTransformUtils.wrapperContextForParams(iBaseLifecycleCallback, IBaseLifecycleCallback.class, "com.byted.broadcast.lite");
        ComponentMonitorProvider componentMonitorProvider2 = (ComponentMonitorProvider) ZeusTransformUtils.wrapperContextForParams(componentMonitorProvider, ComponentMonitorProvider.class, "com.byted.broadcast.lite");
        l.d(context2, "mContext");
        l.d(cardParamVo, "mCardParamVo");
        l.d(iBaseLifecycleCallback2, "mInitializeLifecycle");
        l.d(componentMonitorProvider2, "monitorProvider");
        l.d(annieContext, "mAnnieContext");
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.q = wrapperContext;
        this.r = cardParamVo;
        this.s = iBaseLifecycleCallback2;
        this.t = componentMonitorProvider2;
        this.u = annieContext;
        ConcurrentLinkedQueue<LynxLifecycleCallback> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        this.f = concurrentLinkedQueue;
        CardParamVo cardParamVo2 = this.r;
        this.g = (cardParamVo2 == null || (f1561a = cardParamVo2.getF1561a()) == null) ? -1 : f1561a.getPresetWidth();
        this.i = new c();
        String str = "";
        this.n = "";
        this.p = new e();
        n();
        this.d = new JSBridgeManager();
        LynxBridgeImpl lynxBridgeImpl = new LynxBridgeImpl(wrapperContext, concurrentLinkedQueue, (Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, "com.byted.broadcast.lite"));
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(concurrentLinkedQueue, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).e();
        }
        LynxHybridParamVo f1561a2 = this.r.getF1561a();
        this.d.a((IHybridComponent) ZeusTransformUtils.preCheckCast(this, IHybridComponent.class, "com.byted.broadcast.lite"), this.q, (com.bytedance.ies.web.jsbridge2.b) ZeusTransformUtils.preCheckCast(lynxBridgeImpl, com.bytedance.ies.web.jsbridge2.b.class, "com.byted.broadcast.lite"), s.a(this.i), (f1561a2 == null || (commonHybridParam2 = f1561a2.getCommonHybridParam()) == null || (url2 = commonHybridParam2.getUrl()) == null) ? "" : url2);
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it2.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).f();
        }
        this.e = lynxBridgeImpl;
        LynxHybridParamVo f1561a3 = this.r.getF1561a();
        if (f1561a3 != null && (commonHybridParam = f1561a3.getCommonHybridParam()) != null && (url = commonHybridParam.getUrl()) != null) {
            str = url;
        }
        boolean a2 = ResourceLoaderHelper.a(str);
        this.m = a2;
        LynxTemplateProvider lynxTemplateProvider = new LynxTemplateProvider(a2);
        lynxTemplateProvider.a((IRequestInterceptor) ZeusTransformUtils.preCheckCast(this.p, IRequestInterceptor.class, "com.byted.broadcast.lite"));
        this.j = lynxTemplateProvider;
        LynxDynamicComponentProvider lynxDynamicComponentProvider = new LynxDynamicComponentProvider(a2);
        lynxDynamicComponentProvider.a((IRequestInterceptor) ZeusTransformUtils.preCheckCast(this.p, IRequestInterceptor.class, "com.byted.broadcast.lite"));
        this.k = lynxDynamicComponentProvider;
        LynxExternalJSProvider lynxExternalJSProvider = new LynxExternalJSProvider(a2);
        lynxExternalJSProvider.a((IRequestInterceptor) ZeusTransformUtils.preCheckCast(this.p, IRequestInterceptor.class, "com.byted.broadcast.lite"));
        this.l = lynxExternalJSProvider;
        this.f1642c = l();
        k();
        Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it3.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it3.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a(this.f1642c);
        }
        PrefetchService.f1797a.a((IHybridComponent) ZeusTransformUtils.preCheckCast(this, IHybridComponent.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J4\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¨\u0006\u0011"}, d2 = {"com/bytedance/android/annie/lynx/LynxComponent$intercept$1", "Lcom/bytedance/android/annie/card/base/IRequestInterceptor;", "intercept", "", "url", "", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "type", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "extraParam", "", "", "loadFinish", "performanceInfo", "", "", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements IRequestInterceptor {
        @Override // com.bytedance.android.annie.card.base.IRequestInterceptor
        public void b(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Long> map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            l.d(str, "url");
            l.d(annieResType, "resType");
            l.d(bVar, "type");
            l.d(map2, "performanceInfo");
        }

        e() {
        }

        @Override // com.bytedance.android.annie.card.base.IRequestInterceptor
        public void a(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Object> map) {
            Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            l.d(str, "url");
            l.d(annieResType, "resType");
            l.d(bVar, "type");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a(str, annieResType, bVar, map2);
            }
        }
    }

    /* compiled from: LynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.b$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class AnonymousClass1 extends m implements Function0<String> {
        AnonymousClass1() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            BaseHybridParamVo commonHybridParam;
            String url;
            LynxHybridParamVo f1561a = LynxComponent.this.r.getF1561a();
            return (f1561a == null || (commonHybridParam = f1561a.getCommonHybridParam()) == null || (url = commonHybridParam.getUrl()) == null) ? "" : url;
        }
    }

    /* compiled from: LynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J(\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/annie/lynx/LynxComponent$initTemplateProviderCallback$1", "Lcom/bytedance/android/annie/lynx/resource/ILoadTemplateCallback;", "onBeforeLoad", "", "url", "", "path", "onLoadFinish", "isOffline", "", "resFrom", "verifyTemplateGeckoFail", "type", "headerValue", "", "templateSize", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements ILoadTemplateCallback {
        d() {
        }

        @Override // com.bytedance.android.annie.lynx.resource.ILoadTemplateCallback
        public void a(String str, String str2) {
            l.d(str, "url");
            l.d(str2, "path");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a((View) ZeusTransformUtils.preCheckCast(LynxComponent.this.f1642c, View.class, "com.byted.broadcast.lite"), str, str2);
            }
        }

        @Override // com.bytedance.android.annie.lynx.resource.ILoadTemplateCallback
        public void a(boolean z, String str) {
            l.d(str, "resFrom");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a((View) ZeusTransformUtils.preCheckCast(LynxComponent.this.f1642c, View.class, "com.byted.broadcast.lite"), z);
            }
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it2.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a((View) ZeusTransformUtils.preCheckCast(LynxComponent.this.f1642c, View.class, "com.byted.broadcast.lite"), z, str);
            }
        }

        @Override // com.bytedance.android.annie.lynx.resource.ILoadTemplateCallback
        public void a(String str, String str2, int i, int i2) {
            l.d(str, "type");
            l.d(str2, "path");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a(str, str2, i, i2);
            }
        }
    }

    private final void k() {
        this.j.a((ILoadTemplateCallback) ZeusTransformUtils.preCheckCast(new d(), ILoadTemplateCallback.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0121 A[Catch: all -> 0x016a, TryCatch #0 {all -> 0x016a, blocks: (B:3:0x0010, B:5:0x0027, B:7:0x002d, B:9:0x0033, B:10:0x0042, B:12:0x0047, B:14:0x004d, B:17:0x0055, B:19:0x0064, B:20:0x006b, B:22:0x009a, B:23:0x00a0, B:24:0x00b5, B:26:0x00bb, B:28:0x00ce, B:30:0x00d4, B:31:0x00df, B:33:0x00e3, B:35:0x00e9, B:37:0x00ef, B:40:0x00f8, B:42:0x0105, B:46:0x010f, B:47:0x0115, B:49:0x0121, B:53:0x012b, B:55:0x012f), top: B:2:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.lynx.tasm.LynxView l() {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.lynx.LynxComponent.l():com.lynx.tasm.LynxView");
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void a(CardParamVo cardParamVo) {
        l.d(cardParamVo, "params");
        super.a(cardParamVo);
        this.r = cardParamVo;
        n<Integer, Integer> m = m();
        this.f1642c.updateViewport(((Number) ZeusTransformUtils.preCheckCast(m.a(), Number.class, "com.byted.broadcast.lite")).intValue(), ((Number) ZeusTransformUtils.preCheckCast(m.b(), Number.class, "com.byted.broadcast.lite")).intValue());
    }

    private final n<Integer, Integer> m() {
        int i = this.g;
        if (i <= 0) {
            i = ResUtil.f1589a.b();
        }
        return new n<>(Integer.valueOf(View.MeasureSpec.makeMeasureSpec(i, 1073741824)), Integer.valueOf(View.MeasureSpec.makeMeasureSpec(0, 0)));
    }

    private final void n() {
        LynxInitialize f1637b;
        a(this.s);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.t.a(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            a((IBaseLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), IBaseLifecycleCallback.class, "com.byted.broadcast.lite"));
        }
        boolean k = LynxEnv.e().k();
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it2.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a(!k);
        }
        if (!k && (f1637b = AnnieLynxEnv.f1634b.a().getF1637b()) != null) {
            f1637b.a();
        }
        Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it3.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it3.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).d();
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(Map<String, ? extends Object> map) {
        LynxHybridParamVo f1561a;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "data");
        CardParamVo cardParamVo = this.r;
        if (cardParamVo != null && (f1561a = cardParamVo.getF1561a()) != null && f1561a.getSendDataUseString()) {
            this.f1642c.updateData(GsonUtil.f962a.b(map2));
        } else {
            this.f1642c.updateData(map2);
        }
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void a(int i, int i2) {
        this.f1642c.updateScreenMetrics(i, i2);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void a(String str, Map<String, ? extends Object> map) {
        BaseHybridParamVo commonHybridParam;
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a();
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            LynxHybridParamVo f1561a = this.r.getF1561a();
            if (f1561a != null && (commonHybridParam = f1561a.getCommonHybridParam()) != null) {
                commonHybridParam.c(str);
            }
            if (str == null) {
                l.a();
            }
            b(str, map2);
        } else {
            LynxHybridParamVo f1561a2 = this.r.getF1561a();
            if (f1561a2 != null) {
                BaseHybridParamVo commonHybridParam2 = f1561a2.getCommonHybridParam();
                String url = commonHybridParam2 != null ? commonHybridParam2.getUrl() : null;
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, "com.byted.broadcast.lite"))) {
                    if (url == null) {
                        l.a();
                    }
                    b(url, map2);
                }
            }
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it2.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).c();
        }
    }

    private final String a(String str) {
        Map<String, String> a2;
        Uri parse = Uri.parse(str);
        l.b(parse, "uri");
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        Uri.Builder buildUpon = parse.buildUpon();
        CommonParamsProvider m = AnnieEnv.f1249c.a().getM();
        if (m != null && (a2 = m.a()) != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a2.entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(entry.getValue(), CharSequence.class, "com.byted.broadcast.lite");
                if (!(charSequence == null || kotlin.e.n.a(charSequence)) && !queryParameterNames.contains(entry.getKey())) {
                    buildUpon.appendQueryParameter((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                }
            }
        }
        String uri = buildUpon.build().toString();
        l.b(uri, "uriBuilder.build().toString()");
        return uri;
    }

    private final void b(String str, Map<String, ? extends Object> map) {
        a(this.j.a(str, AnnieResType.LYNX_TEMPLATE), str, (Map<String, ? extends Object>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    private final void a(byte[] bArr, String str, Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        this.h = bArr != null;
        b(bArr, a(str), map2);
    }

    private final void b(byte[] bArr, String str, Map<String, ? extends Object> map) {
        Set<String> emptySet;
        LynxHybridParamVo f1561a;
        LynxHybridParamVo f1561a2;
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a((View) ZeusTransformUtils.preCheckCast(this.f1642c, View.class, "com.byted.broadcast.lite"));
        }
        Map<String, Object> a2 = a(bArr == null, str, map2);
        Object obj = a2.get("initialProps");
        if (ZeusTransformUtils.instanceOf(obj, Map.class)) {
            emptySet = ((Map) ZeusTransformUtils.preCheckCast(obj, Map.class, "com.byted.broadcast.lite")).keySet();
            if (!ZeusTransformUtils.instanceOf(emptySet, Set.class)) {
                emptySet = null;
            }
        } else {
            emptySet = SetsKt.emptySet();
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it2.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a((View) ZeusTransformUtils.preCheckCast(this.f1642c, View.class, "com.byted.broadcast.lite"), emptySet != null ? emptySet : SetsKt.emptySet());
        }
        try {
            AnnieLynxEnv.f1634b.a(str);
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map3.put("last_lynx_url", str);
            LynxEnv e2 = LynxEnv.e();
            l.b(e2, "LynxEnv.inst()");
            String y = e2.y();
            l.b(y, "LynxEnv.inst().lynxVersion");
            map3.put("lynx_sdk_version", y);
            Npth.addTags(map3);
        } catch (Throwable unused) {
            com.bytedance.services.apm.api.a.a("Npth.addTags exception");
        }
        Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it3.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it3.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).b();
        }
        LynxView lynxView = this.f1642c;
        AnnieParamHelper annieParamHelper = AnnieParamHelper.f1456a;
        Object obj2 = a2.get("__globalProps");
        Map<String, ? extends Object> map4 = (Map) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj2, Map.class) ? obj2 : null, Map.class, "com.byted.broadcast.lite");
        GlobalPropsParams globalPropsParams = this.o;
        if (globalPropsParams == null) {
            l.c("mGlobalPropsParams");
        }
        lynxView.setGlobalProps(annieParamHelper.a(map4, globalPropsParams));
        com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.Q;
        l.b(dVar, "AnnieConfigSettingKeys.DONT_INJECT_INITIAL_PROPS");
        Boolean a3 = dVar.a();
        l.b(a3, "AnnieConfigSettingKeys.D…NJECT_INITIAL_PROPS.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(a3, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            a2.remove("__globalProps");
        }
        if (bArr != null) {
            CardParamVo cardParamVo = this.r;
            if (cardParamVo != null && (f1561a2 = cardParamVo.getF1561a()) != null && f1561a2.getSendDataUseString()) {
                this.f1642c.renderTemplateWithBaseUrl(bArr, TemplateData.a(GsonUtil.f962a.b(a2)), str);
                return;
            } else {
                this.f1642c.renderTemplateWithBaseUrl(bArr, a2, str);
                return;
            }
        }
        CardParamVo cardParamVo2 = this.r;
        if (cardParamVo2 != null && (f1561a = cardParamVo2.getF1561a()) != null && f1561a.getSendDataUseString()) {
            this.f1642c.renderTemplateUrl(str, GsonUtil.f962a.b(a2));
        } else {
            this.f1642c.renderTemplateUrl(str, a2);
        }
    }

    private final Map<String, Object> a(boolean z, String str, Map<String, ? extends Object> map) {
        BaseHybridParamVo commonHybridParam;
        BaseHybridParamVo commonHybridParam2;
        Map<? extends String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).g();
        }
        b bVar = f1641b;
        Context context = this.q;
        LynxHybridParamVo f1561a = this.r.getF1561a();
        String str2 = null;
        this.o = bVar.a(context, (f1561a == null || (commonHybridParam2 = f1561a.getCommonHybridParam()) == null) ? null : commonHybridParam2.getOriginSchema(), str, getF1344b(), this.u, z);
        LatchService.f1822a.a(str);
        Map<String, Object> map3 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        AnnieParamHelper annieParamHelper = AnnieParamHelper.f1456a;
        GlobalPropsParams globalPropsParams = this.o;
        if (globalPropsParams == null) {
            l.c("mGlobalPropsParams");
        }
        Map<String, Object> a2 = annieParamHelper.a(globalPropsParams);
        if (a2 != null) {
            map3.putAll(a2);
        }
        AnnieEnv.f1249c.a(map3);
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it2.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).h();
        }
        Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it3.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it3.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).i();
        }
        LynxHybridParamVo f1561a2 = this.r.getF1561a();
        if (f1561a2 != null && (commonHybridParam = f1561a2.getCommonHybridParam()) != null) {
            str2 = commonHybridParam.getOriginSchema();
        }
        Map<String, Object> a3 = a(str, str2);
        Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it4.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it4.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).j();
        }
        Map<String, Object> map4 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map4.put("__globalProps", map3);
        map4.put("initialProps", a3);
        if (map2 != null) {
            map4.putAll(map2);
        }
        return map4;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public IHybridComponent.b b() {
        return IHybridComponent.b.LYNX;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public void b_() {
        super.b_();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).k();
        }
        this.f1642c.destroy();
        this.j.b();
        this.k.b();
        this.l.b();
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    /* renamed from: g, reason: from getter */
    public JSBridgeManager getD() {
        return this.d;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public View h() {
        return (View) ZeusTransformUtils.preCheckCast(this.f1642c, View.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public void a(IBaseLifecycleCallback iBaseLifecycleCallback) {
        IBaseLifecycleCallback iBaseLifecycleCallback2 = (IBaseLifecycleCallback) ZeusTransformUtils.wrapperContextForParams(iBaseLifecycleCallback, IBaseLifecycleCallback.class, "com.byted.broadcast.lite");
        l.d(iBaseLifecycleCallback2, "lifecycleCallback");
        if (ZeusTransformUtils.instanceOf(iBaseLifecycleCallback2, LynxLifecycleCallback.class)) {
            this.f.add(iBaseLifecycleCallback2);
        } else {
            this.f.add(new LynxLifecycleCallback(iBaseLifecycleCallback2));
        }
    }

    private final r a(int i) {
        if (i == 0) {
            return r.a;
        }
        if (i == 1) {
            return r.b;
        }
        if (i == 2) {
            return r.c;
        }
        if (i == 3) {
            return r.d;
        }
        return r.a;
    }

    /* compiled from: LynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J&\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J$\u0010\r\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J.\u0010\r\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0016J8\u0010\r\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/annie/lynx/LynxComponent$LynxJsbListener;", "Lcom/bytedance/android/annie/monitor/ILynxMethodInvocationListener;", "(Lcom/bytedance/android/annie/lynx/LynxComponent;)V", "realJsbListeners", "", "Lcom/bytedance/ies/web/jsbridge2/IMethodInvocationListener;", "onInvoked", "", "url", "", "methodName", "timeLineEventSummary", "Lcom/bytedance/ies/web/jsbridge2/TimeLineEventSummary;", "onRejected", "reason", "", "log", "setLynxView", "lynxView", "Landroid/view/View;", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class c implements ILynxMethodInvocationListener {

        /* renamed from: b, reason: collision with root package name */
        private List<? extends com.bytedance.ies.web.jsbridge2.s> f1651b;

        public /* synthetic */ void a(x xVar, int i, Object obj) {
            s.-CC.$default$a(this, xVar, i, obj);
        }

        public c() {
        }

        public void a(View view) {
            l.d(view, "lynxView");
            this.f1651b = LynxComponent.this.t.a(view);
        }

        public void a(String str, String str2) {
            List<? extends com.bytedance.ies.web.jsbridge2.s> list = this.f1651b;
            if (list != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    ((com.bytedance.ies.web.jsbridge2.s) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.ies.web.jsbridge2.s.class, "com.byted.broadcast.lite")).a(str, str2);
                }
            }
        }

        public void a(String str, String str2, int i) {
            List<? extends com.bytedance.ies.web.jsbridge2.s> list = this.f1651b;
            if (list != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    ((com.bytedance.ies.web.jsbridge2.s) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.ies.web.jsbridge2.s.class, "com.byted.broadcast.lite")).a(str, str2, i);
                }
            }
        }

        public void a(String str, String str2, ak akVar) {
            List<? extends com.bytedance.ies.web.jsbridge2.s> list = this.f1651b;
            if (list != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    ((com.bytedance.ies.web.jsbridge2.s) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.ies.web.jsbridge2.s.class, "com.byted.broadcast.lite")).a(str, str2, akVar);
                }
            }
        }

        public void a(String str, String str2, int i, String str3) {
            List<? extends com.bytedance.ies.web.jsbridge2.s> list = this.f1651b;
            if (list != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    ((com.bytedance.ies.web.jsbridge2.s) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.ies.web.jsbridge2.s.class, "com.byted.broadcast.lite")).a(str, str2, i, str3);
                }
            }
        }

        public void a(String str, String str2, int i, String str3, ak akVar) {
            List<? extends com.bytedance.ies.web.jsbridge2.s> list = this.f1651b;
            if (list != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    ((com.bytedance.ies.web.jsbridge2.s) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.ies.web.jsbridge2.s.class, "com.byted.broadcast.lite")).a(str, str2, i, str3, akVar);
                }
            }
        }
    }

    private final String o() {
        LynxHybridParamVo f1561a;
        BaseHybridParamVo commonHybridParam;
        CardParamVo cardParamVo = this.r;
        if (cardParamVo == null || (f1561a = cardParamVo.getF1561a()) == null || (commonHybridParam = f1561a.getCommonHybridParam()) == null) {
            return null;
        }
        String originSchema = commonHybridParam.getOriginSchema();
        if (originSchema == null) {
            originSchema = commonHybridParam.getUrl();
        }
        return originSchema != null ? originSchema : "";
    }

    private final JsonObject b(String str) {
        JsonObject jsonObject = new JsonObject();
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || kotlin.e.n.a(charSequence)) {
            return jsonObject;
        }
        try {
            o.a aVar = o.a;
            Uri parse = Uri.parse(str);
            l.b(parse, "this");
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            l.b(queryParameterNames, "this.queryParameterNames");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(queryParameterNames, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                jsonObject.addProperty(str2, parse.getQueryParameter(str2));
            }
            o.f(parse);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
        return jsonObject;
    }

    private final boolean p() {
        CardParamVo cardParamVo;
        LynxHybridParamVo f1561a;
        BaseHybridParamVo commonHybridParam;
        String url;
        BaseHybridParamVo commonHybridParam2;
        BaseHybridParamVo commonHybridParam3;
        LynxHybridParamVo f1561a2 = this.r.getF1561a();
        String str = null;
        if (l.a((f1561a2 == null || (commonHybridParam3 = f1561a2.getCommonHybridParam()) == null) ? null : commonHybridParam3.getN(), "1")) {
            return true;
        }
        LynxHybridParamVo f1561a3 = this.r.getF1561a();
        if (f1561a3 != null && (commonHybridParam2 = f1561a3.getCommonHybridParam()) != null) {
            str = commonHybridParam2.getN();
        }
        if (l.a(str, "") && (cardParamVo = this.r) != null && (f1561a = cardParamVo.getF1561a()) != null && (commonHybridParam = f1561a.getCommonHybridParam()) != null && (url = commonHybridParam.getUrl()) != null) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, "com.byted.broadcast.lite"), new String[]{"?"}, false, 0, 6, (Object) null).get(0), String.class, "com.byted.broadcast.lite");
            com.bytedance.android.annie.service.setting.d<List<String>> dVar = com.bytedance.android.annie.service.setting.a.l;
            l.b(dVar, "AnnieConfigSettingKeys.LYNX_FONT_SCALE_PAGE_LIST");
            if (((List) ZeusTransformUtils.preCheckCast(dVar.a(), List.class, "com.byted.broadcast.lite")).contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* compiled from: LynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\u0012\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\u0012\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0007H\u0016J\u0012\u0010\u001a\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/annie/lynx/LynxComponent$AnnieLynxViewClient;", "Lcom/lynx/tasm/LynxViewClient;", "(Lcom/bytedance/android/annie/lynx/LynxComponent;)V", "getWithCommonParamImgUrl", "", "url", "initImgCommonParams", "", "onFirstLoadPerfReady", "metric", "Lcom/lynx/tasm/LynxPerfMetric;", "onFirstScreen", "onLoadFailed", "message", "onLoadSuccess", "onPageStart", "onPageUpdate", "onReceivedError", "error", "Lcom/lynx/tasm/LynxError;", "onRuntimeReady", "onScrollStart", "info", "Lcom/lynx/tasm/LynxViewClient$ScrollInfo;", "onScrollStop", "onUpdateDataWithoutChange", "onUpdatePerfReady", "shouldRedirectImageUrl", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class a extends com.lynx.tasm.n {
        public a() {
        }

        public void a(String str) {
            super.a(str);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a((View) ZeusTransformUtils.preCheckCast(LynxComponent.this.f1642c, View.class, "com.byted.broadcast.lite"), str, (Bitmap) null, LynxComponent.this.h);
            }
        }

        public void a() {
            super.a();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).b(LynxComponent.this.f1642c);
            }
        }

        public void b(String str) {
            super.b(str);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).b((View) ZeusTransformUtils.preCheckCast(LynxComponent.this.f1642c, View.class, "com.byted.broadcast.lite"), null, str);
            }
        }

        public void b() {
            super.b();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).b((View) ZeusTransformUtils.preCheckCast(LynxComponent.this.f1642c, View.class, "com.byted.broadcast.lite"));
            }
        }

        public void a(j jVar) {
            super.a(jVar);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a(LynxComponent.this.f1642c, jVar);
            }
        }

        public void c() {
            super.c();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a((View) ZeusTransformUtils.preCheckCast(LynxComponent.this.f1642c, View.class, "com.byted.broadcast.lite"), (String) null);
            }
        }

        public void a(LynxPerfMetric lynxPerfMetric) {
            com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.ac;
            l.b(dVar, "AnnieConfigSettingKeys.SEND_LYNX_PERF_EVENT");
            Boolean a2 = dVar.a();
            l.b(a2, "AnnieConfigSettingKeys.SEND_LYNX_PERF_EVENT.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                LynxComponent.this.a("perf", (String) kotlin.collections.ak.a(new n[]{t.a("perfBaseTimeStamp", String.valueOf(System.currentTimeMillis())), t.a("perf", lynxPerfMetric)}));
            }
            super.a(lynxPerfMetric);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a(LynxComponent.this.f1642c, lynxPerfMetric);
            }
        }

        public void b(LynxPerfMetric lynxPerfMetric) {
            super.b(lynxPerfMetric);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).b(LynxComponent.this.f1642c, lynxPerfMetric);
            }
        }

        public void d() {
            super.d();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).c(LynxComponent.this.f1642c);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
        
            if (r0 != null) goto L10;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String c(java.lang.String r4) {
            /*
                r3 = this;
                com.bytedance.android.annie.service.o.a r0 = com.bytedance.android.annie.service.resource.AnnieResourceLoader.f1868a
                java.lang.String r0 = r0.b(r4)
                if (r0 == 0) goto L1f
                java.lang.Class<java.lang.CharSequence> r1 = java.lang.CharSequence.class
                java.lang.String r2 = "com.byted.broadcast.lite"
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                boolean r1 = kotlin.e.n.a(r1)
                if (r1 == 0) goto L1c
                java.lang.String r0 = super.c(r4)
            L1c:
                if (r0 == 0) goto L1f
                goto L23
            L1f:
                java.lang.String r0 = r3.e(r4)
            L23:
                if (r0 == 0) goto L26
                goto L2a
            L26:
                java.lang.String r0 = super.c(r4)
            L2a:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.lynx.LynxComponent.a.c(java.lang.String):java.lang.String");
        }

        private final void i() {
            String str;
            if (!kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(LynxComponent.this.n, CharSequence.class, "com.byted.broadcast.lite"))) {
                return;
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(((IAnnieNetworkService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IAnnieNetworkService.class), IAnnieNetworkService.class, "com.byted.broadcast.lite")).getCommonParams().entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                LynxComponent lynxComponent = LynxComponent.this;
                if (((CharSequence) ZeusTransformUtils.preCheckCast(lynxComponent.n, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
                    str = ((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite")) + '=' + ((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                } else {
                    str = LynxComponent.this.n + '&' + ((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite")) + '=' + ((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                }
                lynxComponent.n = str;
            }
        }

        private final String e(String str) {
            if (str == null || !LynxComponent.this.m || !kotlin.e.n.b(str, "http", false, 2, (Object) null)) {
                return null;
            }
            i();
            if (kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("?", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                return str + '&' + LynxComponent.this.n;
            }
            return str + '?' + LynxComponent.this.n;
        }

        public void a(n.b bVar) {
            super.a(bVar);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).a(LynxComponent.this.f1642c, bVar);
            }
        }

        public void b(n.b bVar) {
            super.b(bVar);
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).b(LynxComponent.this.f1642c, bVar);
            }
        }

        public void e() {
            super.e();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LynxComponent.this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((LynxLifecycleCallback) ZeusTransformUtils.preCheckCast(it.next(), LynxLifecycleCallback.class, "com.byted.broadcast.lite")).c((View) ZeusTransformUtils.preCheckCast(LynxComponent.this.f1642c, View.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: LynxComponent.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/annie/lynx/LynxComponent$Companion;", "", "()V", "TAG", "", "createGlobalProps", "Lcom/bytedance/android/annie/param/GlobalPropsParams;", "context", "Landroid/content/Context;", "originSchema", "url", "containerId", "annieContext", "Lcom/bytedance/android/annie/param/AnnieContext;", "isOffline", "", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }

        public final GlobalPropsParams a(Context context, String str, String str2, String str3, AnnieContext annieContext, boolean z) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(str2, "url");
            l.d(str3, "containerId");
            l.d(annieContext, "annieContext");
            AnnieEnv annieEnv = AnnieEnv.f1249c;
            if (str == null) {
                str = "";
            }
            GlobalPropsParams a2 = annieEnv.a(context2, str, false, str2);
            Bundle f1455c = annieContext.getF1455c();
            Long valueOf = f1455c != null ? Long.valueOf(f1455c.getLong("open_time")) : null;
            LynxEnv e = LynxEnv.e();
            l.b(e, "LynxEnv.inst()");
            String y = e.y();
            l.b(y, "LynxEnv.inst().lynxVersion");
            a2.k(y);
            a2.i(str3);
            a2.b(!z ? 1 : 0);
            a2.h(str2);
            if (valueOf != null) {
                a2.j(String.valueOf(valueOf.longValue()));
            }
            return a2;
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f1642c.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) ZeusTransformUtils.preCheckCast(this, ViewTreeObserver.OnPreDrawListener.class, "com.byted.broadcast.lite"));
        LynxView lynxView = this.f1642c;
        lynxView.updateScreenMetrics(lynxView.getWidth(), this.f1642c.getHeight());
        return true;
    }
}
