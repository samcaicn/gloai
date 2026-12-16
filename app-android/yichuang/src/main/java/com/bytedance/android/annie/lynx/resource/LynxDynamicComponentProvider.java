package com.bytedance.android.annie.lynx.resource;

import android.os.AsyncTask;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.card.base.IRequestInterceptor;
import com.bytedance.android.annie.card.base.IResourceProvider;
import com.bytedance.android.annie.lynx.AnnieLynxEnv;
import com.bytedance.android.annie.lynx.service.AnnieTemplateFetcherProvider;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.service.resource.RequestTask;
import com.bytedance.android.annie.service.resource.Response;
import com.lynx.tasm.component.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LynxDynamicComponentProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0014\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0016J\u001c\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\u0016\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u001a\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/annie/lynx/resource/LynxDynamicComponentProvider;", "Lcom/bytedance/android/annie/card/base/IResourceProvider;", "Lcom/lynx/tasm/component/DynamicComponentFetcher;", "useForestLoader", "", "(Z)V", "defaultProvider", "interceptor", "Lcom/bytedance/android/annie/card/base/IRequestInterceptor;", "isRelease", "requestMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/bytedance/android/annie/service/resource/RequestTask;", "getPendingRequest", "loadDynamicComponent", "", "url", "handler", "Lcom/lynx/tasm/component/DynamicComponentFetcher$LoadedHandler;", "release", "setRequestInterceptor", "useDefaultLoader", "useGeckoLoader", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.lynx.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LynxDynamicComponentProvider implements IResourceProvider, com.lynx.tasm.component.a {

    /* renamed from: a, reason: collision with root package name */
    private volatile boolean f1647a;

    /* renamed from: b, reason: collision with root package name */
    private final com.lynx.tasm.component.a f1648b;

    /* renamed from: c, reason: collision with root package name */
    private final ConcurrentHashMap<String, RequestTask> f1649c;
    private IRequestInterceptor d;
    private final boolean e;

    public LynxDynamicComponentProvider() {
        this(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxDynamicComponentProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/annie/service/resource/Response;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.b.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends m implements Function1<Response, ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LynxDynamicComponentProvider f1655a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1656b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ a.a f1657c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(LynxDynamicComponentProvider lynxDynamicComponentProvider, String str, a.a aVar) {
            super(1);
            a.a aVar2 = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite");
            this.f1655a = lynxDynamicComponentProvider;
            this.f1656b = str;
            this.f1657c = aVar2;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Response) ZeusTransformUtils.preCheckCast(obj, Response.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Response response) {
            l.d(response, "it");
            this.f1655a.f1649c.remove(this.f1656b);
            if (this.f1655a.f1647a) {
                return;
            }
            byte[] c2 = response.c();
            IRequestInterceptor iRequestInterceptor = this.f1655a.d;
            if (iRequestInterceptor != null) {
                iRequestInterceptor.b(this.f1656b, AnnieResType.LYNX_CHILD_RESOURCE, IHybridComponent.b.LYNX, response.a());
            }
            if (c2 != null) {
                a.a aVar = this.f1657c;
                if (aVar != null) {
                    aVar.a(c2, (Throwable) null);
                    return;
                }
                return;
            }
            a.a aVar2 = this.f1657c;
            if (aVar2 != null) {
                aVar2.a((byte[]) null, new Throwable(response.getF1873a()));
            }
        }
    }

    public LynxDynamicComponentProvider(boolean z) {
        this.e = z;
        AnnieTemplateFetcherProvider e = AnnieLynxEnv.f1634b.a().getE();
        this.f1648b = e != null ? e.a() : null;
        this.f1649c = new ConcurrentHashMap<>();
    }

    public /* synthetic */ LynxDynamicComponentProvider(boolean z, int i, g gVar) {
        this((i & 1) != 0 ? false : z);
    }

    public static final /* synthetic */ void a(LynxDynamicComponentProvider lynxDynamicComponentProvider, String str, a.a aVar) {
        lynxDynamicComponentProvider.c(str, (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.annie.card.base.IResourceProvider
    public ConcurrentHashMap<String, RequestTask> a() {
        return this.f1649c;
    }

    public void a(String str, a.a aVar) {
        a.a aVar2 = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite");
        if (this.f1647a) {
            return;
        }
        if (str == null) {
            if (aVar2 != null) {
                aVar2.a((byte[]) null, new Throwable("url is null"));
            }
        } else if (this.e) {
            AsyncTask.THREAD_POOL_EXECUTOR.execute((Runnable) ZeusTransformUtils.preCheckCast(new a(this, str, aVar2), Runnable.class, "com.byted.broadcast.lite"));
        } else {
            b(str, aVar2);
        }
    }

    /* compiled from: LynxDynamicComponentProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/annie/lynx/resource/LynxDynamicComponentProvider$loadDynamicComponent$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.b.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LynxDynamicComponentProvider f1652a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1653b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ a.a f1654c;

        a(LynxDynamicComponentProvider lynxDynamicComponentProvider, String str, a.a aVar) {
            a.a aVar2 = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite");
            this.f1652a = lynxDynamicComponentProvider;
            this.f1653b = str;
            this.f1654c = aVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LynxDynamicComponentProvider.a(this.f1652a, this.f1653b, this.f1654c);
        }
    }

    private final void b(String str, a.a aVar) {
        a.a aVar2 = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite");
        com.lynx.tasm.component.a aVar3 = this.f1648b;
        if (aVar3 != null) {
            aVar3.a(str, aVar2);
        } else if (aVar2 != null) {
            aVar2.a((byte[]) null, new Throwable("provider is null"));
        }
    }

    private final void c(String str, a.a aVar) {
        a.a aVar2 = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite");
        Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        IRequestInterceptor iRequestInterceptor = this.d;
        if (iRequestInterceptor != null) {
            iRequestInterceptor.a(str, AnnieResType.COMPONENT, IHybridComponent.b.LYNX, map);
        }
        RequestTask b2 = ResourceLoaderHelper.b(str, AnnieResType.LYNX_CHILD_RESOURCE, IHybridComponent.b.LYNX, map, (Function1) ZeusTransformUtils.preCheckCast(new b(this, str, aVar2), Function1.class, "com.byted.broadcast.lite"));
        if (b2 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(this.f1649c, Map.class, "com.byted.broadcast.lite")).put(str, b2);
            if (b2 != null) {
                return;
            }
        }
        if (aVar2 != null) {
            aVar2.a((byte[]) null, new Throwable("gecko loader is null"));
            ab abVar = ab.a;
        }
    }

    public void b() {
        this.f1647a = true;
        IResourceProvider.a.a(this);
    }

    public void a(IRequestInterceptor iRequestInterceptor) {
        IRequestInterceptor iRequestInterceptor2 = (IRequestInterceptor) ZeusTransformUtils.wrapperContextForParams(iRequestInterceptor, IRequestInterceptor.class, "com.byted.broadcast.lite");
        l.d(iRequestInterceptor2, "interceptor");
        this.d = iRequestInterceptor2;
    }
}
