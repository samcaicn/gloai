package com.ss.ugc.effectplatform.task;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.texturerender.effect.AbsEffect;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.EffectFetcherArguments;
import com.ss.ugc.effectplatform.cache.EffectCacheManager;
import com.ss.ugc.effectplatform.cache.EffectDiskLruCache;
import com.ss.ugc.effectplatform.cache.ICache;
import com.ss.ugc.effectplatform.download.DownloadListener;
import com.ss.ugc.effectplatform.download.DownloadManager;
import com.ss.ugc.effectplatform.download.DownloadResult;
import com.ss.ugc.effectplatform.exception.CurrentEditingException;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.monitor.IMonitorReport;
import com.ss.ugc.effectplatform.task.result.EffectTaskResult;
import com.ss.ugc.effectplatform.util.EffectUtilKt;
import com.ss.ugc.effectplatform.util.EffectUtils;
import com.ss.ugc.effectplatform.util.FileUtils;
import com.ss.ugc.effectplatform.util.NetStatusChecker;
import com.ss.ugc.effectplatform.util.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ak;
import kotlin.jvm.internal.w;
import kotlin.t;

/* compiled from: EffectFetcherTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u001e\u0010\u0017\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001e\u0010\u001b\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0002H\u0016J\u001a\u0010\u001d\u001a\u00020\u001e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/ss/ugc/effectplatform/task/EffectFetcherTask;", "Lcom/ss/ugc/effectplatform/task/SyncTask;", "Lcom/ss/ugc/effectplatform/task/result/EffectTaskResult;", "arguments", "Lcom/ss/ugc/effectplatform/bridge/EffectFetcherArguments;", "downloadManager", "Lcom/ss/ugc/effectplatform/download/DownloadManager;", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "(Lcom/ss/ugc/effectplatform/bridge/EffectFetcherArguments;Lcom/ss/ugc/effectplatform/download/DownloadManager;Lcom/ss/ugc/effectplatform/EffectConfig;)V", "getArguments", "()Lcom/ss/ugc/effectplatform/bridge/EffectFetcherArguments;", "duration", "Lbytekn/foundation/concurrent/SharedReference;", "", "effect", "Lcom/ss/ugc/effectplatform/model/Effect;", "fileSize", "requestedUrl", "", "unzipTime", "execute", "", "onFailed", "syncTask", "e", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onResponse", "response", "shouldMobDownloadError", "", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EffectFetcherTask extends SyncTask<EffectTaskResult> {
    public static final a a = new a(null);
    private c.a.b.b<String> b;
    private c.a.b.b<Long> c;

    /* renamed from: d, reason: collision with root package name */
    private c.a.b.b<Long> f1176d;

    /* renamed from: e, reason: collision with root package name */
    private c.a.b.b<Long> f1177e;

    /* renamed from: f, reason: collision with root package name */
    private final Effect f1178f;

    /* renamed from: g, reason: collision with root package name */
    private final EffectFetcherArguments f1179g;
    private final DownloadManager h;
    private final EffectConfig i;

    public EffectFetcherTask(EffectFetcherArguments arguments, DownloadManager downloadManager, EffectConfig effectConfig) {
        kotlin.jvm.internal.l.d(arguments, "arguments");
        kotlin.jvm.internal.l.d(effectConfig, "effectConfig");
        this.f1179g = arguments;
        this.h = downloadManager;
        this.i = effectConfig;
        this.b = new c.a.b.b<>((Object) null);
        this.c = new c.a.b.b<>(0L);
        this.f1176d = new c.a.b.b<>(0L);
        this.f1177e = new c.a.b.b<>(0L);
        this.f1178f = arguments.getEffect();
    }

    @Override // com.ss.ugc.effectplatform.task.SyncTask
    public /* synthetic */ void a(SyncTask<EffectTaskResult> syncTask, EffectTaskResult effectTaskResult) {
        a2(syncTask, (EffectTaskResult) ZeusTransformUtils.preCheckCast(effectTaskResult, EffectTaskResult.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: EffectFetcherTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/task/EffectFetcherTask$Companion;", "", "()V", "TAG", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Exception] */
    @Override // com.ss.ugc.effectplatform.task.SyncTask
    public void a() {
        String str;
        if (TextUtils.a.a(this.f1178f.getZipPath()) || TextUtils.a.a(this.f1178f.getUnzipPath())) {
            this.f1178f.setZipPath(this.f1179g.getEffectDir() + c.a.d.a.d.a.a() + this.f1178f.getId() + ".zip");
            this.f1178f.setUnzipPath(this.f1179g.getEffectDir() + c.a.d.a.d.a.a() + this.f1178f.getId());
        }
        if (c.a.d.a.d.a.f(this.f1178f.getUnzipPath()) && EffectUtilKt.a(this.f1178f.getUnzipPath())) {
            c.a.e.b.a.a("EffectFetcherTask", "fetchEffect: " + this.f1178f.getEffect_id() + " name: " + this.f1178f.getName() + " already exists!");
            a2((SyncTask<EffectTaskResult>) ZeusTransformUtils.preCheckCast(this, SyncTask.class, "com.byted.broadcast.lite"), new EffectTaskResult(this.f1178f, null));
            return;
        }
        a((SyncTask) ZeusTransformUtils.preCheckCast(this, SyncTask.class, "com.byted.broadcast.lite"));
        c.a.e.b.a.a("EffectFetcherTask", "download effect: " + this.f1178f.getEffect_id() + ", name: " + this.f1178f.getName() + ", uri: " + this.f1178f.getFile_url().getUri() + " start");
        w.d dVar = new w.d();
        dVar.a = (Exception) ZeusTransformUtils.preCheckCast(null, Exception.class, "com.byted.broadcast.lite");
        if (!NetStatusChecker.a.a(this.i.getD())) {
            a((SyncTask<EffectTaskResult>) ZeusTransformUtils.preCheckCast(this, SyncTask.class, "com.byted.broadcast.lite"), new ExceptionResult(AbsEffect.OPTION_EFFECT_INT_ORDER));
            return;
        }
        List<String> b2 = this.f1179g.b();
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(b2, Collection.class, "com.byted.broadcast.lite");
        if ((collection == null || collection.isEmpty()) || EffectUtils.a.a(this.f1178f.getFile_url())) {
            a((SyncTask<EffectTaskResult>) ZeusTransformUtils.preCheckCast(this, SyncTask.class, "com.byted.broadcast.lite"), new ExceptionResult(10003));
            return;
        }
        int size = ((Collection) ZeusTransformUtils.preCheckCast(b2, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            if (getB()) {
                a((SyncTask<EffectTaskResult>) ZeusTransformUtils.preCheckCast(this, SyncTask.class, "com.byted.broadcast.lite"), new ExceptionResult(10001));
                return;
            }
            try {
                this.b.a(b2.get(i));
                str = (String) ZeusTransformUtils.preCheckCast(this.b.a(), String.class, "com.byted.broadcast.lite");
            } catch (Exception e2) {
                c.a.e.b.a.a("EffectFetcherTask", "download: " + this.f1178f.getEffect_id() + ", name: " + this.f1178f.getName() + " failed, count: " + i, (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
                if (i == b2.size() - 1) {
                    ExceptionResult exceptionResult = new ExceptionResult(e2);
                    exceptionResult.a((String) ZeusTransformUtils.preCheckCast(this.b.a(), String.class, "com.byted.broadcast.lite"), "", "");
                    if (!ZeusTransformUtils.instanceOf(e2, CurrentEditingException.class)) {
                        String b3 = FileUtils.a.b(this.f1178f.getZipPath());
                        if (b3 != null) {
                            ICache a2 = EffectCacheManager.a.a(b3);
                            if (ZeusTransformUtils.instanceOf(a2, EffectDiskLruCache.class)) {
                                ((EffectDiskLruCache) ZeusTransformUtils.preCheckCast(a2, EffectDiskLruCache.class, "com.byted.broadcast.lite")).a(this.f1178f);
                            } else {
                                c.a.d.a.d.a.g(this.f1178f.getUnzipPath());
                                c.a.d.a.d.a.g(this.f1178f.getZipPath());
                            }
                        }
                    } else {
                        exceptionResult.a("editor in currently editing!");
                    }
                    a((SyncTask<EffectTaskResult>) ZeusTransformUtils.preCheckCast(this, SyncTask.class, "com.byted.broadcast.lite"), exceptionResult);
                    return;
                }
            }
            if (str == null) {
                break;
            }
            DownloadManager downloadManager = this.h;
            Long valueOf = downloadManager != null ? Long.valueOf(downloadManager.a(str, (DownloadListener) ZeusTransformUtils.preCheckCast(new b(dVar), DownloadListener.class, "com.byted.broadcast.lite"))) : null;
            if (valueOf != null && valueOf.longValue() > 0) {
                a2((SyncTask<EffectTaskResult>) ZeusTransformUtils.preCheckCast(this, SyncTask.class, "com.byted.broadcast.lite"), new EffectTaskResult(this.f1178f, null));
                return;
            }
        }
        a((SyncTask<EffectTaskResult>) ZeusTransformUtils.preCheckCast(this, SyncTask.class, "com.byted.broadcast.lite"), new ExceptionResult((Exception) ZeusTransformUtils.preCheckCast(dVar.a, Exception.class, "com.byted.broadcast.lite")));
    }

    /* compiled from: EffectFetcherTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\f"}, d2 = {"com/ss/ugc/effectplatform/task/EffectFetcherTask$execute$fileSize$1", "Lcom/ss/ugc/effectplatform/download/DownloadListener;", "onFinish", "", "result", "Lcom/ss/ugc/effectplatform/download/DownloadResult;", "onProgress", "progress", "", "totalSize", "", "onStart", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b implements DownloadListener {
        final /* synthetic */ w.d b;

        @Override // com.ss.ugc.effectplatform.download.DownloadListener
        public void a() {
        }

        b(w.d dVar) {
            this.b = dVar;
        }

        @Override // com.ss.ugc.effectplatform.download.DownloadListener
        public void a(int i, long j) {
            EffectFetcherTask effectFetcherTask = EffectFetcherTask.this;
            effectFetcherTask.a((SyncTask) ZeusTransformUtils.preCheckCast(effectFetcherTask, SyncTask.class, "com.byted.broadcast.lite"), i, j);
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Exception] */
        @Override // com.ss.ugc.effectplatform.download.DownloadListener
        public void a(DownloadResult result) {
            kotlin.jvm.internal.l.d(result, "result");
            if (result.g()) {
                EffectFetcherTask.this.f1176d.a(Long.valueOf(result.getF1123d()));
                EffectFetcherTask.this.c.a(Long.valueOf(result.getA()));
                EffectFetcherTask.this.f1177e.a(Long.valueOf(result.getF1124e()));
            } else {
                this.b.a = result.getF1125f();
            }
        }
    }

    @Override // com.ss.ugc.effectplatform.task.SyncTask
    public void a(SyncTask<EffectTaskResult> syncTask, ExceptionResult e2) {
        IMonitorReport iMonitorReport;
        kotlin.jvm.internal.l.d(syncTask, "syncTask");
        kotlin.jvm.internal.l.d(e2, "e");
        c.a.e.b.a(c.a.e.b.a, "EffectFetcherTask", "download effect: " + this.f1178f.getEffect_id() + ", name: " + this.f1178f.getName() + " failed!, error msg: " + e2.getB() + ", error code: " + e2.getA(), (Throwable) null, 4, (Object) null);
        super.a((SyncTask) syncTask, e2);
        if (!a(this.f1178f, e2) || (iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(this.i.s().a(), IMonitorReport.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        EffectConfig effectConfig = this.i;
        String effect_id = this.f1178f.getEffect_id();
        Pair[] pairArr = new Pair[2];
        pairArr[0] = t.a(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, Integer.valueOf(e2.getA()));
        String str = (String) ZeusTransformUtils.preCheckCast(this.b.a(), String.class, "com.byted.broadcast.lite");
        if (str == null) {
            str = "";
        }
        pairArr[1] = t.a("download_url", str);
        Map a2 = ak.a(pairArr);
        String b2 = e2.getB();
        com.ss.ugc.effectplatform.monitor.b.c(iMonitorReport, false, effectConfig, effect_id, a2, b2 != null ? b2 : "");
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(SyncTask<EffectTaskResult> syncTask, EffectTaskResult response) {
        kotlin.jvm.internal.l.d(syncTask, "syncTask");
        kotlin.jvm.internal.l.d(response, "response");
        super.a((SyncTask<SyncTask<EffectTaskResult>>) syncTask, (SyncTask<EffectTaskResult>) response);
        c.a.e.b.a.a("EffectFetcherTask", "download effect: " + this.f1178f.getEffect_id() + ", name: " + this.f1178f.getName() + " success");
        IMonitorReport iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(this.i.s().a(), IMonitorReport.class, "com.byted.broadcast.lite");
        if (iMonitorReport != null) {
            EffectConfig effectConfig = this.i;
            String effect_id = this.f1178f.getEffect_id();
            Pair[] pairArr = new Pair[4];
            pairArr[0] = t.a("duration", this.c.a());
            pairArr[1] = t.a("unzip_time", this.f1176d.a());
            pairArr[2] = t.a("size", this.f1177e.a());
            String str = (String) ZeusTransformUtils.preCheckCast(this.b.a(), String.class, "com.byted.broadcast.lite");
            if (str == null) {
                str = "";
            }
            pairArr[3] = t.a("download_url", str);
            com.ss.ugc.effectplatform.monitor.b.c(iMonitorReport, true, effectConfig, effect_id, ak.a(pairArr), null, 16, null);
        }
    }

    private final boolean a(Effect effect, ExceptionResult exceptionResult) {
        if (exceptionResult.getA() == 10001) {
            return false;
        }
        return (effect != null && exceptionResult.getA() == 10003 && effect.getEffect_type() == 1) ? false : true;
    }
}
