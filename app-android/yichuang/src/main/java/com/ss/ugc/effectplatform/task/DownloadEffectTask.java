package com.ss.ugc.effectplatform.task;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.EffectFetcher;
import com.ss.ugc.effectplatform.bridge.EffectFetcherArguments;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.listener.IFetchEffectListener;
import com.ss.ugc.effectplatform.model.DownloadEffectExtra;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.monitor.IMonitorReport;
import com.ss.ugc.effectplatform.task.result.EffectTaskResult;
import com.ss.ugc.effectplatform.util.EffectUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DownloadEffectTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0014H\u0014J\u001a\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0014H\u0014J\b\u0010\u001d\u001a\u00020\u0014H\u0016R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/ss/ugc/effectplatform/task/DownloadEffectTask;", "Lcom/ss/ugc/effectplatform/task/BaseTask;", "effect", "Lcom/ss/ugc/effectplatform/model/Effect;", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "taskFlag", "", "downloadExtra", "Lcom/ss/ugc/effectplatform/model/DownloadEffectExtra;", "(Lcom/ss/ugc/effectplatform/model/Effect;Lcom/ss/ugc/effectplatform/EffectConfig;Ljava/lang/String;Lcom/ss/ugc/effectplatform/model/DownloadEffectExtra;)V", "downLoadUrl", "", "realDownloadTask", "Lbytekn/foundation/concurrent/SharedReference;", "Lcom/ss/ugc/effectplatform/task/SyncTask;", "Lcom/ss/ugc/effectplatform/task/result/EffectTaskResult;", "shouldCreateDownloadTask", "Lbytekn/foundation/concurrent/lock/AtomicBoolean;", "cancel", "", "downloadEffect", "execute", "mobResult", "success", "", "e", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onCancel", "onPreExecute", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class DownloadEffectTask extends BaseTask {
    public static final a a = new a(null);
    private final List<String> b;
    private final c.a.b.b<SyncTask<EffectTaskResult>> c;

    /* renamed from: d, reason: collision with root package name */
    private final c.a.b.c.a f1172d;

    /* renamed from: e, reason: collision with root package name */
    private final Effect f1173e;

    /* renamed from: f, reason: collision with root package name */
    private final EffectConfig f1174f;

    /* renamed from: g, reason: collision with root package name */
    private final String f1175g;
    private final DownloadEffectExtra h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadEffectTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b extends Lambda implements Function0<ab> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ ab invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            ExceptionResult exceptionResult = new ExceptionResult(10017);
            DownloadEffectTask.this.f1174f.getK().a(DownloadEffectTask.this.f1173e, exceptionResult);
            IEffectPlatformBaseListener a = DownloadEffectTask.this.f1174f.getL().a(DownloadEffectTask.this.f1175g);
            if (!ZeusTransformUtils.instanceOf(a, IFetchEffectListener.class)) {
                a = null;
            }
            IFetchEffectListener iFetchEffectListener = (IFetchEffectListener) ZeusTransformUtils.preCheckCast(a, IFetchEffectListener.class, "com.byted.broadcast.lite");
            if (iFetchEffectListener != null) {
                iFetchEffectListener.a(DownloadEffectTask.this.f1173e, exceptionResult);
            }
            DownloadEffectTask.this.f1174f.getL().b(DownloadEffectTask.this.f1175g);
        }
    }

    public /* synthetic */ DownloadEffectTask(Effect effect, EffectConfig effectConfig, String str, DownloadEffectExtra downloadEffectExtra, int i, kotlin.jvm.internal.g gVar) {
        this(effect, effectConfig, str, (i & 8) != 0 ? (DownloadEffectExtra) ZeusTransformUtils.preCheckCast(null, DownloadEffectExtra.class, "com.byted.broadcast.lite") : downloadEffectExtra);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadEffectTask(Effect effect, EffectConfig effectConfig, String taskFlag, DownloadEffectExtra downloadEffectExtra) {
        super(taskFlag, null, 2, null);
        kotlin.jvm.internal.l.d(effect, "effect");
        kotlin.jvm.internal.l.d(effectConfig, "effectConfig");
        kotlin.jvm.internal.l.d(taskFlag, "taskFlag");
        this.f1173e = effect;
        this.f1174f = effectConfig;
        this.f1175g = taskFlag;
        this.h = downloadEffectExtra;
        this.b = EffectUtils.a.b(effect.getFile_url());
        this.c = new c.a.b.b<>((Object) null);
        this.f1172d = new c.a.b.c.a(true);
    }

    /* compiled from: DownloadEffectTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/task/DownloadEffectTask$Companion;", "", "()V", "TAG", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public void h() {
        c.a.b.c.g gVar;
        gVar = g.a;
        gVar.a();
        try {
            if (this.f1174f.getK().a(com.ss.ugc.effectplatform.model.d.a(this.f1173e))) {
                c.a.e.b.a.a("DownloadEffectTask", "effect: " + this.f1173e.getEffect_id() + ", name: " + this.f1173e.getName() + ", " + com.ss.ugc.effectplatform.model.d.a(this.f1173e) + " is now downloading, add in listener");
                IEffectPlatformBaseListener a2 = this.f1174f.getL().a(this.f1175g);
                if (!ZeusTransformUtils.instanceOf(a2, IFetchEffectListener.class)) {
                    a2 = null;
                }
                IFetchEffectListener iFetchEffectListener = (IFetchEffectListener) ZeusTransformUtils.preCheckCast(a2, IFetchEffectListener.class, "com.byted.broadcast.lite");
                if (iFetchEffectListener != null) {
                    iFetchEffectListener.a(this.f1173e);
                    this.f1174f.getK().a(this.f1173e, (IFetchEffectListener) ZeusTransformUtils.preCheckCast(new d(iFetchEffectListener, this), IFetchEffectListener.class, "com.byted.broadcast.lite"));
                }
                this.f1172d.a(false);
            } else {
                this.f1172d.a(true);
                this.f1174f.getK().d(this.f1173e);
                c.a.e.b.a.a("DownloadEffectTask", "effect: " + this.f1173e.getEffect_id() + ", name: " + this.f1173e.getName() + ", " + com.ss.ugc.effectplatform.model.d.a(this.f1173e) + " added in download list!");
            }
            ab abVar = ab.a;
        } finally {
            gVar.b();
        }
    }

    /* compiled from: DownloadEffectTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0089\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\"\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0011¸\u0006\u0012"}, d2 = {"com/ss/ugc/effectplatform/task/DownloadEffectTask$onPreExecute$1$1$1", "Lcom/ss/ugc/effectplatform/listener/IFetchEffectListener;", "onFail", "", "failedResult", "Lcom/ss/ugc/effectplatform/model/Effect;", "exception", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onProgress", "effect", "progress", "", "contentLength", "", "onStart", "onSuccess", "response", "effectplatform_release", "com/ss/ugc/effectplatform/task/DownloadEffectTask$$special$$inlined$apply$lambda$1"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.f$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class d implements IFetchEffectListener {
        final /* synthetic */ IFetchEffectListener a;
        final /* synthetic */ DownloadEffectTask b;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.ss.ugc.effectplatform.listener.IFetchEffectListener
        public void a(Effect effect) {
        }

        d(IFetchEffectListener iFetchEffectListener, DownloadEffectTask downloadEffectTask) {
            this.a = (IFetchEffectListener) ZeusTransformUtils.wrapperContextForParams(iFetchEffectListener, IFetchEffectListener.class, "com.byted.broadcast.lite");
            this.b = downloadEffectTask;
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(Effect effect) {
            b((Effect) ZeusTransformUtils.preCheckCast(effect, Effect.class, "com.byted.broadcast.lite"));
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(Effect effect, ExceptionResult exceptionResult) {
            a2((Effect) ZeusTransformUtils.preCheckCast(effect, Effect.class, "com.byted.broadcast.lite"), exceptionResult);
        }

        @Override // com.ss.ugc.effectplatform.listener.IFetchEffectListener
        public void a(Effect effect, int i, long j) {
            this.a.a(effect, i, j);
        }

        public void b(Effect effect) {
            this.a.a((IFetchEffectListener) effect);
            this.b.f1174f.getL().b(this.b.f1175g);
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(Effect effect, ExceptionResult exception) {
            kotlin.jvm.internal.l.d(exception, "exception");
            this.a.a(effect, exception);
            this.b.f1174f.getL().b(this.b.f1175g);
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public void f() {
        if (this.f1172d.a()) {
            c();
        }
    }

    private final void c() {
        EffectFetcherArguments effectFetcherArguments = new EffectFetcherArguments(this.f1173e, this.b, this.f1174f.getJ());
        if (c.a.b.c.a(this.f1174f.v()) == null) {
            a((Function0<ab>) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));
            return;
        }
        c.a.b.b<SyncTask<EffectTaskResult>> bVar = this.c;
        EffectFetcher effectFetcher = (EffectFetcher) ZeusTransformUtils.preCheckCast(this.f1174f.v().a(), EffectFetcher.class, "com.byted.broadcast.lite");
        bVar.a(effectFetcher != null ? effectFetcher.a(effectFetcherArguments) : null);
        new EffectTaskResult(this.f1173e, null).a(0).a(0L);
        SyncTask syncTask = (SyncTask) ZeusTransformUtils.preCheckCast(this.c.a(), SyncTask.class, "com.byted.broadcast.lite");
        if (syncTask != null) {
            syncTask.a((SyncTaskListener) ZeusTransformUtils.preCheckCast(new c(), SyncTaskListener.class, "com.byted.broadcast.lite"));
        }
        SyncTask syncTask2 = (SyncTask) ZeusTransformUtils.preCheckCast(this.c.a(), SyncTask.class, "com.byted.broadcast.lite");
        if (syncTask2 != null) {
            syncTask2.a();
        }
    }

    /* compiled from: DownloadEffectTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016J&\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001e\u0010\u000f\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\u0016\u0010\u0011\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016¨\u0006\u0012"}, d2 = {"com/ss/ugc/effectplatform/task/DownloadEffectTask$downloadEffect$2", "Lcom/ss/ugc/effectplatform/task/SyncTaskListener;", "Lcom/ss/ugc/effectplatform/task/result/EffectTaskResult;", "onFailed", "", "syncTask", "Lcom/ss/ugc/effectplatform/task/SyncTask;", "e", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onFinally", "onProgress", "progress", "", "totalSize", "", "onResponse", "response", "onStart", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c implements SyncTaskListener<EffectTaskResult> {
        @Override // com.ss.ugc.effectplatform.task.SyncTaskListener
        public void b(SyncTask<EffectTaskResult> syncTask) {
            kotlin.jvm.internal.l.d(syncTask, "syncTask");
        }

        /* compiled from: DownloadEffectTask.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.ss.ugc.effectplatform.task.f$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        static final class a extends Lambda implements Function0<ab> {
            final /* synthetic */ ExceptionResult b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ExceptionResult exceptionResult) {
                super(0);
                this.b = exceptionResult;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* synthetic */ ab invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                DownloadEffectTask.this.f1174f.getK().a(DownloadEffectTask.this.f1173e, this.b);
                IEffectPlatformBaseListener a = DownloadEffectTask.this.f1174f.getL().a(DownloadEffectTask.this.f1175g);
                if (!ZeusTransformUtils.instanceOf(a, IFetchEffectListener.class)) {
                    a = null;
                }
                IFetchEffectListener iFetchEffectListener = (IFetchEffectListener) ZeusTransformUtils.preCheckCast(a, IFetchEffectListener.class, "com.byted.broadcast.lite");
                if (iFetchEffectListener != null) {
                    iFetchEffectListener.a(DownloadEffectTask.this.f1173e, this.b);
                }
                DownloadEffectTask.this.f1174f.getL().b(DownloadEffectTask.this.f1175g);
            }
        }

        /* compiled from: DownloadEffectTask.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.ss.ugc.effectplatform.task.f$c$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        static final class b extends Lambda implements Function0<ab> {
            final /* synthetic */ int b;
            final /* synthetic */ long c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(int i, long j) {
                super(0);
                this.b = i;
                this.c = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* synthetic */ ab invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                DownloadEffectTask.this.f1174f.getK().a(DownloadEffectTask.this.f1173e, this.b, this.c);
                IEffectPlatformBaseListener a = DownloadEffectTask.this.f1174f.getL().a(DownloadEffectTask.this.f1175g);
                if (!ZeusTransformUtils.instanceOf(a, IFetchEffectListener.class)) {
                    a = null;
                }
                IFetchEffectListener iFetchEffectListener = (IFetchEffectListener) ZeusTransformUtils.preCheckCast(a, IFetchEffectListener.class, "com.byted.broadcast.lite");
                if (iFetchEffectListener != null) {
                    iFetchEffectListener.a(DownloadEffectTask.this.f1173e, this.b, this.c);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DownloadEffectTask.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.ss.ugc.effectplatform.task.f$c$c, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        public static final class C0052c extends Lambda implements Function0<ab> {
            final /* synthetic */ EffectTaskResult b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0052c(EffectTaskResult effectTaskResult) {
                super(0);
                this.b = effectTaskResult;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* synthetic */ ab invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                DownloadEffectTask.this.f1174f.getK().b(DownloadEffectTask.this.f1173e);
                IEffectPlatformBaseListener a = DownloadEffectTask.this.f1174f.getL().a(DownloadEffectTask.this.f1175g);
                if (!ZeusTransformUtils.instanceOf(a, IFetchEffectListener.class)) {
                    a = null;
                }
                IFetchEffectListener iFetchEffectListener = (IFetchEffectListener) ZeusTransformUtils.preCheckCast(a, IFetchEffectListener.class, "com.byted.broadcast.lite");
                if (iFetchEffectListener != null) {
                    iFetchEffectListener.a((IFetchEffectListener) this.b.getC());
                }
                DownloadEffectTask.this.f1174f.getL().b(DownloadEffectTask.this.f1175g);
            }
        }

        /* compiled from: DownloadEffectTask.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.ss.ugc.effectplatform.task.f$c$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        static final class d extends Lambda implements Function0<ab> {
            d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* synthetic */ ab invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                DownloadEffectTask.this.f1174f.getK().c(DownloadEffectTask.this.f1173e);
                IEffectPlatformBaseListener a = DownloadEffectTask.this.f1174f.getL().a(DownloadEffectTask.this.f1175g);
                if (!ZeusTransformUtils.instanceOf(a, IFetchEffectListener.class)) {
                    a = null;
                }
                IFetchEffectListener iFetchEffectListener = (IFetchEffectListener) ZeusTransformUtils.preCheckCast(a, IFetchEffectListener.class, "com.byted.broadcast.lite");
                if (iFetchEffectListener != null) {
                    iFetchEffectListener.a(DownloadEffectTask.this.f1173e);
                }
            }
        }

        c() {
        }

        @Override // com.ss.ugc.effectplatform.task.SyncTaskListener
        public /* synthetic */ void a(SyncTask<EffectTaskResult> syncTask, EffectTaskResult effectTaskResult) {
            a2(syncTask, (EffectTaskResult) ZeusTransformUtils.preCheckCast(effectTaskResult, EffectTaskResult.class, "com.byted.broadcast.lite"));
        }

        @Override // com.ss.ugc.effectplatform.task.SyncTaskListener
        public void a(SyncTask<EffectTaskResult> syncTask) {
            kotlin.jvm.internal.l.d(syncTask, "syncTask");
            DownloadEffectTask.this.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new d(), Function0.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(SyncTask<EffectTaskResult> syncTask, EffectTaskResult response) {
            kotlin.jvm.internal.l.d(syncTask, "syncTask");
            kotlin.jvm.internal.l.d(response, "response");
            DownloadEffectTask.this.a(true, null);
            c.a.e.b.a.a("DownloadEffectTask", "fetchEffect: " + DownloadEffectTask.this.f1173e.getName() + " onSuccess");
            DownloadEffectTask.this.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new C0052c(response), Function0.class, "com.byted.broadcast.lite"));
        }

        @Override // com.ss.ugc.effectplatform.task.SyncTaskListener
        public void a(SyncTask<EffectTaskResult> syncTask, int i, long j) {
            kotlin.jvm.internal.l.d(syncTask, "syncTask");
            DownloadEffectTask.this.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new b(i, j), Function0.class, "com.byted.broadcast.lite"));
        }

        @Override // com.ss.ugc.effectplatform.task.SyncTaskListener
        public void a(SyncTask<EffectTaskResult> syncTask, ExceptionResult e2) {
            kotlin.jvm.internal.l.d(syncTask, "syncTask");
            kotlin.jvm.internal.l.d(e2, "e");
            DownloadEffectTask.this.a(false, e2);
            c.a.e.b.a.a("DownloadEffectTask", "fetchEffect: " + DownloadEffectTask.this.f1173e.getName() + " onFailed");
            DownloadEffectTask.this.a((Function0<ab>) ZeusTransformUtils.preCheckCast(new a(e2), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z, ExceptionResult exceptionResult) {
        DownloadEffectExtra downloadEffectExtra;
        String str;
        String b2;
        if (this.f1174f.s().a() == null || (downloadEffectExtra = this.h) == null) {
            return;
        }
        if (kotlin.jvm.internal.l.a((Object) "beautify", (Object) downloadEffectExtra.getPanel()) || kotlin.jvm.internal.l.a((Object) "beautifynew", (Object) this.h.getPanel())) {
            int i = !z ? 1 : 0;
            StringBuilder sb = new StringBuilder();
            List<String> list = this.b;
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    sb.append((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
                    sb.append(",");
                }
            }
            IMonitorReport iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(this.f1174f.s().a(), IMonitorReport.class, "com.byted.broadcast.lite");
            if (iMonitorReport != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("effect_id", this.f1173e.getEffect_id());
                hashMap.put("effect_name", this.f1173e.getName());
                String l = this.f1174f.getL();
                String str2 = "";
                if (l == null) {
                    l = "";
                }
                hashMap.put(MonitorConstants.EXTRA_APP_ID, l);
                String c2 = this.f1174f.getC();
                if (c2 == null) {
                    c2 = "";
                }
                hashMap.put("access_key", c2);
                hashMap.put("download_urls", sb.toString());
                String panel = this.h.getPanel();
                if (panel == null) {
                    panel = "";
                }
                hashMap.put("panel", panel);
                if (exceptionResult == null) {
                    str = "";
                } else {
                    str = "" + exceptionResult.getA();
                }
                hashMap.put(MonitorConstants.EXTRA_DOWNLOAD_ERROR_CODE, str);
                if (exceptionResult != null && (b2 = exceptionResult.getB()) != null) {
                    str2 = b2;
                }
                hashMap.put("error_msg", str2);
                hashMap.put("effect_platform_type", 1);
                iMonitorReport.a("effect_resource_download_success_rate", i, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            }
        }
    }
}
