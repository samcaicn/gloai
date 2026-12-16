package com.bytedance.android.annie.lynx.resource;

import android.net.Uri;
import android.os.AsyncTask;
import android.webkit.WebResourceResponse;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.card.base.IRequestInterceptor;
import com.bytedance.android.annie.card.base.IResourceProvider;
import com.bytedance.android.annie.lynx.AnnieLynxEnv;
import com.bytedance.android.annie.lynx.resource.ILoadTemplateCallback;
import com.bytedance.android.annie.lynx.service.AnnieTemplateProvider;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.service.resource.AnnieResourceLoader;
import com.bytedance.android.annie.service.resource.RequestTask;
import com.bytedance.android.annie.service.resource.Response;
import com.bytedance.android.annie.util.ThreadUtils;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.provider.a;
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
import kotlin.n;
import kotlin.o;
import kotlin.p;
import kotlin.t;

/* compiled from: LynxTemplateProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002J\u0014\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016J&\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0004H\u0002J\b\u0010\u0018\u001a\u00020\u0001H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0014H\u0002J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eJ\u001a\u0010\u001f\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010#\u001a\u00020 H\u0016J\u0010\u0010$\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u000e\u0010%\u001a\u00020 2\u0006\u0010!\u001a\u00020\u000bJ\u001a\u0010&\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u001a\u0010'\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J*\u0010(\u001a\u001c\u0012\u0004\u0012\u00020*\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0018\u00010)0)2\u0006\u0010\u0016\u001a\u00020\u0014H\u0002R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/bytedance/android/annie/lynx/resource/LynxTemplateProvider;", "Lcom/lynx/tasm/provider/AbsTemplateProvider;", "Lcom/bytedance/android/annie/card/base/IResourceProvider;", "useForestLoader", "", "(Z)V", "defaultTemplateProvider", "interceptor", "Lcom/bytedance/android/annie/card/base/IRequestInterceptor;", "isRelease", "loadTemplateCallback", "Lcom/bytedance/android/annie/lynx/resource/ILoadTemplateCallback;", "requestMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/bytedance/android/annie/service/resource/RequestTask;", "getPath", "url", "getPendingRequest", "getVerifyTemplate", "", "path", "template", "check", "initDefaultTemplateProvider", "lepusReadU32", "", "b", "loadLocalResource", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "loadTemplate", "", "callback", "Lcom/lynx/tasm/provider/AbsTemplateProvider$Callback;", "release", "setRequestInterceptor", "setTemplateCallback", "useDefaultLoader", "useGeckoLoader", "verifyTemplateFromGecko", "Lkotlin/Pair;", "Lcom/bytedance/android/annie/lynx/resource/VerifyTemplateType;", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.lynx.b.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LynxTemplateProvider extends com.lynx.tasm.provider.a implements IResourceProvider {

    /* renamed from: a, reason: collision with root package name */
    private volatile boolean f1666a;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, RequestTask> f1667b;

    /* renamed from: c, reason: collision with root package name */
    private final com.lynx.tasm.provider.a f1668c;
    private ILoadTemplateCallback d;
    private IRequestInterceptor e;
    private final boolean f;

    public LynxTemplateProvider() {
        this(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxTemplateProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.lynx.b.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LynxTemplateProvider f1670a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1671b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ a.a f1672c;

        a(LynxTemplateProvider lynxTemplateProvider, String str, a.a aVar) {
            a.a aVar2 = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite");
            this.f1670a = lynxTemplateProvider;
            this.f1671b = str;
            this.f1672c = aVar2;
        }

        /* compiled from: LynxTemplateProvider.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/annie/service/resource/Response;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.lynx.b.e$a$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class AnonymousClass1 extends m implements Function1<Response, ab> {
            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((Response) ZeusTransformUtils.preCheckCast(obj, Response.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(final Response response) {
                l.d(response, "it");
                a.this.f1670a.f1667b.remove(a.this.f1671b);
                if (a.this.f1670a.f1666a) {
                    return;
                }
                final byte[] c2 = response.c();
                IRequestInterceptor iRequestInterceptor = a.this.f1670a.e;
                if (iRequestInterceptor != null) {
                    iRequestInterceptor.b(a.this.f1671b, AnnieResType.LYNX_TEMPLATE, IHybridComponent.b.LYNX, response.a());
                }
                ILoadTemplateCallback iLoadTemplateCallback = a.this.f1670a.d;
                if (iLoadTemplateCallback != null) {
                    iLoadTemplateCallback.a(response.getF1874b(), response.getF1875c());
                }
                if (c2 != null) {
                    ThreadUtils.a().post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.annie.lynx.b.e.a.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.a aVar = a.this.f1672c;
                            if (aVar != null) {
                                aVar.a(c2);
                            }
                        }
                    }, Runnable.class, "com.byted.broadcast.lite"));
                } else {
                    ThreadUtils.a().post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.annie.lynx.b.e.a.1.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.a aVar = a.this.f1672c;
                            if (aVar != null) {
                                aVar.a(response.getF1873a());
                            }
                        }
                    }, Runnable.class, "com.byted.broadcast.lite"));
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            IRequestInterceptor iRequestInterceptor = this.f1670a.e;
            if (iRequestInterceptor != null) {
                iRequestInterceptor.a(this.f1671b, AnnieResType.LYNX_TEMPLATE, IHybridComponent.b.LYNX, map);
            }
            RequestTask b2 = ResourceLoaderHelper.b(this.f1671b, AnnieResType.LYNX_TEMPLATE, IHybridComponent.b.LYNX, map, (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, "com.byted.broadcast.lite"));
            if (b2 != null) {
                ((Map) ZeusTransformUtils.preCheckCast(this.f1670a.f1667b, Map.class, "com.byted.broadcast.lite")).put(this.f1671b, b2);
            }
        }
    }

    public LynxTemplateProvider(boolean z) {
        this.f = z;
        this.f1667b = new ConcurrentHashMap<>();
        this.f1668c = c();
    }

    public /* synthetic */ LynxTemplateProvider(boolean z, int i, g gVar) {
        this((i & 1) != 0 ? false : z);
    }

    private final com.lynx.tasm.provider.a c() {
        AnnieTemplateProvider d;
        com.lynx.tasm.provider.a aVar = (com.lynx.tasm.provider.a) ZeusTransformUtils.preCheckCast((Object) null, com.lynx.tasm.provider.a.class, "com.byted.broadcast.lite");
        if (AnnieEnv.f1249c.d().getF984c() && (d = AnnieLynxEnv.f1634b.a().getD()) != null) {
            aVar = d.a();
        }
        if (aVar != null) {
            return aVar;
        }
        LynxEnv e = LynxEnv.e();
        l.b(e, "LynxEnv.inst()");
        com.lynx.tasm.provider.a g = e.g();
        l.b(g, "LynxEnv.inst().templateProvider");
        return g;
    }

    private final void a(String str, a.a aVar) {
        this.f1668c.loadTemplate(str, (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite"));
    }

    public final void a(ILoadTemplateCallback iLoadTemplateCallback) {
        ILoadTemplateCallback iLoadTemplateCallback2 = (ILoadTemplateCallback) ZeusTransformUtils.wrapperContextForParams(iLoadTemplateCallback, ILoadTemplateCallback.class, "com.byted.broadcast.lite");
        l.d(iLoadTemplateCallback2, "callback");
        this.d = iLoadTemplateCallback2;
    }

    private final void b(String str, a.a aVar) {
        AsyncTask.THREAD_POOL_EXECUTOR.execute((Runnable) ZeusTransformUtils.preCheckCast(new a(this, str, (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite")), Runnable.class, "com.byted.broadcast.lite"));
    }

    private final String a(String str) {
        Object f;
        String path;
        try {
            o.a aVar = o.a;
            f = o.f(Uri.parse(str));
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        if (o.b(f)) {
            f = null;
        }
        Uri uri = (Uri) ZeusTransformUtils.preCheckCast(f, Uri.class, "com.byted.broadcast.lite");
        return (uri == null || (path = uri.getPath()) == null) ? "" : path;
    }

    public void loadTemplate(String str, a.a aVar) {
        a.a aVar2 = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        ILoadTemplateCallback iLoadTemplateCallback = this.d;
        if (iLoadTemplateCallback != null) {
            iLoadTemplateCallback.a(str, a(str));
        }
        if (this.f1666a) {
            ILoadTemplateCallback iLoadTemplateCallback2 = this.d;
            if (iLoadTemplateCallback2 != null) {
                ILoadTemplateCallback.a.a(iLoadTemplateCallback2, false, null, 3, null);
                return;
            }
            return;
        }
        if (this.f) {
            b(str, aVar2);
        } else {
            a(str, aVar2);
        }
    }

    public void b() {
        this.f1666a = true;
        IResourceProvider.a.a(this);
    }

    public void a(IRequestInterceptor iRequestInterceptor) {
        IRequestInterceptor iRequestInterceptor2 = (IRequestInterceptor) ZeusTransformUtils.wrapperContextForParams(iRequestInterceptor, IRequestInterceptor.class, "com.byted.broadcast.lite");
        l.d(iRequestInterceptor2, "interceptor");
        this.e = iRequestInterceptor2;
    }

    public final byte[] a(String str, AnnieResType annieResType) {
        Object f;
        l.d(str, "url");
        l.d(annieResType, "resType");
        byte[] bArr = null;
        if (!this.f) {
            try {
                o.a aVar = o.a;
                Uri parse = Uri.parse(str);
                l.b(parse, "Uri.parse(url)");
                f = o.f(parse.getPath());
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                f = o.f(p.a(th));
            }
            if (o.b(f)) {
                f = null;
            }
            String str2 = (String) ZeusTransformUtils.preCheckCast(f, String.class, "com.byted.broadcast.lite");
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            ILoadTemplateCallback iLoadTemplateCallback = this.d;
            if (iLoadTemplateCallback != null) {
                iLoadTemplateCallback.a(str, str3);
            }
            ByteUtil byteUtil = ByteUtil.f1644a;
            WebResourceResponse a2 = AnnieResourceLoader.f1868a.a(str);
            bArr = a(this, str3, byteUtil.a(a2 != null ? a2.getData() : null), false, 4, null);
            ILoadTemplateCallback iLoadTemplateCallback2 = this.d;
            if (iLoadTemplateCallback2 != null) {
                iLoadTemplateCallback2.a(bArr != null, bArr == null ? "cdn" : "gecko");
            }
        }
        return bArr;
    }

    static /* synthetic */ byte[] a(LynxTemplateProvider lynxTemplateProvider, String str, byte[] bArr, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return lynxTemplateProvider.a(str, bArr, z);
    }

    private final byte[] a(String str, byte[] bArr, boolean z) {
        Integer num;
        Integer num2;
        if (!z) {
            return bArr;
        }
        if (bArr == null) {
            return null;
        }
        n<VerifyTemplateType, n<Integer, Integer>> a2 = a(bArr);
        VerifyTemplateType verifyTemplateType = (VerifyTemplateType) ZeusTransformUtils.preCheckCast(a2.c(), VerifyTemplateType.class, "com.byted.broadcast.lite");
        n nVar = (n) ZeusTransformUtils.preCheckCast(a2.d(), n.class, "com.byted.broadcast.lite");
        if (verifyTemplateType == VerifyTemplateType.VERIFY_SUCCEED) {
            return bArr;
        }
        ILoadTemplateCallback iLoadTemplateCallback = this.d;
        if (iLoadTemplateCallback != null) {
            String e = verifyTemplateType.getE();
            int i = 0;
            int intValue = (nVar == null || (num2 = (Integer) ZeusTransformUtils.preCheckCast(nVar.a(), Integer.class, "com.byted.broadcast.lite")) == null) ? 0 : num2.intValue();
            if (nVar != null && (num = (Integer) ZeusTransformUtils.preCheckCast(nVar.b(), Integer.class, "com.byted.broadcast.lite")) != null) {
                i = num.intValue();
            }
            iLoadTemplateCallback.a(e, str, intValue, i);
        }
        return null;
    }

    private final n<VerifyTemplateType, n<Integer, Integer>> a(byte[] bArr) {
        if (bArr.length == 0) {
            return t.a(VerifyTemplateType.EMPTY_FILE, (Object) null);
        }
        int b2 = bArr.length < 4 ? -1 : b(bArr);
        if (b2 != bArr.length) {
            return t.a(VerifyTemplateType.BROKEN_FILE, t.a(Integer.valueOf(b2), Integer.valueOf(bArr.length)));
        }
        return t.a(VerifyTemplateType.VERIFY_SUCCEED, (Object) null);
    }

    private final int b(byte[] bArr) {
        return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
    }

    @Override // com.bytedance.android.annie.card.base.IResourceProvider
    public ConcurrentHashMap<String, RequestTask> a() {
        return this.f1667b;
    }
}
