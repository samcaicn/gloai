package com.ss.ugc.effectplatform.task.algorithm;

import c.a.b.a.a;
import c.a.e.b;
import c.a.g.c;
import c.a.g.e;
import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.texturerender.effect.AbsEffect;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.algorithm.AlgorithmModelInfoMemoryCache;
import com.ss.ugc.effectplatform.algorithm.BuiltInResourceManager;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.cache.AlgorithmModelCache;
import com.ss.ugc.effectplatform.common.EffectConstants;
import com.ss.ugc.effectplatform.download.AlgorithmDownloader;
import com.ss.ugc.effectplatform.exception.NetException;
import com.ss.ugc.effectplatform.listener.IModelDownloadEventListener;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.LoadedModelList;
import com.ss.ugc.effectplatform.model.LocalModelInfo;
import com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel;
import com.ss.ugc.effectplatform.model.algorithm.FetchModelType;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.ss.ugc.effectplatform.monitor.IMonitorReport;
import com.ss.ugc.effectplatform.task.BaseTask;
import com.ss.ugc.effectplatform.task.ModelConfigArbiter;
import com.ss.ugc.effectplatform.util.ModelNameProcessor;
import com.ss.ugc.effectplatform.util.NetStatusChecker;
import com.ss.ugc.effectplatform.util.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.collections.j;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;
import kotlin.t;
import kotlin.text.n;

/* compiled from: FetchModelTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010\u0015J!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0002\u0010\u001aJA\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010 J;\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e2\u0006\u0010\r\u001a\u00020\u000e2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020#¢\u0006\u0002\u0010$J\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)H\u0002J*\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\u0016\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001eH\u0002J\b\u0010/\u001a\u00020+H\u0014J\u001d\u00100\u001a\u00020+2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002¢\u0006\u0002\u00102J\u001a\u00103\u001a\u0004\u0018\u00010\u001d2\u0006\u00104\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u00105\u001a\u00020\u00132\u0006\u00106\u001a\u00020\fH\u0002J\u001a\u00107\u001a\u00020\u00132\b\u00108\u001a\u0004\u0018\u00010\u00182\u0006\u00109\u001a\u00020\u001dH\u0002J\u0010\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\fH\u0002J\b\u0010<\u001a\u00020+H\u0014J$\u0010=\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010'\u001a\u00020\u001d2\n\u0010>\u001a\u00060?j\u0002`@H\u0002J0\u0010A\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010B\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020&2\u0006\u0010F\u001a\u00020&H\u0002J\u001c\u0010G\u001a\u00020+2\u0006\u0010'\u001a\u00020\u001d2\n\u0010>\u001a\u00060?j\u0002`@H\u0002J\u001a\u0010H\u001a\u00020-2\b\u0010I\u001a\u0004\u0018\u00010-2\u0006\u0010B\u001a\u00020\u001dH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/ss/ugc/effectplatform/task/algorithm/FetchModelTask;", "Lcom/ss/ugc/effectplatform/task/BaseTask;", "config", "Lcom/ss/ugc/effectplatform/EffectConfig;", "modelConfigArbiter", "Lcom/ss/ugc/effectplatform/task/ModelConfigArbiter;", "buildInAssetsManager", "Lcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;", "algorithmModelCache", "Lcom/ss/ugc/effectplatform/cache/AlgorithmModelCache;", "modelNames", "", "", "businessId", "", "taskFlag", "(Lcom/ss/ugc/effectplatform/EffectConfig;Lcom/ss/ugc/effectplatform/task/ModelConfigArbiter;Lcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;Lcom/ss/ugc/effectplatform/cache/AlgorithmModelCache;[Ljava/lang/String;ILjava/lang/String;)V", "[Ljava/lang/String;", "canFallbackToBuiltInResources", "", "effectBuiltInResourceNames", "([Ljava/lang/String;)Z", "collectLocalModelInfo", "", "Lcom/ss/ugc/effectplatform/model/LocalModelInfo;", "resourceNamesArray", "([Ljava/lang/String;)Ljava/util/List;", "collectNeedDownloadModelsList", "Ljava/util/ArrayList;", "Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "Lkotlin/collections/ArrayList;", "forceRequestIfNotExists", "(I[Ljava/lang/String;Z)Ljava/util/ArrayList;", "collectNeedDownloadModelsListInternal", "decidedConfig", "Lcom/ss/ugc/effectplatform/model/LoadedModelList;", "(I[Ljava/lang/String;Lcom/ss/ugc/effectplatform/model/LoadedModelList;)Ljava/util/ArrayList;", "downloadAndUpdateModel", "", "modelInfo", "modelType", "Lcom/ss/ugc/effectplatform/model/algorithm/FetchModelType;", "downloadAndUpdateModelList", "", "arguments", "Lcom/ss/ugc/effectplatform/model/Effect;", "res", "execute", "fetchModels", "modelNameArray", "([Ljava/lang/String;)V", "getLatestModelInfo", "normalizedName", "isExactBuiltInResource", "nameStr", "isModelNeedUpdate", "localModelInfo", "latestModelInfo", "normalizeResourceName", "resourceName", "onCancel", "onDownloadFailure", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onDownloadSuccess", DBDefinition.SEGMENT_INFO, "stopwatch", "Lbytekn/foundation/utils/Stopwatch;", "startTime", "downloadFileSize", "onFailOver", "parseEffect", "effect", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class FetchModelTask extends BaseTask {
    private final EffectConfig a;
    private final ModelConfigArbiter b;
    private final BuiltInResourceManager c;

    /* renamed from: d, reason: collision with root package name */
    private final AlgorithmModelCache f1159d;

    /* renamed from: e, reason: collision with root package name */
    private final String[] f1160e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1161f;

    /* renamed from: g, reason: collision with root package name */
    private final String f1162g;

    public /* synthetic */ FetchModelTask(EffectConfig effectConfig, ModelConfigArbiter modelConfigArbiter, BuiltInResourceManager builtInResourceManager, AlgorithmModelCache algorithmModelCache, String[] strArr, int i, String str, int i2, g gVar) {
        this(effectConfig, modelConfigArbiter, builtInResourceManager, algorithmModelCache, (i2 & 16) != 0 ? (String[]) null : strArr, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchModelTask(EffectConfig config, ModelConfigArbiter modelConfigArbiter, BuiltInResourceManager buildInAssetsManager, AlgorithmModelCache algorithmModelCache, String[] strArr, int i, String str) {
        super(str, config.getL());
        l.d(config, "config");
        l.d(buildInAssetsManager, "buildInAssetsManager");
        l.d(algorithmModelCache, "algorithmModelCache");
        this.a = config;
        this.b = modelConfigArbiter;
        this.c = buildInAssetsManager;
        this.f1159d = algorithmModelCache;
        this.f1160e = strArr;
        this.f1161f = i;
        this.f1162g = str;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public void f() {
        a(this.f1160e);
    }

    private final void a(String[] strArr) {
        c.a.b.c.g gVar;
        if (strArr != null) {
            gVar = d.a;
            gVar.a();
            try {
                try {
                    ArrayList<ModelInfo> a = a(this.f1161f, strArr, true);
                    if (a != null) {
                        a((Effect) null, a);
                        ab abVar = ab.a;
                    }
                } catch (Exception e2) {
                    b.a.a("effect_platform", "fetchModels: " + j.j(strArr) + " exception happens!", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
                    if (b(strArr)) {
                        ab abVar2 = ab.a;
                    } else {
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
                    }
                }
            } finally {
                gVar.b();
            }
        }
    }

    private final void a(Effect effect, ArrayList<ModelInfo> arrayList) {
        if (!NetStatusChecker.a.a(this.a.getD()) && (!((Collection) ZeusTransformUtils.preCheckCast(arrayList, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
            b.a(b.a, "effect_platform", "download " + s.l((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")) + " failed!, network unavailable!", (Throwable) null, 4, (Object) null);
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new NetException(AbsEffect.OPTION_EFFECT_INT_ORDER, "network unavailable"), Throwable.class, "com.byted.broadcast.lite"));
        }
        Iterator<ModelInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            ModelInfo modelInfo = (ModelInfo) ZeusTransformUtils.preCheckCast(it.next(), ModelInfo.class, "com.byted.broadcast.lite");
            b.a.a("effect_platform", "download model: " + modelInfo.getName() + ", version: " + modelInfo.getVersion());
            e a = e.a.a();
            try {
                IModelDownloadEventListener h = this.a.getH();
                if (h != null) {
                    l.b(modelInfo, "modelInfo");
                    h.a(a(effect, modelInfo), modelInfo);
                }
                long b = a.a.b();
                l.b(modelInfo, "modelInfo");
                long a2 = a(modelInfo, this.a.getE()) / EffectConstants.a.a();
                if (a2 > 0) {
                    a(a(effect, modelInfo), modelInfo, a, b, a2);
                } else {
                    RuntimeException runtimeException = new RuntimeException("download model fail, downloadFileSize = " + a2);
                    a(a(effect, modelInfo), modelInfo, (Exception) ZeusTransformUtils.preCheckCast(runtimeException, Exception.class, "com.byted.broadcast.lite"));
                    a(modelInfo, (Exception) ZeusTransformUtils.preCheckCast(runtimeException, Exception.class, "com.byted.broadcast.lite"));
                }
            } catch (Exception e2) {
                l.b(modelInfo, "modelInfo");
                a(a(effect, modelInfo), modelInfo, e2);
                a(modelInfo, e2);
            }
        }
    }

    private final Effect a(Effect effect, ModelInfo modelInfo) {
        if (effect != null) {
            return effect;
        }
        Effect effect2 = new Effect(null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, 0, 0, null, null, null, null, null, null, null, null, null, false, null, false, null, null, 0L, null, null, null, null, null, false, null, null, null, null, null, null, -1, 32767, null);
        effect2.setName(modelInfo.getName());
        return effect2;
    }

    private final void a(ModelInfo modelInfo, Exception exc) {
        b.a.a("effect_platform", "model::" + modelInfo.getName() + ",info.getVersion() = " + modelInfo.getVersion() + ", size = " + String.valueOf(modelInfo.getType()) + " download failure", (Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, "com.byted.broadcast.lite"));
        LocalModelInfo a = this.f1159d.a(modelInfo.getName());
        if (a == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, "com.byted.broadcast.lite"));
        }
        if (a != null) {
            ModelNameProcessor modelNameProcessor = ModelNameProcessor.a;
            String c = a.c();
            if (c == null) {
                l.a();
            }
            if (!modelNameProcessor.a(c, modelInfo.getVersion())) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final long a(ModelInfo modelInfo, FetchModelType fetchModelType) {
        INetworkClient iNetworkClient = (INetworkClient) ZeusTransformUtils.preCheckCast(this.a.r().a(), INetworkClient.class, "com.byted.broadcast.lite");
        if (iNetworkClient != null) {
            return new AlgorithmDownloader(this.f1159d, iNetworkClient).a(modelInfo, fetchModelType);
        }
        return 0L;
    }

    private final void a(Effect effect, ModelInfo modelInfo, Exception exc) {
        List<String> url_list;
        ExceptionResult exceptionResult = new ExceptionResult(exc);
        ExtendedUrlModel file_url = modelInfo.getFile_url();
        String str = null;
        boolean z = true;
        if (file_url != null && (url_list = file_url.getUrl_list()) != null) {
            if (!(!((Collection) ZeusTransformUtils.preCheckCast(url_list, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                url_list = null;
            }
            if (url_list != null) {
                str = (String) ZeusTransformUtils.preCheckCast(url_list.get(0), String.class, "com.byted.broadcast.lite");
            }
        }
        IMonitorReport iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(this.a.s().a(), IMonitorReport.class, "com.byted.broadcast.lite");
        if (iMonitorReport != null) {
            EffectConfig effectConfig = this.a;
            String name = modelInfo.getName();
            String fetchModelType = this.a.getE().toString();
            Pair[] pairArr = new Pair[2];
            pairArr[0] = t.a(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, Integer.valueOf(exceptionResult.getA()));
            if (str == null) {
                str = "";
            }
            pairArr[1] = t.a("download_url", str);
            Map a = ak.a(pairArr);
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(exc.getMessage(), CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence != null && !n.a(charSequence)) {
                z = false;
            }
            com.ss.ugc.effectplatform.monitor.b.b(iMonitorReport, false, effectConfig, name, fetchModelType, a, z ? x.b(exc.getClass()).c() : exc.getMessage());
        }
        IModelDownloadEventListener h = this.a.getH();
        if (h != null) {
            h.a(effect, modelInfo, exc);
        }
    }

    private final void a(Effect effect, ModelInfo modelInfo, e eVar, long j, long j2) {
        b.a.a("effect_platform", "model::" + modelInfo.getName() + ",version = " + modelInfo.getVersion() + ",size = " + String.valueOf(modelInfo.getType()) + " download success!");
        modelInfo.setTotalSize(j2 / ((long) EffectConstants.a.a()));
        long b = a.a.b() - j;
        IMonitorReport iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(this.a.s().a(), IMonitorReport.class, "com.byted.broadcast.lite");
        if (iMonitorReport != null) {
            com.ss.ugc.effectplatform.monitor.b.b((IMonitorReport) ZeusTransformUtils.wrapperContextForParams(iMonitorReport, IMonitorReport.class, "com.byted.broadcast.lite"), true, this.a, modelInfo.getName(), this.a.getE().toString(), (Map) ZeusTransformUtils.wrapperContextForParams(ak.a(t.a("size", Long.valueOf(j2)), t.a("duration", Long.valueOf(b))), Map.class, "com.byted.broadcast.lite"), (r16 & 32) != 0 ? "" : null);
        }
        IModelDownloadEventListener h = this.a.getH();
        if (h != null) {
            h.a(effect, modelInfo, eVar.a());
        }
        AlgorithmModelInfoMemoryCache.a(modelInfo);
    }

    private final boolean b(String[] strArr) {
        if (strArr == null) {
            return true;
        }
        for (String str : strArr) {
            if (!b(str)) {
                return false;
            }
        }
        return true;
    }

    private final ArrayList<ModelInfo> a(int i, String[] strArr, boolean z) {
        LoadedModelList a;
        ModelConfigArbiter modelConfigArbiter = this.b;
        if (modelConfigArbiter == null || (a = modelConfigArbiter.a(i, z)) == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException("model list with " + i + " not found!"), Throwable.class, "com.byted.broadcast.lite"));
        }
        return a(i, strArr, a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0134 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList<com.ss.ugc.effectplatform.model.algorithm.ModelInfo> a(int r29, java.lang.String[] r30, com.ss.ugc.effectplatform.model.LoadedModelList r31) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.task.algorithm.FetchModelTask.a(int, java.lang.String[], com.ss.ugc.effectplatform.model.f):java.util.ArrayList");
    }

    private final String a(String str) {
        return ModelNameProcessor.a.a(str);
    }

    private final ModelInfo a(String str, int i) {
        c<String, LoadedModelList.a> a;
        try {
            ModelConfigArbiter modelConfigArbiter = this.b;
            LoadedModelList a2 = modelConfigArbiter != null ? ModelConfigArbiter.a(modelConfigArbiter, i, false, 2, null) : null;
            Collection b = (a2 == null || (a = a2.a()) == null) ? null : a.b();
            if (b != null) {
                Iterator it = b.iterator();
                while (it.hasNext()) {
                    LoadedModelList.a aVar = (LoadedModelList.a) ZeusTransformUtils.preCheckCast(it.next(), LoadedModelList.a.class, "com.byted.broadcast.lite");
                    if (l.a((Object) aVar.b(), (Object) str)) {
                        return aVar.getA();
                    }
                }
            }
        } catch (Exception e2) {
            b.a.a("effect_platform", "exception happens in getLatestModelInfo", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
        }
        return null;
    }

    private final boolean a(LocalModelInfo localModelInfo, ModelInfo modelInfo) {
        if (localModelInfo == null) {
            return true;
        }
        if (!TextUtils.a.a(localModelInfo.c(), modelInfo.getVersion())) {
            b.a.a("effect_platform", "model " + localModelInfo.b() + " version not equals, local model version:" + localModelInfo.c() + ", lastest model: " + modelInfo.getVersion());
            return true;
        }
        if (localModelInfo.d() != modelInfo.getType()) {
            b.a.a("effect_platform", "model " + localModelInfo.b() + " size not equals, local model size:" + localModelInfo.d() + ", lastest model: " + modelInfo.getType());
            return true;
        }
        if (TextUtils.a.a(localModelInfo.e(), com.ss.ugc.effectplatform.model.algorithm.c.a(modelInfo))) {
            return false;
        }
        b.a.a("effect_platform", "model " + localModelInfo.b() + " md5 not equals, local model size:" + localModelInfo.e() + ", lastest model: " + com.ss.ugc.effectplatform.model.algorithm.c.a(modelInfo));
        return true;
    }

    private final boolean b(String str) {
        boolean a = this.c.a(com.ss.ugc.effectplatform.util.t.a("model") + str);
        if (a) {
            b.a.a("effect_platform", "model: " + str + " is built in resource");
        }
        return a;
    }
}
