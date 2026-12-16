package com.ss.ugc.effectplatform.algorithm;

import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.algorithm.ILibraryLoader;
import com.ss.ugc.effectplatform.cache.AlgorithmModelCache;
import com.ss.ugc.effectplatform.cache.EffectCacheManager;
import com.ss.ugc.effectplatform.cache.ICache;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.repository.AlgorithmRepository;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: AlgorithmResourceManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0016JC\u0010\u001a\u001a\u00020\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c2\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00160\u001e2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 ¢\u0006\u0002\u0010\"J*\u0010#\u001a\u00020\u001b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00162\u0014\u0010\u001f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001c\u0018\u00010 J\u0006\u0010$\u001a\u00020\u000eJ\b\u0010%\u001a\u00020\u000eH\u0002J\u0006\u0010&\u001a\u00020\u0010J\u0016\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020)2\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/ss/ugc/effectplatform/algorithm/AlgorithmResourceManager;", "", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "(Lcom/ss/ugc/effectplatform/EffectConfig;)V", "algorithmModelCache", "Lcom/ss/ugc/effectplatform/cache/AlgorithmModelCache;", "algorithmRepository", "Lcom/ss/ugc/effectplatform/repository/AlgorithmRepository;", "buildInAssetsManager", "Lcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;", "getEffectConfig", "()Lcom/ss/ugc/effectplatform/EffectConfig;", "effectFetcher", "Lcom/ss/ugc/effectplatform/algorithm/AlgorithmEffectFetcher;", "resourceFinder", "Lcom/ss/ugc/effectplatform/algorithm/AlgorithmModelResourceFinder;", "areRequirementsReady", "", "effect", "Lcom/ss/ugc/effectplatform/model/Effect;", "fetchLocalModelInfo", "", "Lcom/ss/ugc/effectplatform/model/LocalModelInfo;", "requirements", "", "fetchResourcesByRequirementsAndModelNames", "", "", "modelNames", "", "listener", "Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;", "", "([Ljava/lang/String;Ljava/util/Map;Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;)V", "fetchResourcesNeededByRequirements", "getEffectFetcher", "getEffectFetcherInternal", "getResourceFinder", "isEffectReady", "effectPlatform", "Lcom/ss/ugc/effectplatform/EffectPlatform;", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.algorithm.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class AlgorithmResourceManager {
    private static AlgorithmResourceManager h;
    private final AlgorithmModelCache b;
    private BuiltInResourceManager c;

    /* renamed from: d, reason: collision with root package name */
    private AlgorithmModelResourceFinder f1085d;

    /* renamed from: e, reason: collision with root package name */
    private AlgorithmEffectFetcher f1086e;

    /* renamed from: f, reason: collision with root package name */
    private final AlgorithmRepository f1087f;

    /* renamed from: g, reason: collision with root package name */
    private final EffectConfig f1088g;
    public static final a a = new a(null);
    private static ILibraryLoader i = (ILibraryLoader) ZeusTransformUtils.preCheckCast(ILibraryLoader.a.a, ILibraryLoader.class, "com.byted.broadcast.lite");

    @JvmStatic
    public static final synchronized void a(EffectConfig effectConfig) {
        synchronized (AlgorithmResourceManager.class) {
            a.a(effectConfig);
        }
    }

    @JvmStatic
    public static final AlgorithmResourceManager d() {
        return a.a();
    }

    @JvmStatic
    public static final boolean e() {
        return a.b();
    }

    private AlgorithmResourceManager(EffectConfig effectConfig) {
        this.f1088g = effectConfig;
        this.c = new BuiltInResourceManager(effectConfig.getD(), effectConfig.getF());
        ICache a2 = EffectCacheManager.a.a(effectConfig.getI());
        if (a2 == null || !ZeusTransformUtils.instanceOf(a2, AlgorithmModelCache.class)) {
            String i2 = effectConfig.getI();
            String f1070d = effectConfig.getF1070d();
            AlgorithmModelCache algorithmModelCache = new AlgorithmModelCache(i2, f1070d != null ? f1070d.hashCode() : 0, this.c);
            this.b = algorithmModelCache;
            EffectCacheManager.a.a(effectConfig.getI(), (ICache) ZeusTransformUtils.preCheckCast(algorithmModelCache, ICache.class, "com.byted.broadcast.lite"));
        } else {
            this.b = (AlgorithmModelCache) ZeusTransformUtils.preCheckCast(a2, AlgorithmModelCache.class, "com.byted.broadcast.lite");
        }
        if (!AlgorithmRepository.a.b()) {
            AlgorithmRepository.a.a(effectConfig);
        }
        this.f1087f = AlgorithmRepository.a.a();
    }

    public /* synthetic */ AlgorithmResourceManager(EffectConfig effectConfig, kotlin.jvm.internal.g gVar) {
        this(effectConfig);
    }

    public final AlgorithmModelResourceFinder a() {
        AlgorithmModelResourceFinder algorithmModelResourceFinder = this.f1085d;
        if (algorithmModelResourceFinder != null) {
            return algorithmModelResourceFinder;
        }
        AlgorithmModelResourceFinder algorithmModelResourceFinder2 = new AlgorithmModelResourceFinder(this.b, this.c, this.f1088g.getH(), this.f1088g);
        this.f1085d = algorithmModelResourceFinder2;
        return algorithmModelResourceFinder2;
    }

    public final AlgorithmEffectFetcher b() {
        return f();
    }

    private final AlgorithmEffectFetcher f() {
        AlgorithmEffectFetcher algorithmEffectFetcher = this.f1086e;
        if (algorithmEffectFetcher != null) {
            return algorithmEffectFetcher;
        }
        AlgorithmEffectFetcher algorithmEffectFetcher2 = new AlgorithmEffectFetcher(this.f1088g, ModelConfigArbiter.a.b(this.f1088g), this.c, this.b);
        this.f1086e = algorithmEffectFetcher2;
        return algorithmEffectFetcher2;
    }

    public final boolean a(Effect effect) {
        l.d(effect, "effect");
        return this.f1087f.a(effect);
    }

    public final boolean a(EffectPlatform effectPlatform, Effect effect) {
        l.d(effectPlatform, "effectPlatform");
        l.d(effect, "effect");
        long a2 = c.a.b.a.a.a.a();
        boolean a3 = effectPlatform.a(effect) ? a(effect) : false;
        c.a.e.b.a.a("isEffectReady", "effect: " + effect.getEffect_id() + ", name:" + effect.getName() + ", result: " + a3 + ", time cost: " + (c.a.b.a.a.a.a() - a2) + " ms");
        return a3;
    }

    /* compiled from: AlgorithmResourceManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0010\u001a\u00020\u0004H\u0007J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/ss/ugc/effectplatform/algorithm/AlgorithmResourceManager$Companion;", "", "()V", "INSTANCE", "Lcom/ss/ugc/effectplatform/algorithm/AlgorithmResourceManager;", "value", "Lcom/ss/ugc/effectplatform/algorithm/ILibraryLoader;", "libraryLoader", "getLibraryLoader", "()Lcom/ss/ugc/effectplatform/algorithm/ILibraryLoader;", "setLibraryLoader", "(Lcom/ss/ugc/effectplatform/algorithm/ILibraryLoader;)V", "fetchModelList", "", "bussinessId", "", "getInstance", "initialize", "config", "Lcom/ss/ugc/effectplatform/EffectConfig;", "isInitialized", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.algorithm.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final synchronized void a(EffectConfig config) {
            l.d(config, "config");
            if (AlgorithmResourceManager.h == null) {
                AlgorithmResourceManager.h = new AlgorithmResourceManager(config, null);
            } else {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Duplicate initialization"), Throwable.class, "com.byted.broadcast.lite"));
            }
        }

        @JvmStatic
        public final AlgorithmResourceManager a() {
            AlgorithmResourceManager algorithmResourceManager = AlgorithmResourceManager.h;
            if (algorithmResourceManager != null) {
                return algorithmResourceManager;
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("AlgorithmManager has not initialized,call AlgorithmManager#initialize first!"), Throwable.class, "com.byted.broadcast.lite"));
        }

        @JvmStatic
        public final boolean b() {
            return AlgorithmResourceManager.h != null;
        }
    }
}
