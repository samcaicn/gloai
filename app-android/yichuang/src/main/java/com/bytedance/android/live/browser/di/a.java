package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.H5Service;
import com.bytedance.android.live.browser.HybridDebugFragment;
import com.bytedance.android.live.browser.IH5Service;
import com.bytedance.android.live.browser.IInnerToolService;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.live.browser.ILynxService;
import com.bytedance.android.live.browser.jsbridge.IPrefetchConfigProvider;
import com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor;
import com.bytedance.android.live.browser.jsbridge.JsBridgeManager;
import com.bytedance.android.live.browser.jsbridge.JsBridgeService;
import com.bytedance.android.live.browser.jsbridge.newmethods.GetCurrentStateMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.ae;
import com.bytedance.android.live.browser.jsbridge.newmethods.bp;
import com.bytedance.android.live.browser.jsbridge.newmethods.bq;
import com.bytedance.android.live.browser.jsbridge.prefetch.LivePrefetchProcessor;
import com.bytedance.android.live.browser.jsbridge.state.BaseState;
import com.bytedance.android.live.browser.jsbridge.state.StateObserver;
import com.bytedance.android.live.browser.jsbridge.state.StateObservingService;
import com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget;
import com.bytedance.android.live.browser.m;
import com.bytedance.android.live.browser.mointor.LiveWebViewMonitorInnerHelper;
import com.bytedance.android.live.browser.webview.FullScreenWebPageBuilder;
import com.bytedance.android.live.browser.webview.SSWebView;
import com.bytedance.android.live.browser.webview.WebViewRecord;
import com.bytedance.android.live.browser.webview.fragment.WebDialogBuilder;
import com.bytedance.android.live.browser.webview.fragment.l;
import com.bytedance.android.live.browser.webview.fragment.n;
import com.bytedance.android.live.browser.webview.fragment.o;
import com.bytedance.android.live.browser.webview.fragment.q;
import com.bytedance.android.live.browser.webview.fragment.r;
import com.bytedance.android.live.browser.webview.fragment.s;
import com.bytedance.android.live.innertool.di.LiveInnerToolModule;
import com.bytedance.android.live.innertool.di.LiveInnerToolModule_ProvideInnerToolServiceFactory;
import com.bytedance.android.live.lynx.di.LiveLynxModule_ProvideLynxServiceFactory;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.DoubleCheck;
import java.util.Set;

/* compiled from: Dagger_HybridComponent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a implements j {

    /* renamed from: a, reason: collision with root package name */
    private JsBridgeModule f2461a;

    /* renamed from: b, reason: collision with root package name */
    private javax.inject.a<IPrefetchProcessor> f2462b;

    /* renamed from: c, reason: collision with root package name */
    private javax.inject.a<JsBridgeService> f2463c;
    private javax.inject.a<IJsBridgeService> d;
    private javax.inject.a<H5Service> e;
    private javax.inject.a<IH5Service> f;
    private javax.inject.a<ILynxService> g;
    private H5Module_ProvideWebDialogFragmentFactory h;
    private javax.inject.a<IInnerToolService> i;
    private javax.inject.a<Gson> j;
    private javax.inject.a<StateObservingService> k;
    private javax.inject.a<IPrefetchConfigProvider> l;
    private javax.inject.a<IPrefetchConfigProvider> m;

    private a(C0080a c0080a) {
        a(c0080a);
    }

    public static j a() {
        return new C0080a().a();
    }

    private void a(C0080a c0080a) {
        this.f2462b = DoubleCheck.provider(JsBridgeModule_ProvideWebPrefetchProcessorFactory.create(c0080a.f2464a));
        this.f2463c = DoubleCheck.provider(JsBridgeModule_ProvideJsBridgeInternalServiceFactory.create(c0080a.f2464a));
        this.d = DoubleCheck.provider(JsBridgeModule_ProvideJsBridgeServiceFactory.create(c0080a.f2464a, this.f2463c));
        this.e = DoubleCheck.provider(H5Module_ProvideInternalServiceFactory.create(c0080a.f2465b));
        this.f = DoubleCheck.provider(H5Module_ProvideH5ServiceFactory.create(c0080a.f2465b, this.e));
        this.g = DoubleCheck.provider(LiveLynxModule_ProvideLynxServiceFactory.create(c0080a.f2466c));
        this.h = H5Module_ProvideWebDialogFragmentFactory.create(c0080a.f2465b);
        this.i = DoubleCheck.provider(LiveInnerToolModule_ProvideInnerToolServiceFactory.create(c0080a.d));
        this.f2461a = c0080a.f2464a;
        this.j = DoubleCheck.provider(HybridBaseModule_ProvideGsonFactory.create(c0080a.e));
        this.k = DoubleCheck.provider(JsBridgeModule_ProvideStateObservingServiceFactory.create(c0080a.f2464a));
        this.l = DoubleCheck.provider(JsBridgeModule_ProvidePrefetchConfigFactory.create(c0080a.f2464a));
        this.m = DoubleCheck.provider(JsBridgeModule_ProvideLocalPrefetchConfigFactory.create(c0080a.f2464a));
    }

    @Override // com.bytedance.android.live.browser.di.j
    public void a(BrowserServiceImpl browserServiceImpl) {
        b(browserServiceImpl);
    }

    @Override // com.bytedance.android.live.browser.di.j
    public void a(WebDialogBuilder webDialogBuilder) {
        b(webDialogBuilder);
    }

    @Override // com.bytedance.android.live.browser.di.j
    public void a(HybridDebugFragment hybridDebugFragment) {
        b(hybridDebugFragment);
    }

    @Override // com.bytedance.android.live.browser.di.j
    public void a(LiveWebViewMonitorInnerHelper liveWebViewMonitorInnerHelper) {
        b(liveWebViewMonitorInnerHelper);
    }

    @Override // com.bytedance.android.live.browser.di.j
    public com.bytedance.android.live.lynx.di.b b() {
        return new d();
    }

    @Override // com.bytedance.android.live.browser.di.j
    public H5SubComponent c() {
        return new b();
    }

    @Override // com.bytedance.android.live.browser.di.j
    public JsBridgeSubComponent d() {
        return new c();
    }

    private BrowserServiceImpl b(BrowserServiceImpl browserServiceImpl) {
        com.bytedance.android.live.browser.d.a(browserServiceImpl, (IPrefetchProcessor) ZeusTransformUtils.preCheckCast(this.f2462b.get(), IPrefetchProcessor.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.browser.d.a(browserServiceImpl, (IJsBridgeService) ZeusTransformUtils.preCheckCast(this.d.get(), IJsBridgeService.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.browser.d.a(browserServiceImpl, (IH5Service) ZeusTransformUtils.preCheckCast(this.f.get(), IH5Service.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.browser.d.a(browserServiceImpl, (ILynxService) ZeusTransformUtils.preCheckCast(this.g.get(), ILynxService.class, "com.byted.broadcast.lite"));
        return browserServiceImpl;
    }

    private WebDialogBuilder b(WebDialogBuilder webDialogBuilder) {
        q.a(webDialogBuilder, this.h);
        return webDialogBuilder;
    }

    private HybridDebugFragment b(HybridDebugFragment hybridDebugFragment) {
        m.a(hybridDebugFragment, (ILynxService) ZeusTransformUtils.preCheckCast(this.g.get(), ILynxService.class, "com.byted.broadcast.lite"));
        return hybridDebugFragment;
    }

    private LiveWebViewMonitorInnerHelper b(LiveWebViewMonitorInnerHelper liveWebViewMonitorInnerHelper) {
        com.bytedance.android.live.browser.mointor.c.a(liveWebViewMonitorInnerHelper, (IInnerToolService) ZeusTransformUtils.preCheckCast(this.i.get(), IInnerToolService.class, "com.byted.broadcast.lite"));
        return liveWebViewMonitorInnerHelper;
    }

    /* compiled from: Dagger_HybridComponent.java */
    /* renamed from: com.bytedance.android.live.browser.di.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class C0080a {

        /* renamed from: a, reason: collision with root package name */
        private JsBridgeModule f2464a;

        /* renamed from: b, reason: collision with root package name */
        private H5Module f2465b;

        /* renamed from: c, reason: collision with root package name */
        private com.bytedance.android.live.lynx.di.a f2466c;
        private LiveInnerToolModule d;
        private HybridBaseModule e;

        private C0080a() {
        }

        public j a() {
            if (this.f2464a == null) {
                this.f2464a = new JsBridgeModule();
            }
            if (this.f2465b == null) {
                this.f2465b = new H5Module();
            }
            if (this.f2466c == null) {
                this.f2466c = new com.bytedance.android.live.lynx.di.a();
            }
            if (this.d == null) {
                this.d = new LiveInnerToolModule();
            }
            if (this.e == null) {
                this.e = new HybridBaseModule();
            }
            return new a(this);
        }
    }

    /* compiled from: Dagger_HybridComponent.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private final class d implements com.bytedance.android.live.lynx.di.b {
        private d() {
        }

        public void a(com.bytedance.android.live.lynx.components.d dVar) {
            b(dVar);
        }

        public void a(com.bytedance.android.live.lynx.components.a aVar) {
            b(aVar);
        }

        public void a(com.bytedance.android.live.lynx.open.c cVar) {
            b(cVar);
        }

        public void a(com.bytedance.android.live.lynx.c.a aVar) {
            b(aVar);
        }

        private com.bytedance.android.live.lynx.components.d b(com.bytedance.android.live.lynx.components.d dVar) {
            com.bytedance.android.live.lynx.components.e.a(dVar, (ILynxService) ZeusTransformUtils.preCheckCast(a.this.g.get(), ILynxService.class, "com.byted.broadcast.lite"));
            return dVar;
        }

        private com.bytedance.android.live.lynx.components.a b(com.bytedance.android.live.lynx.components.a aVar) {
            com.bytedance.android.live.lynx.components.c.a(aVar, (IJsBridgeService) ZeusTransformUtils.preCheckCast(a.this.d.get(), IJsBridgeService.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.lynx.components.c.a(aVar, (IH5Service) ZeusTransformUtils.preCheckCast(a.this.f.get(), IH5Service.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.lynx.components.c.a(aVar, (IPrefetchProcessor) ZeusTransformUtils.preCheckCast(a.this.f2462b.get(), IPrefetchProcessor.class, "com.byted.broadcast.lite"));
            return aVar;
        }

        private com.bytedance.android.live.lynx.open.c b(com.bytedance.android.live.lynx.open.c cVar) {
            com.bytedance.android.live.lynx.open.e.a(cVar, (IJsBridgeService) ZeusTransformUtils.preCheckCast(a.this.d.get(), IJsBridgeService.class, "com.byted.broadcast.lite"));
            return cVar;
        }

        private com.bytedance.android.live.lynx.c.a b(com.bytedance.android.live.lynx.c.a aVar) {
            com.bytedance.android.live.lynx.c.b.a(aVar, JsBridgeModule_ProvideStateObserverFactory.proxyProvideStateObserver(a.this.f2461a));
            return aVar;
        }
    }

    /* compiled from: Dagger_HybridComponent.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private final class b implements H5SubComponent {
        private b() {
        }

        @Override // com.bytedance.android.live.browser.di.H5SubComponent
        public void a(H5Service h5Service) {
            b(h5Service);
        }

        @Override // com.bytedance.android.live.browser.di.H5SubComponent
        public void a(WebViewRecord webViewRecord) {
            b(webViewRecord);
        }

        @Override // com.bytedance.android.live.browser.di.H5SubComponent
        public void a(r rVar) {
            b(rVar);
        }

        @Override // com.bytedance.android.live.browser.di.H5SubComponent
        public void a(l lVar) {
            b(lVar);
        }

        @Override // com.bytedance.android.live.browser.di.H5SubComponent
        public void a(n nVar) {
            b(nVar);
        }

        @Override // com.bytedance.android.live.browser.di.H5SubComponent
        public void a(com.bytedance.android.live.browser.webview.fragment.f fVar) {
            b(fVar);
        }

        @Override // com.bytedance.android.live.browser.di.H5SubComponent
        public void a(SSWebView sSWebView) {
            b(sSWebView);
        }

        @Override // com.bytedance.android.live.browser.di.H5SubComponent
        public void a(FullScreenWebPageBuilder fullScreenWebPageBuilder) {
            b(fullScreenWebPageBuilder);
        }

        private H5Service b(H5Service h5Service) {
            com.bytedance.android.live.browser.j.a(h5Service, (IJsBridgeService) ZeusTransformUtils.preCheckCast(a.this.d.get(), IJsBridgeService.class, "com.byted.broadcast.lite"));
            return h5Service;
        }

        private WebViewRecord b(WebViewRecord webViewRecord) {
            com.bytedance.android.live.browser.webview.m.a(webViewRecord, (H5Service) ZeusTransformUtils.preCheckCast(a.this.e.get(), H5Service.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.browser.webview.m.a(webViewRecord, (IJsBridgeService) ZeusTransformUtils.preCheckCast(a.this.d.get(), IJsBridgeService.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.browser.webview.m.a(webViewRecord, (IPrefetchProcessor) ZeusTransformUtils.preCheckCast(a.this.f2462b.get(), IPrefetchProcessor.class, "com.byted.broadcast.lite"));
            return webViewRecord;
        }

        private r b(r rVar) {
            s.a(rVar, (H5Service) ZeusTransformUtils.preCheckCast(a.this.e.get(), H5Service.class, "com.byted.broadcast.lite"));
            s.a(rVar, (ILynxService) ZeusTransformUtils.preCheckCast(a.this.g.get(), ILynxService.class, "com.byted.broadcast.lite"));
            s.a(rVar, (IJsBridgeService) ZeusTransformUtils.preCheckCast(a.this.d.get(), IJsBridgeService.class, "com.byted.broadcast.lite"));
            return rVar;
        }

        private l b(l lVar) {
            com.bytedance.android.live.browser.webview.fragment.m.a(lVar, (IPrefetchProcessor) ZeusTransformUtils.preCheckCast(a.this.f2462b.get(), IPrefetchProcessor.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.browser.webview.fragment.m.a(lVar, (H5Service) ZeusTransformUtils.preCheckCast(a.this.e.get(), H5Service.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.browser.webview.fragment.m.a(lVar, (IJsBridgeService) ZeusTransformUtils.preCheckCast(a.this.d.get(), IJsBridgeService.class, "com.byted.broadcast.lite"));
            return lVar;
        }

        private n b(n nVar) {
            o.a(nVar, (IPrefetchProcessor) ZeusTransformUtils.preCheckCast(a.this.f2462b.get(), IPrefetchProcessor.class, "com.byted.broadcast.lite"));
            o.a(nVar, (H5Service) ZeusTransformUtils.preCheckCast(a.this.e.get(), H5Service.class, "com.byted.broadcast.lite"));
            o.a(nVar, (IJsBridgeService) ZeusTransformUtils.preCheckCast(a.this.d.get(), IJsBridgeService.class, "com.byted.broadcast.lite"));
            return nVar;
        }

        private com.bytedance.android.live.browser.webview.fragment.f b(com.bytedance.android.live.browser.webview.fragment.f fVar) {
            com.bytedance.android.live.browser.webview.fragment.g.a(fVar, (IJsBridgeService) ZeusTransformUtils.preCheckCast(a.this.d.get(), IJsBridgeService.class, "com.byted.broadcast.lite"));
            return fVar;
        }

        private SSWebView b(SSWebView sSWebView) {
            com.bytedance.android.live.browser.webview.g.a(sSWebView, (IJsBridgeService) ZeusTransformUtils.preCheckCast(a.this.d.get(), IJsBridgeService.class, "com.byted.broadcast.lite"));
            return sSWebView;
        }

        private FullScreenWebPageBuilder b(FullScreenWebPageBuilder fullScreenWebPageBuilder) {
            com.bytedance.android.live.browser.webview.b.a(fullScreenWebPageBuilder, (IPrefetchProcessor) ZeusTransformUtils.preCheckCast(a.this.f2462b.get(), IPrefetchProcessor.class, "com.byted.broadcast.lite"));
            return fullScreenWebPageBuilder;
        }
    }

    /* compiled from: Dagger_HybridComponent.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private final class c implements JsBridgeSubComponent {
        private c() {
        }

        private Set<IPrefetchConfigProvider> a() {
            return dagger.internal.f.a(2).a(a.this.l.get()).a(a.this.m.get()).a();
        }

        @Override // com.bytedance.android.live.browser.di.JsBridgeSubComponent
        public void a(JsBridgeManager jsBridgeManager) {
            b(jsBridgeManager);
        }

        @Override // com.bytedance.android.live.browser.di.JsBridgeSubComponent
        public void a(BaseState<Object> baseState) {
            b(baseState);
        }

        @Override // com.bytedance.android.live.browser.di.JsBridgeSubComponent
        public void a(StateObserver stateObserver) {
            b(stateObserver);
        }

        @Override // com.bytedance.android.live.browser.di.JsBridgeSubComponent
        public void a(com.bytedance.android.live.browser.jsbridge.newmethods.g gVar) {
            b(gVar);
        }

        @Override // com.bytedance.android.live.browser.di.JsBridgeSubComponent
        public void a(BridgeSupportWidget bridgeSupportWidget) {
            b(bridgeSupportWidget);
        }

        @Override // com.bytedance.android.live.browser.di.JsBridgeSubComponent
        public void a(GetCurrentStateMethod getCurrentStateMethod) {
            b(getCurrentStateMethod);
        }

        @Override // com.bytedance.android.live.browser.di.JsBridgeSubComponent
        public void a(bp bpVar) {
            b(bpVar);
        }

        @Override // com.bytedance.android.live.browser.di.JsBridgeSubComponent
        public void a(LivePrefetchProcessor livePrefetchProcessor) {
            b(livePrefetchProcessor);
        }

        private JsBridgeManager b(JsBridgeManager jsBridgeManager) {
            com.bytedance.android.live.browser.jsbridge.j.a(jsBridgeManager, (JsBridgeService) ZeusTransformUtils.preCheckCast(a.this.f2463c.get(), JsBridgeService.class, "com.byted.broadcast.lite"));
            return jsBridgeManager;
        }

        private BaseState<Object> b(BaseState<Object> baseState) {
            com.bytedance.android.live.browser.jsbridge.state.c.a(baseState, (Gson) ZeusTransformUtils.preCheckCast(a.this.j.get(), Gson.class, "com.byted.broadcast.lite"));
            return baseState;
        }

        private StateObserver b(StateObserver stateObserver) {
            com.bytedance.android.live.browser.jsbridge.state.f.a(stateObserver, (StateObservingService) ZeusTransformUtils.preCheckCast(a.this.k.get(), StateObservingService.class, "com.byted.broadcast.lite"));
            return stateObserver;
        }

        private com.bytedance.android.live.browser.jsbridge.newmethods.g b(com.bytedance.android.live.browser.jsbridge.newmethods.g gVar) {
            com.bytedance.android.live.browser.jsbridge.newmethods.h.a(gVar, (IJsBridgeService) ZeusTransformUtils.preCheckCast(a.this.d.get(), IJsBridgeService.class, "com.byted.broadcast.lite"));
            return gVar;
        }

        private BridgeSupportWidget b(BridgeSupportWidget bridgeSupportWidget) {
            com.bytedance.android.live.browser.jsbridge.widget.a.a(bridgeSupportWidget, (JsBridgeService) ZeusTransformUtils.preCheckCast(a.this.f2463c.get(), JsBridgeService.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.browser.jsbridge.widget.a.a(bridgeSupportWidget, (StateObservingService) ZeusTransformUtils.preCheckCast(a.this.k.get(), StateObservingService.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.browser.jsbridge.widget.a.a(bridgeSupportWidget, (Gson) ZeusTransformUtils.preCheckCast(a.this.j.get(), Gson.class, "com.byted.broadcast.lite"));
            return bridgeSupportWidget;
        }

        private GetCurrentStateMethod b(GetCurrentStateMethod getCurrentStateMethod) {
            ae.a(getCurrentStateMethod, (Gson) ZeusTransformUtils.preCheckCast(a.this.j.get(), Gson.class, "com.byted.broadcast.lite"));
            ae.a(getCurrentStateMethod, (StateObservingService) ZeusTransformUtils.preCheckCast(a.this.k.get(), StateObservingService.class, "com.byted.broadcast.lite"));
            return getCurrentStateMethod;
        }

        private bp b(bp bpVar) {
            bq.a(bpVar, (IJsBridgeService) ZeusTransformUtils.preCheckCast(a.this.d.get(), IJsBridgeService.class, "com.byted.broadcast.lite"));
            return bpVar;
        }

        private LivePrefetchProcessor b(LivePrefetchProcessor livePrefetchProcessor) {
            com.bytedance.android.live.browser.jsbridge.prefetch.c.a(livePrefetchProcessor, a());
            com.bytedance.android.live.browser.jsbridge.prefetch.c.a(livePrefetchProcessor, (ILynxService) ZeusTransformUtils.preCheckCast(a.this.g.get(), ILynxService.class, "com.byted.broadcast.lite"));
            return livePrefetchProcessor;
        }
    }
}
