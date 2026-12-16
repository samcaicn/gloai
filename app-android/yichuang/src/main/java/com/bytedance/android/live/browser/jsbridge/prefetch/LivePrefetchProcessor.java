package com.bytedance.android.live.browser.jsbridge.prefetch;

import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.ILynxService;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.bytedance.android.live.browser.jsbridge.IPrefetchConfigProvider;
import com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor;
import com.bytedance.ies.c.a.f;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LivePrefetchProcessor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0016J\b\u0010\u0018\u001a\u00020\u0014H\u0002J\u0016\u0010\u0019\u001a\u00020\u00142\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J\u0010\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001cH\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R)\u0010\u000b\u001a\r\u0012\t\u0012\u00070\r¢\u0006\u0002\b\u000e0\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006!"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/prefetch/LivePrefetchProcessor;", "Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;", "()V", "lynxService", "Lcom/bytedance/android/live/browser/ILynxService;", "getLynxService", "()Lcom/bytedance/android/live/browser/ILynxService;", "setLynxService", "(Lcom/bytedance/android/live/browser/ILynxService;)V", "processor", "Lcom/bytedance/ies/tools/prefetch/ies/IESPrefetchProcessor;", "providers", "", "Lcom/bytedance/android/live/browser/jsbridge/IPrefetchConfigProvider;", "Lkotlin/jvm/JvmSuppressWildcards;", "getProviders", "()Ljava/util/Set;", "setProviders", "(Ljava/util/Set;)V", "bindJsb", "", "bridge", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "init", "initActual", "initProcessor", "configList", "", "", "prefetch", "url", "Companion", "LocalStorageImpl", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.e.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LivePrefetchProcessor implements IPrefetchProcessor {

    /* renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final a f2580c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    @Inject
    public Set<IPrefetchConfigProvider> f2581a;

    /* renamed from: b, reason: collision with root package name */
    @Inject
    public ILynxService f2582b;
    private com.bytedance.ies.c.a.a.a d;

    /* compiled from: LivePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/jsbridge/prefetch/LivePrefetchMethod;", "provideMethod", "com/bytedance/android/live/browser/jsbridge/prefetch/LivePrefetchProcessor$bindJsb$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements e.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.c.a.a.a f2585a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ LivePrefetchProcessor f2586b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ IJsBridgeManager f2587c;

        c(com.bytedance.ies.c.a.a.a aVar, LivePrefetchProcessor livePrefetchProcessor, IJsBridgeManager iJsBridgeManager) {
            IJsBridgeManager iJsBridgeManager2 = (IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
            this.f2585a = aVar;
            this.f2586b = livePrefetchProcessor;
            this.f2587c = iJsBridgeManager2;
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final LivePrefetchMethod a() {
            return new LivePrefetchMethod(this.f2585a, this.f2586b.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u000b\u0010\u0003\u001a\u00070\u0004¢\u0006\u0002\b\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "", "it", "Lcom/bytedance/android/live/browser/jsbridge/IPrefetchConfigProvider;", "Lkotlin/jvm/JvmSuppressWildcards;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends m implements Function1<IPrefetchConfigProvider, Observable<String>> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f2588a = new d();

        d() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((IPrefetchConfigProvider) ZeusTransformUtils.preCheckCast(obj, IPrefetchConfigProvider.class, "com.byted.broadcast.lite"));
        }

        public final Observable<String> a(IPrefetchConfigProvider iPrefetchConfigProvider) {
            IPrefetchConfigProvider iPrefetchConfigProvider2 = (IPrefetchConfigProvider) ZeusTransformUtils.wrapperContextForParams(iPrefetchConfigProvider, IPrefetchConfigProvider.class, "com.byted.broadcast.lite");
            l.d(iPrefetchConfigProvider2, "it");
            return iPrefetchConfigProvider2.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "test"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e<T> implements Predicate<String> {

        /* renamed from: a, reason: collision with root package name */
        public static final e f2589a = new e();

        e() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(String str) {
            l.d(str, "it");
            return !n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "", "", "kotlin.jvm.PlatformType", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f<T> implements Consumer<List<String>> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
        }

        public final void a(List<String> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            LivePrefetchProcessor livePrefetchProcessor = LivePrefetchProcessor.this;
            l.b(list2, "it");
            LivePrefetchProcessor.a(livePrefetchProcessor, list2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final g f2591a = new g();

        g() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public static final /* synthetic */ void a(LivePrefetchProcessor livePrefetchProcessor, List list) {
        livePrefetchProcessor.a((List<String>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public final ILynxService b() {
        ILynxService iLynxService = this.f2582b;
        if (iLynxService == null) {
            l.c("lynxService");
        }
        return iLynxService;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor
    public void a() {
        BrowserServiceImpl.INSTANCE.a().d().a(this);
        d();
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor
    public void a(String str) {
        l.d(str, "url");
        com.bytedance.ies.c.a.a.a aVar = this.d;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor
    public void a(IJsBridgeManager iJsBridgeManager) {
        IJsBridgeManager iJsBridgeManager2 = (IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
        l.d(iJsBridgeManager2, "bridge");
        com.bytedance.ies.c.a.a.a aVar = this.d;
        if (aVar != null) {
            iJsBridgeManager2.a("__prefetch", (e.b) ZeusTransformUtils.preCheckCast(new c(aVar, this, iJsBridgeManager2), e.b.class, "com.byted.broadcast.lite"));
        }
    }

    private final void d() {
        Set<IPrefetchConfigProvider> set = this.f2581a;
        if (set == null) {
            l.c("providers");
        }
        Observable.merge(kotlin.d.h.j(kotlin.d.h.c(s.r((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(d.f2588a, Function1.class, "com.byted.broadcast.lite")))).subscribeOn(Schedulers.io()).filter((Predicate) ZeusTransformUtils.preCheckCast(e.f2589a, Predicate.class, "com.byted.broadcast.lite")).toList().observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(g.f2591a, Consumer.class, "com.byted.broadcast.lite"));
    }

    private final void a(List<String> list) {
        this.d = (com.bytedance.ies.c.a.a.a) ZeusTransformUtils.preCheckCast(com.bytedance.ies.c.a.a.a.a.a(ILivePushWrapper.ClickTypeWrapper.LIVE).a(false).a((Executor) ZeusTransformUtils.preCheckCast(h.f2592a, Executor.class, "com.byted.broadcast.lite")).a((com.bytedance.ies.c.a.f) ZeusTransformUtils.preCheckCast(new b(), com.bytedance.ies.c.a.f.class, "com.byted.broadcast.lite")).a((com.bytedance.ies.c.a.e) ZeusTransformUtils.preCheckCast(new i((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")), com.bytedance.ies.c.a.e.class, "com.byted.broadcast.lite")).a((com.bytedance.ies.c.a.h) ZeusTransformUtils.preCheckCast(new PrefetchNetworkExecutorImpl(), com.bytedance.ies.c.a.h.class, "com.byted.broadcast.lite")).a(), com.bytedance.ies.c.a.a.a.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "runnable", "Ljava/lang/Runnable;", "kotlin.jvm.PlatformType", "execute"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements Executor {

        /* renamed from: a, reason: collision with root package name */
        public static final h f2592a = new h();

        h() {
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            Observable.just((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Runnable>() { // from class: com.bytedance.android.live.browser.jsbridge.e.b.h.1
                public /* synthetic */ void accept(Object obj) {
                    a((Runnable) ZeusTransformUtils.preCheckCast(obj, Runnable.class, "com.byted.broadcast.lite"));
                }

                public final void a(Runnable runnable2) {
                    ((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite")).run();
                }
            }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.live.browser.jsbridge.e.b.h.2
                public final void a(Throwable th) {
                }

                public /* synthetic */ void accept(Object obj) {
                    a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                }
            }, Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LivePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/live/browser/jsbridge/prefetch/LivePrefetchProcessor$initProcessor$2", "Lcom/bytedance/ies/tools/prefetch/IConfigProvider;", "getConfigString", "", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.b$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i implements com.bytedance.ies.c.a.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f2595a;

        i(List list) {
            this.f2595a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        }

        public List<String> a() {
            return this.f2595a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LivePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/prefetch/LivePrefetchProcessor$Companion;", "", "()V", "BUSINESS", "", "KV_STORE_KEY", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LivePrefetchProcessor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0016J\u001e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/prefetch/LivePrefetchProcessor$LocalStorageImpl;", "Lcom/bytedance/ies/tools/prefetch/ILocalStorage;", "()V", "dataStore", "Lcom/bytedance/android/tools/superkv/IDataStore;", "getDataStore", "()Lcom/bytedance/android/tools/superkv/IDataStore;", "dataStore$delegate", "Lkotlin/Lazy;", "getString", "", "key", "getStringSet", "", "putString", "", "value", "putStringSet", "collection", "remove", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements com.bytedance.ies.c.a.f {

        /* renamed from: a, reason: collision with root package name */
        private final kotlin.g f2583a = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.f2584a, Function0.class, "com.byted.broadcast.lite"));

        private final com.bytedance.android.tools.a.e b() {
            return (com.bytedance.android.tools.a.e) ZeusTransformUtils.preCheckCast(this.f2583a.a(), com.bytedance.android.tools.a.e.class, "com.byted.broadcast.lite");
        }

        /* compiled from: LivePrefetchProcessor.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/tools/superkv/IDataStore;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.jsbridge.e.b$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class a extends m implements Function0<com.bytedance.android.tools.a.e> {

            /* renamed from: a, reason: collision with root package name */
            public static final a f2584a = new a();

            a() {
                super(0);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final com.bytedance.android.tools.a.e invoke() {
                a unused = LivePrefetchProcessor.f2580c;
                return com.bytedance.android.tools.a.i.a("live_prefetch_v2");
            }
        }

        public void a() {
            f.a.a(this);
        }

        public String a(String str) {
            l.d(str, "key");
            return b().a(str);
        }

        public Collection<String> b(String str) {
            l.d(str, "key");
            return (Collection) ZeusTransformUtils.preCheckCast(b().b(str), Collection.class, "com.byted.broadcast.lite");
        }

        public void a(String str, String str2) {
            l.d(str, "key");
            l.d(str2, "value");
            b().a(str, str2);
        }

        public void a(String str, Collection<String> collection) {
            Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, "com.byted.broadcast.lite");
            l.d(str, "key");
            l.d(collection2, "collection");
            b().a(str, collection2);
        }

        public void c(String str) {
            l.d(str, "key");
            b().c(str);
        }
    }
}
