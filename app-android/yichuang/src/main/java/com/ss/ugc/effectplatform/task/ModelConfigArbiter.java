package com.ss.ugc.effectplatform.task;

import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.algorithm.AlgorithmModelInfoMemoryCache;
import com.ss.ugc.effectplatform.algorithm.BuiltInResourceManager;
import com.ss.ugc.effectplatform.cache.AlgorithmModelCache;
import com.ss.ugc.effectplatform.cache.EffectCacheManager;
import com.ss.ugc.effectplatform.cache.ICache;
import com.ss.ugc.effectplatform.model.LoadedModelList;
import com.ss.ugc.effectplatform.model.ServerConfig;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.ss.ugc.effectplatform.model.algorithm.SingleAlgorithmModelResponse;
import com.ss.ugc.effectplatform.task.FetchModelListTask;
import com.ss.ugc.effectplatform.task.algorithm.FetchModelInfoByNameTask;
import com.ss.ugc.effectplatform.util.TaskUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.TypeCastException;

/* compiled from: ModelConfigArbiter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0018\u001a\u00020\u0016J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0014\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\tJ$\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0014\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0018\u001a\u00020\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u00060\nj\u0002`\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00110\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/ss/ugc/effectplatform/task/ModelConfigArbiter;", "", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "(Lcom/ss/ugc/effectplatform/EffectConfig;)V", "buildInAssetsManager", "Lcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;", "errorExceptionMap", "Lbytekn/foundation/collections/SharedMutableMap;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "fetchModelListTaskMap", "Lcom/ss/ugc/effectplatform/task/FetchModelListTask;", "fetchModelTaskTryCountMap", "", "fetchSingleModelTaskMap", "Lcom/ss/ugc/effectplatform/task/algorithm/FetchModelInfoByNameTask;", "requireDecidedConfig", "Lcom/ss/ugc/effectplatform/model/LoadedModelList;", "businessId", "forceRequestIfNotExists", "", "requireDecidedConfigNonBlocking", "requestIfNotExists", "requireSingleModel", "Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "modelName", "requireSingleModelNonBlocking", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ModelConfigArbiter {
    public static final a a = new a(null);
    private static final c.a.a.b<String, LoadedModelList> h = new c.a.a.b<>(true);
    private static final c.a.a.b<String, ModelInfo> i = new c.a.a.b<>(true);
    private static c.a.b.b<ModelConfigArbiter> j = new c.a.b.b<>((Object) null);
    private final BuiltInResourceManager b;
    private final c.a.a.b<String, Exception> c;

    /* renamed from: d, reason: collision with root package name */
    private final c.a.a.b<String, FetchModelListTask> f1183d;

    /* renamed from: e, reason: collision with root package name */
    private final c.a.a.b<String, Integer> f1184e;

    /* renamed from: f, reason: collision with root package name */
    private final c.a.a.b<String, FetchModelInfoByNameTask> f1185f;

    /* renamed from: g, reason: collision with root package name */
    private final EffectConfig f1186g;

    private ModelConfigArbiter(EffectConfig effectConfig) {
        this.f1186g = effectConfig;
        this.b = new BuiltInResourceManager(effectConfig.getD(), effectConfig.getF());
        this.c = new c.a.a.b<>(true);
        this.f1183d = new c.a.a.b<>(true);
        this.f1184e = new c.a.a.b<>(true);
        this.f1185f = new c.a.a.b<>(true);
    }

    public /* synthetic */ ModelConfigArbiter(EffectConfig effectConfig, kotlin.jvm.internal.g gVar) {
        this(effectConfig);
    }

    public static /* synthetic */ LoadedModelList a(ModelConfigArbiter modelConfigArbiter, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = false;
        }
        return modelConfigArbiter.a(i2, z);
    }

    public final synchronized LoadedModelList a(int i2, boolean z) {
        String a2;
        c.a.a.b<String, LoadedModelList> bVar;
        a2 = n.a(i2);
        bVar = h;
        if (bVar.get(a2) == null) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(this.f1184e, Map.class, "com.byted.broadcast.lite");
            Object obj = map.get(a2);
            if (obj == null) {
                obj = 0;
                map.put(a2, obj);
            }
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue();
            if (z || intValue < this.f1186g.getP()) {
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(this.f1183d, Map.class, "com.byted.broadcast.lite");
                Object obj2 = map2.get(a2);
                if (obj2 == null) {
                    obj2 = new FetchModelListTask(this.f1186g, this.b, i2, (FetchModelListTask.a) ZeusTransformUtils.preCheckCast(new b(i2, a2), FetchModelListTask.a.class, "com.byted.broadcast.lite"));
                    map2.put(a2, obj2);
                }
                FetchModelListTask fetchModelListTask = (FetchModelListTask) ZeusTransformUtils.preCheckCast(obj2, FetchModelListTask.class, "com.byted.broadcast.lite");
                ((Map) ZeusTransformUtils.preCheckCast(this.f1184e, Map.class, "com.byted.broadcast.lite")).put(a2, Integer.valueOf(intValue + 1));
                fetchModelListTask.c();
                LoadedModelList loadedModelList = (LoadedModelList) ZeusTransformUtils.preCheckCast(bVar.get(a2), LoadedModelList.class, "com.byted.broadcast.lite");
                if (loadedModelList != null) {
                    new c.a.b.b.a().execute((Runnable) ZeusTransformUtils.preCheckCast(new c(loadedModelList, this), Runnable.class, "com.byted.broadcast.lite"));
                }
            }
            if (bVar.get(a2) == null) {
                Exception exc = (Exception) ZeusTransformUtils.preCheckCast(this.c.get(a2), Exception.class, "com.byted.broadcast.lite");
                if (exc != null) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, "com.byted.broadcast.lite"));
                }
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException("error happens when requireDecidedConfig"), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
        return (LoadedModelList) ZeusTransformUtils.preCheckCast(bVar.get(a2), LoadedModelList.class, "com.byted.broadcast.lite");
    }

    /* compiled from: ModelConfigArbiter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\f¸\u0006\u0000"}, d2 = {"com/ss/ugc/effectplatform/task/ModelConfigArbiter$requireDecidedConfig$task$1$1", "Lcom/ss/ugc/effectplatform/task/FetchModelListTask$Callback;", "onFail", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "bid", "", "onResult", "result", "Lcom/ss/ugc/effectplatform/model/ServerConfig;", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.m$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b implements FetchModelListTask.a {
        final /* synthetic */ int b;
        final /* synthetic */ String c;

        b(int i, String str) {
            this.b = i;
            this.c = str;
        }

        @Override // com.ss.ugc.effectplatform.task.FetchModelListTask.a
        public void a(ServerConfig result, int i) {
            kotlin.jvm.internal.l.d(result, "result");
            ((Map) ZeusTransformUtils.preCheckCast(ModelConfigArbiter.a.a(), Map.class, "com.byted.broadcast.lite")).put(this.c, result.a());
            ModelConfigArbiter.this.f1183d.remove(this.c);
        }

        @Override // com.ss.ugc.effectplatform.task.FetchModelListTask.a
        public void a(Exception exception, int i) {
            kotlin.jvm.internal.l.d(exception, "exception");
            ((Map) ZeusTransformUtils.preCheckCast(ModelConfigArbiter.this.c, Map.class, "com.byted.broadcast.lite")).put(this.c, exception);
            c.a.e.b.a.a("FetchModelListTask", "fetch model list error happens!", (Throwable) ZeusTransformUtils.preCheckCast(exception, Throwable.class, "com.byted.broadcast.lite"));
            ModelConfigArbiter.this.f1183d.remove(this.c);
        }
    }

    /* compiled from: ModelConfigArbiter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00060\u0001j\u0002`\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005¸\u0006\u0000"}, d2 = {"com/ss/ugc/effectplatform/task/ModelConfigArbiter$requireDecidedConfig$1$1", "Ljava/lang/Runnable;", "Lbytekn/foundation/concurrent/Runnable;", "run", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.m$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c implements Runnable {
        final /* synthetic */ LoadedModelList a;
        final /* synthetic */ ModelConfigArbiter b;

        c(LoadedModelList loadedModelList, ModelConfigArbiter modelConfigArbiter) {
            this.a = loadedModelList;
            this.b = modelConfigArbiter;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlgorithmModelInfoMemoryCache algorithmModelInfoMemoryCache = AlgorithmModelInfoMemoryCache.a;
            LoadedModelList loadedModelList = this.a;
            ICache a = EffectCacheManager.a.a(this.b.f1186g.getI());
            if (a == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.ss.ugc.effectplatform.cache.AlgorithmModelCache");
            }
            algorithmModelInfoMemoryCache.a(loadedModelList, (AlgorithmModelCache) ZeusTransformUtils.preCheckCast(a, AlgorithmModelCache.class, "com.byted.broadcast.lite"));
        }
    }

    public static /* synthetic */ LoadedModelList b(ModelConfigArbiter modelConfigArbiter, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = true;
        }
        return modelConfigArbiter.b(i2, z);
    }

    public final LoadedModelList b(int i2, boolean z) {
        TaskManager a2;
        LoadedModelList loadedModelList = (LoadedModelList) ZeusTransformUtils.preCheckCast(h.get(n.a(i2)), LoadedModelList.class, "com.byted.broadcast.lite");
        if (loadedModelList == null && z && (a2 = this.f1186g.getA()) != null) {
            a2.a((c.a.f.c) ZeusTransformUtils.preCheckCast(new d(i2, TaskUtil.a.a()), c.a.f.c.class, "com.byted.broadcast.lite"));
        }
        return loadedModelList;
    }

    /* compiled from: ModelConfigArbiter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0014¨\u0006\u0005"}, d2 = {"com/ss/ugc/effectplatform/task/ModelConfigArbiter$requireDecidedConfigNonBlocking$1", "Lcom/ss/ugc/effectplatform/task/BaseTask;", "execute", "", "onCancel", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.m$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class d extends BaseTask {
        final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i, String str) {
            super(str, null, 2, null);
            this.b = i;
        }

        @Override // com.ss.ugc.effectplatform.task.BaseTask
        public void f() {
            try {
                Result.a aVar = Result.a;
                Result.f(ModelConfigArbiter.a(ModelConfigArbiter.this, this.b, false, 2, null));
            } catch (Throwable th) {
                Result.a aVar2 = Result.a;
                Result.f(kotlin.p.a(th));
            }
        }
    }

    public final synchronized ModelInfo a(int i2, String str) {
        if (str == null) {
            return null;
        }
        c.a.a.b<String, ModelInfo> bVar = i;
        ModelInfo modelInfo = (ModelInfo) ZeusTransformUtils.preCheckCast(bVar.get(str), ModelInfo.class, "com.byted.broadcast.lite");
        if (modelInfo == null) {
            String str2 = str + '_' + i2;
            Map map = (Map) ZeusTransformUtils.preCheckCast(this.f1185f, Map.class, "com.byted.broadcast.lite");
            Object obj = map.get(str2);
            if (obj == null) {
                obj = new FetchModelInfoByNameTask(this.f1186g, str, i2, null, null);
                map.put(str2, obj);
            }
            SingleAlgorithmModelResponse c2 = ((FetchModelInfoByNameTask) ZeusTransformUtils.preCheckCast(obj, FetchModelInfoByNameTask.class, "com.byted.broadcast.lite")).c();
            ModelInfo data = c2 != null ? c2.getData() : null;
            if (data != null) {
                ((Map) ZeusTransformUtils.preCheckCast(bVar, Map.class, "com.byted.broadcast.lite")).put(str, data);
            }
            this.f1185f.remove(str2);
            modelInfo = data;
        }
        return modelInfo;
    }

    public static /* synthetic */ ModelInfo a(ModelConfigArbiter modelConfigArbiter, int i2, String str, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = true;
        }
        return modelConfigArbiter.a(i2, str, z);
    }

    public final ModelInfo a(int i2, String str, boolean z) {
        TaskManager a2;
        if (str == null) {
            return null;
        }
        ModelInfo modelInfo = (ModelInfo) ZeusTransformUtils.preCheckCast(i.get(str), ModelInfo.class, "com.byted.broadcast.lite");
        if (modelInfo == null && z && (a2 = this.f1186g.getA()) != null) {
            a2.a((c.a.f.c) ZeusTransformUtils.preCheckCast(new e(i2, str, TaskUtil.a.a()), c.a.f.c.class, "com.byted.broadcast.lite"));
        }
        return modelInfo;
    }

    /* compiled from: ModelConfigArbiter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0014¨\u0006\u0005"}, d2 = {"com/ss/ugc/effectplatform/task/ModelConfigArbiter$requireSingleModelNonBlocking$1", "Lcom/ss/ugc/effectplatform/task/BaseTask;", "execute", "", "onCancel", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.m$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class e extends BaseTask {
        final /* synthetic */ int b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i, String str, String str2) {
            super(str2, null, 2, null);
            this.b = i;
            this.c = str;
        }

        @Override // com.ss.ugc.effectplatform.task.BaseTask
        public void f() {
            ModelConfigArbiter.this.a(this.b, this.c);
        }
    }

    /* compiled from: ModelConfigArbiter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0014\u001a\u00020\u0015R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/ss/ugc/effectplatform/task/ModelConfigArbiter$Companion;", "", "()V", "INSTANCE", "Lbytekn/foundation/concurrent/SharedReference;", "Lcom/ss/ugc/effectplatform/task/ModelConfigArbiter;", "sDecidedConfig", "Lbytekn/foundation/collections/SharedMutableMap;", "", "Lcom/ss/ugc/effectplatform/model/LoadedModelList;", "getSDecidedConfig", "()Lbytekn/foundation/collections/SharedMutableMap;", "sSingleModelInfoMap", "Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "getSSingleModelInfoMap", "getInstance", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "initialize", "", "isInitialized", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.m$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final c.a.a.b<String, LoadedModelList> a() {
            return ModelConfigArbiter.h;
        }

        public final void a(EffectConfig effectConfig) {
            kotlin.jvm.internal.l.d(effectConfig, "effectConfig");
            ModelConfigArbiter.j.a(new ModelConfigArbiter(effectConfig, null));
        }

        public final ModelConfigArbiter b() {
            if (ModelConfigArbiter.j.a() != null) {
                Object a = ModelConfigArbiter.j.a();
                if (a == null) {
                    kotlin.jvm.internal.l.a();
                }
                return (ModelConfigArbiter) ZeusTransformUtils.preCheckCast(a, ModelConfigArbiter.class, "com.byted.broadcast.lite");
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException("Please initialize AlgorithmRepository first!"), Throwable.class, "com.byted.broadcast.lite"));
        }

        public final ModelConfigArbiter b(EffectConfig effectConfig) {
            kotlin.jvm.internal.l.d(effectConfig, "effectConfig");
            if (!((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).c()) {
                ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a(effectConfig);
            }
            return ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).b();
        }

        public final boolean c() {
            return ModelConfigArbiter.j.a() != null;
        }
    }
}
