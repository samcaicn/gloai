package com.ss.ugc.effectplatform.task.algorithm;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.algorithm.BuiltInResourceManager;
import com.ss.ugc.effectplatform.bridge.EffectFetcherArguments;
import com.ss.ugc.effectplatform.cache.AlgorithmModelCache;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.LoadedModelList;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.ss.ugc.effectplatform.monitor.IMonitorReport;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import com.ss.ugc.effectplatform.task.SyncTask;
import com.ss.ugc.effectplatform.task.SyncTaskListener;
import com.ss.ugc.effectplatform.task.result.EffectTaskResult;
import com.ss.ugc.effectplatform.util.AlgorithmUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.t;

/* compiled from: FetchModelAndEffectTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'BA\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0002\u0010\u0015J;\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020 H\u0016J\u001a\u0010!\u001a\u00020 2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0002J2\u0010!\u001a\u00020 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00102\u001a\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0010\u0018\u00010$J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020&H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/ss/ugc/effectplatform/task/algorithm/FetchModelAndEffectTask;", "Lcom/ss/ugc/effectplatform/task/SyncTask;", "Lcom/ss/ugc/effectplatform/task/result/EffectTaskResult;", "wrappedTask", "arguments", "Lcom/ss/ugc/effectplatform/bridge/EffectFetcherArguments;", "modelConfigArbiter", "Lcom/ss/ugc/effectplatform/task/ModelConfigArbiter;", "buildInAssetsManager", "Lcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;", "algorithmModelCache", "Lcom/ss/ugc/effectplatform/cache/AlgorithmModelCache;", "config", "Lcom/ss/ugc/effectplatform/EffectConfig;", "(Lcom/ss/ugc/effectplatform/task/SyncTask;Lcom/ss/ugc/effectplatform/bridge/EffectFetcherArguments;Lcom/ss/ugc/effectplatform/task/ModelConfigArbiter;Lcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;Lcom/ss/ugc/effectplatform/cache/AlgorithmModelCache;Lcom/ss/ugc/effectplatform/EffectConfig;)V", "collectLocalModelInfo", "", "Lcom/ss/ugc/effectplatform/model/LocalModelInfo;", "resourceNamesArray", "", "", "([Ljava/lang/String;)Ljava/util/List;", "collectNeedDownloadModelsListInternal", "Ljava/util/ArrayList;", "Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "Lkotlin/collections/ArrayList;", "businessId", "", "decidedConfig", "Lcom/ss/ugc/effectplatform/model/LoadedModelList;", "(I[Ljava/lang/String;Lcom/ss/ugc/effectplatform/model/LoadedModelList;)Ljava/util/ArrayList;", "execute", "", "fetchModels", "requirements", "modelNames", "", "getListener", "Lcom/ss/ugc/effectplatform/task/SyncTaskListener;", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class FetchModelAndEffectTask extends SyncTask<EffectTaskResult> {
    public static final a a = new a(null);
    private final SyncTask<EffectTaskResult> b;
    private final EffectFetcherArguments c;

    /* renamed from: d, reason: collision with root package name */
    private final ModelConfigArbiter f1153d;

    /* renamed from: e, reason: collision with root package name */
    private final BuiltInResourceManager f1154e;

    /* renamed from: f, reason: collision with root package name */
    private final AlgorithmModelCache f1155f;

    /* renamed from: g, reason: collision with root package name */
    private final EffectConfig f1156g;

    public FetchModelAndEffectTask(SyncTask<EffectTaskResult> syncTask, EffectFetcherArguments effectFetcherArguments, ModelConfigArbiter modelConfigArbiter, BuiltInResourceManager buildInAssetsManager, AlgorithmModelCache algorithmModelCache, EffectConfig config) {
        l.d(buildInAssetsManager, "buildInAssetsManager");
        l.d(algorithmModelCache, "algorithmModelCache");
        l.d(config, "config");
        this.b = syncTask;
        this.c = effectFetcherArguments;
        this.f1153d = modelConfigArbiter;
        this.f1154e = buildInAssetsManager;
        this.f1155f = algorithmModelCache;
        this.f1156g = config;
        if (syncTask != null) {
            syncTask.a(c());
        }
    }

    /* compiled from: FetchModelAndEffectTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/task/algorithm/FetchModelAndEffectTask$Companion;", "", "()V", "STUB_EFFECT_NAME", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.ss.ugc.effectplatform.task.SyncTask
    public void a() {
        try {
            a((SyncTask) ZeusTransformUtils.preCheckCast(this, SyncTask.class, "com.byted.broadcast.lite"));
            EffectFetcherArguments effectFetcherArguments = this.c;
            if (effectFetcherArguments != null) {
                a(this, effectFetcherArguments, 0, 2, null);
            }
            SyncTask<EffectTaskResult> syncTask = this.b;
            if (syncTask != null) {
                syncTask.a();
            }
        } catch (Exception e2) {
            try {
                a((SyncTask) ZeusTransformUtils.preCheckCast(this, SyncTask.class, "com.byted.broadcast.lite"), new ExceptionResult(e2));
            } finally {
                b((SyncTask) ZeusTransformUtils.preCheckCast(this, SyncTask.class, "com.byted.broadcast.lite"));
            }
        }
    }

    static /* synthetic */ void a(FetchModelAndEffectTask fetchModelAndEffectTask, EffectFetcherArguments effectFetcherArguments, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        fetchModelAndEffectTask.a(effectFetcherArguments, i);
    }

    private final void a(EffectFetcherArguments effectFetcherArguments, int i) {
        Effect effect = effectFetcherArguments.getEffect();
        try {
            if (AlgorithmUtils.a(effect)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Effect Requirements Decrypt Failed, ");
                sb.append("effect: ");
                sb.append(effect.getEffect_id());
                sb.append(", name: ");
                sb.append(effect.getName());
                sb.append(", toDownloadRequirements: ");
                List<String> requirements_sec = effect.getRequirements_sec();
                sb.append(requirements_sec != null ? s.l((Iterable) ZeusTransformUtils.preCheckCast(requirements_sec, Iterable.class, "com.byted.broadcast.lite")) : null);
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException(sb.toString()), Throwable.class, "com.byted.broadcast.lite"));
            }
            new FetchModelTask(this.f1156g, this.f1153d, this.f1154e, this.f1155f, AlgorithmUtils.b(effectFetcherArguments.getEffect(), this.f1156g.getR()), i, null, 64, null).b();
        } catch (Exception e2) {
            IMonitorReport iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(this.f1156g.s().a(), IMonitorReport.class, "com.byted.broadcast.lite");
            if (iMonitorReport != null) {
                com.ss.ugc.effectplatform.monitor.b.c(iMonitorReport, false, this.f1156g, effect.getEffect_id(), ak.a(t.a(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, 10018)), "download effect failed because of model fetcher failed! detail: " + e2.getMessage());
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public final ArrayList<ModelInfo> a(int i, String[] strArr, LoadedModelList decidedConfig) {
        l.d(decidedConfig, "decidedConfig");
        return new FetchModelTask(this.f1156g, this.f1153d, this.f1154e, this.f1155f, null, 0, null, 112, null).a(i, strArr, decidedConfig);
    }

    /* compiled from: FetchModelAndEffectTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016J&\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001e\u0010\u000f\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\u0016\u0010\u0011\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016¨\u0006\u0012"}, d2 = {"com/ss/ugc/effectplatform/task/algorithm/FetchModelAndEffectTask$getListener$1", "Lcom/ss/ugc/effectplatform/task/SyncTaskListener;", "Lcom/ss/ugc/effectplatform/task/result/EffectTaskResult;", "onFailed", "", "syncTask", "Lcom/ss/ugc/effectplatform/task/SyncTask;", "e", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onFinally", "onProgress", "progress", "", "totalSize", "", "onResponse", "response", "onStart", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b implements SyncTaskListener<EffectTaskResult> {
        b() {
        }

        @Override // com.ss.ugc.effectplatform.task.SyncTaskListener
        public /* synthetic */ void a(SyncTask<EffectTaskResult> syncTask, EffectTaskResult effectTaskResult) {
            a2(syncTask, (EffectTaskResult) ZeusTransformUtils.preCheckCast(effectTaskResult, EffectTaskResult.class, "com.byted.broadcast.lite"));
        }

        @Override // com.ss.ugc.effectplatform.task.SyncTaskListener
        public void a(SyncTask<EffectTaskResult> syncTask) {
            l.d(syncTask, "syncTask");
            FetchModelAndEffectTask.this.a(syncTask);
        }

        @Override // com.ss.ugc.effectplatform.task.SyncTaskListener
        public void b(SyncTask<EffectTaskResult> syncTask) {
            l.d(syncTask, "syncTask");
            FetchModelAndEffectTask.this.b(syncTask);
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(SyncTask<EffectTaskResult> syncTask, EffectTaskResult response) {
            l.d(syncTask, "syncTask");
            l.d(response, "response");
            FetchModelAndEffectTask.this.a((SyncTask<SyncTask<EffectTaskResult>>) syncTask, (SyncTask<EffectTaskResult>) response);
        }

        @Override // com.ss.ugc.effectplatform.task.SyncTaskListener
        public void a(SyncTask<EffectTaskResult> syncTask, int i, long j) {
            l.d(syncTask, "syncTask");
            FetchModelAndEffectTask.this.a(syncTask, i, j);
        }

        @Override // com.ss.ugc.effectplatform.task.SyncTaskListener
        public void a(SyncTask<EffectTaskResult> syncTask, ExceptionResult e2) {
            l.d(syncTask, "syncTask");
            l.d(e2, "e");
            FetchModelAndEffectTask.this.a((SyncTask) syncTask, e2);
        }
    }

    private final SyncTaskListener<EffectTaskResult> c() {
        return (SyncTaskListener) ZeusTransformUtils.preCheckCast(new b(), SyncTaskListener.class, "com.byted.broadcast.lite");
    }
}
