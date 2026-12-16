package com.bytedance.android.live.effect.api;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.effect.composer.LiveComposerManagerB;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.IAppInfo;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.ss.android.ugc.effectmanager.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.k;

/* compiled from: LiveEffectContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\fJ\u0006\u0010\u0010\u001a\u00020\fJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\nJ\b\u0010\u0018\u001a\u00020\u0004H\u0002J\u0006\u0010\u0019\u001a\u00020\u000eJ\u0006\u0010\u001a\u001a\u00020\u000eR\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/live/effect/api/LiveEffectContext;", "", "()V", "effectManager", "Lcom/ss/android/ugc/effectmanager/EffectManager;", "getEffectManager", "()Lcom/ss/android/ugc/effectmanager/EffectManager;", "effectManager$delegate", "Lkotlin/Lazy;", "hostService", "Lcom/bytedance/android/live/effect/api/IHostLiveService;", "sLiveCameraResStoragePath", "", "getEffectStatus", "", "getFilterName", "getModelFilePath", "getResourceFinder", "Lcom/bef/effectsdk/ResourceFinder;", "context", "Landroid/content/Context;", "init", "", NotificationCompat.CATEGORY_SERVICE, "initEffectManager", "isIntensityDefault", "isOpenFilter", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.b.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveEffectContext {
    private static final List<com.ss.android.ugc.effectmanager.b.a.a.a> h;
    private static final g i;
    private static final g j;
    private static final g k;

    /* renamed from: b, reason: collision with root package name */
    private IHostLiveService f3808b;

    /* renamed from: c, reason: collision with root package name */
    private final g f3809c = h.a(k.a, (Function0) ZeusTransformUtils.preCheckCast(new e(), Function0.class, "com.byted.broadcast.lite"));

    /* renamed from: a, reason: collision with root package name */
    public static final a f3807a = new a(null);
    private static final String d = d;
    private static final String d = d;
    private static final String e = e;
    private static final String e = e;
    private static final int f = 3;
    private static final String g = g;
    private static final String g = g;

    public static final LiveEffectContext f() {
        return f3807a.a();
    }

    public static final ILiveComposerManager g() {
        return f3807a.b();
    }

    public static final h h() {
        return f3807a.c();
    }

    public final com.ss.android.ugc.effectmanager.e a() {
        return (com.ss.android.ugc.effectmanager.e) ZeusTransformUtils.preCheckCast(this.f3809c.a(), com.ss.android.ugc.effectmanager.e.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveEffectContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/ss/android/ugc/effectmanager/EffectManager;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.b.k$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e extends m implements Function0<com.ss.android.ugc.effectmanager.e> {
        e() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.ss.android.ugc.effectmanager.e invoke() {
            return LiveEffectContext.this.i();
        }
    }

    public final IHostLiveService b() {
        IHostLiveService iHostLiveService = this.f3808b;
        if (iHostLiveService == null) {
            l.a();
        }
        return iHostLiveService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.ss.android.ugc.effectmanager.e i() {
        String str;
        IHostLiveService iHostLiveService;
        com.ss.android.ugc.effectmanager.a b2;
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
        if (!com.bytedance.android.livesdk.utils.k.a()) {
            str = "online";
        } else if (iHostContext == null || (str = iHostContext.getChannel()) == null) {
            str = "local_test";
        }
        if (!com.ss.android.ugc.effectmanager.b.a() && (iHostLiveService = this.f3808b) != null && (b2 = iHostLiveService.b()) != null) {
            com.ss.android.ugc.effectmanager.b.a(b2);
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "ResUtil.getContext()");
        d.a aVar = new d.a();
        l.b(iHostContext, "hostContext");
        d.a a2 = aVar.a(iHostContext.getHostEffectAccessKey());
        IAppInfo appInfo = BDLiveSdk.getAppInfo();
        if (appInfo == null) {
            l.a();
        }
        d.a i2 = a2.h(String.valueOf(appInfo.appId())).i("zh-Hans");
        IAppInfo appInfo2 = BDLiveSdk.getAppInfo();
        if (appInfo2 == null) {
            l.a();
        }
        d.a a3 = i2.c(String.valueOf(appInfo2.versionCode())).b("11.5.0").e(e).d(str).f(Build.MODEL).g("CN").a(f).a(new File(context.getExternalFilesDir(""), d)).a((com.ss.android.ugc.effectmanager.common.a.b) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.effect.utils.a(), com.ss.android.ugc.effectmanager.common.a.b.class, "com.byted.broadcast.lite")).a((com.ss.android.ugc.effectmanager.common.a.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.effect.utils.c(), com.ss.android.ugc.effectmanager.common.a.a.class, "com.byted.broadcast.lite")).a(h).a(context);
        if (com.ss.android.ugc.effectmanager.b.a()) {
            com.ss.android.ugc.effectmanager.b b3 = com.ss.android.ugc.effectmanager.b.b();
            l.b(b3, "DownloadableModelSupport.getInstance()");
            a3.a(b3.c());
        }
        com.ss.android.ugc.effectmanager.e eVar = new com.ss.android.ugc.effectmanager.e();
        eVar.a(a3.a());
        return eVar;
    }

    /* compiled from: LiveEffectContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R!\u0010\u000e\u001a\u00020\u000f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u0011\u0010\u0012R!\u0010\u0015\u001a\u00020\u00168FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u0012\u0004\b\u0017\u0010\u0002\u001a\u0004\b\u0018\u0010\u0019R!\u0010\u001b\u001a\u00020\u001c8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b \u0010\u0014\u0012\u0004\b\u001d\u0010\u0002\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/bytedance/android/live/effect/api/LiveEffectContext$Companion;", "", "()V", "EFFECT_DIR", "", "EFFECT_HOST_LIST", "", "Lcom/ss/android/ugc/effectmanager/link/model/host/Host;", "EFFECT_RETRY_COUNT", "", "FILTER_DIRECTORY", "PLATFORM", "TAG", "THREAD_NAME", "composerManager", "Lcom/bytedance/android/live/effect/api/ILiveComposerManager;", "composerManager$annotations", "getComposerManager", "()Lcom/bytedance/android/live/effect/api/ILiveComposerManager;", "composerManager$delegate", "Lkotlin/Lazy;", "effectService", "Lcom/bytedance/android/live/effect/api/ILiveEffectService;", "effectService$annotations", "getEffectService", "()Lcom/bytedance/android/live/effect/api/ILiveEffectService;", "effectService$delegate", "instance", "Lcom/bytedance/android/live/effect/api/LiveEffectContext;", "instance$annotations", "getInstance", "()Lcom/bytedance/android/live/effect/api/LiveEffectContext;", "instance$delegate", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.b.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        public final LiveEffectContext a() {
            g gVar = LiveEffectContext.i;
            a aVar = LiveEffectContext.f3807a;
            return (LiveEffectContext) ZeusTransformUtils.preCheckCast(gVar.a(), LiveEffectContext.class, "com.byted.broadcast.lite");
        }

        public final ILiveComposerManager b() {
            g gVar = LiveEffectContext.j;
            a aVar = LiveEffectContext.f3807a;
            return (ILiveComposerManager) ZeusTransformUtils.preCheckCast(gVar.a(), ILiveComposerManager.class, "com.byted.broadcast.lite");
        }

        public final h c() {
            g gVar = LiveEffectContext.k;
            a aVar = LiveEffectContext.f3807a;
            return (h) ZeusTransformUtils.preCheckCast(gVar.a(), h.class, "com.byted.broadcast.lite");
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    static {
        Uri.Builder scheme = new Uri.Builder().scheme("https");
        IService a2 = com.bytedance.android.live.m.e.a(IHostNetwork.class);
        l.b(a2, "ServiceManager.getServic…IHostNetwork::class.java)");
        String hostDomain = ((IHostNetwork) ZeusTransformUtils.preCheckCast(a2, IHostNetwork.class, "com.byted.broadcast.lite")).getHostDomain();
        l.b(hostDomain, "(ServiceManager.getServi…::class.java).hostDomain)");
        h = s.a(new com.ss.android.ugc.effectmanager.b.a.a.a(scheme.authority((String) ZeusTransformUtils.preCheckCast(s.i(n.b((CharSequence) ZeusTransformUtils.preCheckCast(hostDomain, CharSequence.class, "com.byted.broadcast.lite"), new String[]{"//"}, false, 0, 6, (Object) null)), String.class, "com.byted.broadcast.lite")).path("open").build().toString()));
        i = h.a(k.a, (Function0) ZeusTransformUtils.preCheckCast(d.f3812a, Function0.class, "com.byted.broadcast.lite"));
        j = h.a(k.a, (Function0) ZeusTransformUtils.preCheckCast(b.f3810a, Function0.class, "com.byted.broadcast.lite"));
        k = h.a(k.a, (Function0) ZeusTransformUtils.preCheckCast(c.f3811a, Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveEffectContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/effect/api/LiveEffectContext;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.b.k$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d extends m implements Function0<LiveEffectContext> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f3812a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveEffectContext invoke() {
            return new LiveEffectContext();
        }
    }

    /* compiled from: LiveEffectContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/effect/composer/LiveComposerManagerB;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.b.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<LiveComposerManagerB> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f3810a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveComposerManagerB invoke() {
            return new LiveComposerManagerB();
        }
    }

    /* compiled from: LiveEffectContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/effect/LiveEffectService;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.b.k$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c extends m implements Function0<com.bytedance.android.live.effect.e> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f3811a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.live.effect.e invoke() {
            return new com.bytedance.android.live.effect.e();
        }
    }
}
