package com.bytedance.android.annie.card.web.resource;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import androidx.core.os.EnvironmentCompat;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.card.base.IRequestInterceptor;
import com.bytedance.android.annie.card.base.IResourceProvider;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.service.resource.RequestTask;
import com.bytedance.android.annie.service.resource.Response;
import com.bytedance.android.annie.service.setting.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;

/* compiled from: WebResourceProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 )2\u00020\u0001:\u0001)B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0014\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0016J8\u0010\u0018\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0002J\u001c\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001b0\"2\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J&\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00160\"2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001c\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00160\"2\u0006\u0010\u0019\u001a\u00020\u0013JD\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00160\"2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0002J\b\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020'2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR#\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\u00030\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/bytedance/android/annie/card/web/resource/WebResourceProvider;", "Lcom/bytedance/android/annie/card/base/IResourceProvider;", "useForestLoader", "", "disableForestCdn", "(ZZ)V", "disableWeViewLoad", "kotlin.jvm.PlatformType", "Ljava/lang/Boolean;", "forceUseForest", "getForceUseForest", "()Ljava/lang/Boolean;", "forceUseForest$delegate", "Lkotlin/Lazy;", "interceptor", "Lcom/bytedance/android/annie/card/base/IRequestInterceptor;", "isRelease", "requestMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/bytedance/android/annie/service/resource/RequestTask;", "defaultResource", "Landroid/webkit/WebResourceResponse;", "getPendingRequest", "getRequestTask", "url", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "containerType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "otherParams", "", "", "interceptResult", "Lkotlin/Pair;", "loadAllResource", "loadResource", "realLoadResource", "release", "", "setRequestInterceptor", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.web.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebResourceProvider implements IResourceProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1397a = new a(null);
    private static final List<String> i = s.c(new String[]{".js", ".html", ".css"});
    private static final List<String> j = s.c(new String[]{".js", ".html", ".css", ".json", ".ico", ".jpeg", ".webp", ".jpg", ".png", ".gif", ".wott", ".svg", ".ttf"});

    /* renamed from: b, reason: collision with root package name */
    private volatile boolean f1398b;

    /* renamed from: c, reason: collision with root package name */
    private final ConcurrentHashMap<String, RequestTask> f1399c;
    private final Boolean d;
    private IRequestInterceptor e;
    private final g f;
    private final boolean g;
    private final boolean h;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WebResourceProvider() {
        /*
            r3 = this;
            r0 = 0
            r1 = 3
            r2 = 0
            r3.<init>(r0, r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.card.web.resource.WebResourceProvider.<init>():void");
    }

    private final Boolean d() {
        return (Boolean) ZeusTransformUtils.preCheckCast(this.f.a(), Boolean.class, "com.byted.broadcast.lite");
    }

    public WebResourceProvider(boolean z, boolean z2) {
        this.g = z;
        this.h = z2;
        this.f1399c = new ConcurrentHashMap<>();
        d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.K;
        l.b(dVar, "AnnieConfigSettingKeys.D…E_WEB_VIEW_RETRY_RESOURCE");
        this.d = (Boolean) ZeusTransformUtils.preCheckCast(dVar.a(), Boolean.class, "com.byted.broadcast.lite");
        this.f = h.a((Function0) ZeusTransformUtils.preCheckCast(b.f1400a, Function0.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ WebResourceProvider(boolean z, boolean z2, int i2, kotlin.jvm.internal.g gVar) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2);
    }

    /* compiled from: WebResourceProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.b.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f1400a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.G;
            l.b(dVar, "AnnieConfigSettingKeys.FORCE_USE_FOREST");
            return (Boolean) ZeusTransformUtils.preCheckCast(dVar.a(), Boolean.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x003b, code lost:
    
        if (r1.booleanValue() != false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.n<java.lang.String, android.webkit.WebResourceResponse> a(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.d(r5, r0)
            kotlin.n r0 = r4.b(r5)
            java.lang.Object r1 = r0.c()
            java.lang.Class<java.lang.Boolean> r2 = java.lang.Boolean.class
            java.lang.String r3 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            java.lang.Object r0 = r0.d()
            java.lang.Class<com.bytedance.android.annie.a.f.a> r2 = com.bytedance.android.annie.api.resource.AnnieResType.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r3)
            com.bytedance.android.annie.a.f.a r0 = (com.bytedance.android.annie.api.resource.AnnieResType) r0
            boolean r2 = r4.g
            if (r2 == 0) goto L42
            if (r1 != 0) goto L3d
            java.lang.Boolean r1 = r4.d()
            java.lang.String r2 = "forceUseForest"
            kotlin.jvm.internal.l.b(r1, r2)
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L42
        L3d:
            kotlin.n r5 = r4.a(r5, r0)
            goto L53
        L42:
            com.bytedance.android.annie.service.o.a r0 = com.bytedance.android.annie.service.resource.AnnieResourceLoader.f1868a
            android.webkit.WebResourceResponse r5 = r0.a(r5)
            if (r5 == 0) goto L4d
            java.lang.String r0 = "gecko"
            goto L4f
        L4d:
            java.lang.String r0 = "cdn"
        L4f:
            kotlin.n r5 = kotlin.t.a(r0, r5)
        L53:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.card.web.resource.WebResourceProvider.a(java.lang.String):kotlin.n");
    }

    private final n<Boolean, AnnieResType> b(String str) {
        Object obj;
        AnnieResType annieResType;
        if (kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) || !kotlin.e.n.b(str, "http", false, 2, (Object) null)) {
            return t.a(false, AnnieResType.UNKNOWN);
        }
        Uri parse = Uri.parse(str);
        l.b(parse, "Uri.parse(url)");
        String path = parse.getPath();
        if (path != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(j, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (kotlin.e.n.c(path, (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                    break;
                }
            }
            Boolean valueOf = Boolean.valueOf(obj != null);
            if (kotlin.e.n.c(path, ".html", false, 2, (Object) null)) {
                annieResType = AnnieResType.WEB_MAIN_RESOURCE;
            } else {
                annieResType = AnnieResType.WEB_CHILD_RESOURCE;
            }
            n<Boolean, AnnieResType> a2 = t.a(valueOf, annieResType);
            if (a2 != null) {
                return a2;
            }
        }
        return t.a(false, AnnieResType.UNKNOWN);
    }

    private final n<String, WebResourceResponse> a(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, ? extends Object> map) {
        RequestTask b2 = b(str, annieResType, bVar, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
        if (b2 != null) {
            if (this.f1398b) {
                return t.a(EnvironmentCompat.MEDIA_UNKNOWN, new WebResourceResponse("", "", null));
            }
            ((Map) ZeusTransformUtils.preCheckCast(this.f1399c, Map.class, "com.byted.broadcast.lite")).put(str, b2);
            Response a2 = b2.a();
            if (a2 != null) {
                this.f1399c.remove(str);
                if (a2.getD()) {
                    return t.a(EnvironmentCompat.MEDIA_UNKNOWN, new WebResourceResponse("", "", null));
                }
                String f1875c = a2.getF1875c();
                WebResourceResponse b3 = a2.b();
                if (b3 == null) {
                    b3 = e();
                }
                n<String, WebResourceResponse> a3 = t.a(f1875c, b3);
                IRequestInterceptor iRequestInterceptor = this.e;
                if (iRequestInterceptor != null) {
                    iRequestInterceptor.b(str, annieResType, bVar, a2.a());
                }
                return a3;
            }
        }
        return t.a(EnvironmentCompat.MEDIA_UNKNOWN, e());
    }

    private final RequestTask b(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, ? extends Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (this.h) {
            return ResourceLoaderHelper.b(str, annieResType, bVar, map2);
        }
        return ResourceLoaderHelper.a(str, annieResType, bVar, map2);
    }

    private final n<String, WebResourceResponse> a(String str, AnnieResType annieResType) {
        Map<String, ? extends Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        IRequestInterceptor iRequestInterceptor = this.e;
        if (iRequestInterceptor != null) {
            iRequestInterceptor.a(str, annieResType, IHybridComponent.b.H5, map);
        }
        return a(str, annieResType, IHybridComponent.b.H5, map);
    }

    private final WebResourceResponse e() {
        Boolean bool = this.d;
        l.b(bool, "disableWeViewLoad");
        if (!bool.booleanValue() || this.h) {
            return null;
        }
        return new WebResourceResponse("", "", null);
    }

    @Override // com.bytedance.android.annie.card.base.IResourceProvider
    public ConcurrentHashMap<String, RequestTask> a() {
        return this.f1399c;
    }

    public void b() {
        this.f1398b = true;
        IResourceProvider.a.a(this);
    }

    public void a(IRequestInterceptor iRequestInterceptor) {
        IRequestInterceptor iRequestInterceptor2 = (IRequestInterceptor) ZeusTransformUtils.wrapperContextForParams(iRequestInterceptor, IRequestInterceptor.class, "com.byted.broadcast.lite");
        l.d(iRequestInterceptor2, "interceptor");
        this.e = iRequestInterceptor2;
    }

    /* compiled from: WebResourceProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/card/web/resource/WebResourceProvider$Companion;", "", "()V", "AVAILABLE_SUFFIX", "", "", "IMPORTANT_SUFFIX", "getIMPORTANT_SUFFIX", "()Ljava/util/List;", "SUFFIX_CSS", "SUFFIX_HTML", "SUFFIX_JS", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.web.b.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final List<String> a() {
            return WebResourceProvider.i;
        }
    }
}
