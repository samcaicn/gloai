package com.bytedance.android.annie.lynx.resource;

import android.os.AsyncTask;
import android.webkit.WebResourceResponse;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.card.base.IRequestInterceptor;
import com.bytedance.android.annie.card.base.IResourceProvider;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.service.resource.AnnieResourceLoader;
import com.bytedance.android.annie.service.resource.RequestTask;
import com.bytedance.android.annie.service.resource.Response;
import com.lynx.tasm.provider.f;
import com.lynx.tasm.provider.g;
import com.lynx.tasm.provider.h;
import com.lynx.tasm.provider.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: LynxExternalJSProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u000f\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0014\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016J;\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00062!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00110\u0015H\u0002JQ\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00062\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001c2!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00110\u0015H\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0016J$\u0010\u001e\u001a\u00020\u00112\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030 H\u0016J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/annie/lynx/resource/LynxExternalJSProvider;", "Lcom/lynx/tasm/provider/LynxResourceProvider;", "", "", "Lcom/bytedance/android/annie/card/base/IResourceProvider;", "useForestLoader", "", "(Z)V", "interceptor", "Lcom/bytedance/android/annie/card/base/IRequestInterceptor;", "isRelease", "requestMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/bytedance/android/annie/service/resource/RequestTask;", "getPendingRequest", "loadResource", "", "url", "loadLocal", "callback", "Lkotlin/Function1;", "Lcom/bytedance/android/annie/service/resource/Response;", "Lkotlin/ParameterName;", "name", "response", "realLoadResource", "otherParams", "", "release", "request", "Lcom/lynx/tasm/provider/LynxResourceRequest;", "Lcom/lynx/tasm/provider/LynxResourceCallback;", "setRequestInterceptor", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.lynx.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LynxExternalJSProvider extends g<Object, byte[]> implements IResourceProvider {

    /* renamed from: a, reason: collision with root package name */
    private volatile boolean f1658a;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, RequestTask> f1659b;

    /* renamed from: c, reason: collision with root package name */
    private IRequestInterceptor f1660c;
    private final boolean d;

    public LynxExternalJSProvider() {
        this(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxExternalJSProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.b.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f1663b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f1664c;

        a(h hVar, f fVar) {
            this.f1663b = hVar;
            this.f1664c = fVar;
        }

        /* compiled from: LynxExternalJSProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/annie/service/resource/Response;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.lynx.b.d$a$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class AnonymousClass1 extends m implements Function1<Response, ab> {
            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((Response) ZeusTransformUtils.preCheckCast(obj, Response.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(Response response) {
                l.d(response, "it");
                LynxExternalJSProvider.this.f1659b.remove(a.this.f1663b.a());
                if (LynxExternalJSProvider.this.f1658a) {
                    return;
                }
                byte[] c2 = response.c();
                IRequestInterceptor iRequestInterceptor = LynxExternalJSProvider.this.f1660c;
                if (iRequestInterceptor != null) {
                    String a2 = a.this.f1663b.a();
                    l.b(a2, "request.url");
                    iRequestInterceptor.b(a2, AnnieResType.LYNX_CHILD_RESOURCE, IHybridComponent.b.LYNX, response.a());
                }
                if (c2 != null) {
                    a.this.f1664c.a(i.a(c2));
                    if (c2 != null) {
                        return;
                    }
                }
                f fVar = a.this.f1664c;
                i a3 = i.a(-1, new Throwable(response.getF1873a()));
                if (a3 != null) {
                    fVar.a(a3);
                    ab abVar = ab.a;
                    return;
                }
                throw new u("null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.ByteArray>");
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!LynxExternalJSProvider.this.d) {
                ByteUtil byteUtil = ByteUtil.f1644a;
                AnnieResourceLoader annieResourceLoader = AnnieResourceLoader.f1868a;
                String a2 = this.f1663b.a();
                l.b(a2, "request.url");
                WebResourceResponse a3 = annieResourceLoader.a(a2);
                byte[] a4 = byteUtil.a(a3 != null ? a3.getData() : null);
                if (a4 != null) {
                    this.f1664c.a(i.a(a4));
                    return;
                }
            }
            LynxExternalJSProvider lynxExternalJSProvider = LynxExternalJSProvider.this;
            String a5 = this.f1663b.a();
            l.b(a5, "request.url");
            LynxExternalJSProvider.a(lynxExternalJSProvider, a5, LynxExternalJSProvider.this.d, (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, "com.byted.broadcast.lite"));
        }
    }

    public LynxExternalJSProvider(boolean z) {
        this.d = z;
        this.f1659b = new ConcurrentHashMap<>();
    }

    public /* synthetic */ LynxExternalJSProvider(boolean z, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? false : z);
    }

    public static final /* synthetic */ void a(LynxExternalJSProvider lynxExternalJSProvider, String str, boolean z, Function1 function1) {
        lynxExternalJSProvider.a(str, z, (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite"));
    }

    public void a(h<Object> hVar, f<byte[]> fVar) {
        l.d(hVar, "request");
        l.d(fVar, "callback");
        if (this.f1658a) {
            return;
        }
        AsyncTask.THREAD_POOL_EXECUTOR.execute((Runnable) ZeusTransformUtils.preCheckCast(new a(hVar, fVar), Runnable.class, "com.byted.broadcast.lite"));
    }

    private final void a(String str, boolean z, Function1<? super Response, ab> function1) {
        Function1<? super Response, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Map<String, ? extends Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        IRequestInterceptor iRequestInterceptor = this.f1660c;
        if (iRequestInterceptor != null) {
            iRequestInterceptor.a(str, AnnieResType.LYNX_CHILD_RESOURCE, IHybridComponent.b.LYNX, map);
        }
        a(str, z, map, function12);
    }

    private final void a(String str, boolean z, Map<String, ? extends Object> map, Function1<? super Response, ab> function1) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        if (z) {
            RequestTask b2 = ResourceLoaderHelper.b(str, AnnieResType.LYNX_CHILD_RESOURCE, IHybridComponent.b.LYNX, map2, function12);
            if (b2 != null) {
                ((Map) ZeusTransformUtils.preCheckCast(this.f1659b, Map.class, "com.byted.broadcast.lite")).put(str, b2);
                return;
            }
            return;
        }
        RequestTask a2 = ResourceLoaderHelper.a(str, AnnieResType.LYNX_CHILD_RESOURCE, IHybridComponent.b.LYNX, map2, function12);
        if (a2 != null) {
            ((Map) ZeusTransformUtils.preCheckCast(this.f1659b, Map.class, "com.byted.broadcast.lite")).put(str, a2);
        }
    }

    @Override // com.bytedance.android.annie.card.base.IResourceProvider
    public ConcurrentHashMap<String, RequestTask> a() {
        return this.f1659b;
    }

    public void b() {
        this.f1658a = true;
        IResourceProvider.a.a(this);
    }

    public void a(IRequestInterceptor iRequestInterceptor) {
        IRequestInterceptor iRequestInterceptor2 = (IRequestInterceptor) ZeusTransformUtils.wrapperContextForParams(iRequestInterceptor, IRequestInterceptor.class, "com.byted.broadcast.lite");
        l.d(iRequestInterceptor2, "interceptor");
        this.f1660c = iRequestInterceptor2;
    }
}
