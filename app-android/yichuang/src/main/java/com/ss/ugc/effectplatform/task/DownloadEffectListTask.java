package com.ss.ugc.effectplatform.task;

import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.listener.IFetchEffectListener;
import com.ss.ugc.effectplatform.model.DownloadEffectExtra;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.util.TaskUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DownloadEffectListTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0006H\u0002J\b\u0010\u0017\u001a\u00020\u0014H\u0014J\b\u0010\u0018\u001a\u00020\u0014H\u0014J\u001c\u0010\u0019\u001a\u00020\u00142\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u001b\u001a\u00020\u0011J\u0014\u0010\u001c\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00100\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/ss/ugc/effectplatform/task/DownloadEffectListTask;", "Lcom/ss/ugc/effectplatform/task/BaseTask;", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "effectList", "", "Lcom/ss/ugc/effectplatform/model/Effect;", "taskFlag", "", "extra", "Lcom/ss/ugc/effectplatform/model/DownloadEffectExtra;", "(Lcom/ss/ugc/effectplatform/EffectConfig;Ljava/util/List;Ljava/lang/String;Lcom/ss/ugc/effectplatform/model/DownloadEffectExtra;)V", "downloadedEffectList", "Lbytekn/foundation/collections/SharedMutableList;", "downloadingEffectList", "failedEffectList", "Lkotlin/Pair;", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "waitingDownloadEffectList", "checkDownloadTask", "", "downloadEffect", "effect", "execute", "onCancel", "onFail", "failedList", "e", "onSuccess", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class DownloadEffectListTask extends BaseTask {
    public static final a a = new a(null);
    private final c.a.a.a<Effect> b;
    private final c.a.a.a<String> c;

    /* renamed from: d, reason: collision with root package name */
    private final c.a.a.a<Effect> f1168d;

    /* renamed from: e, reason: collision with root package name */
    private final c.a.a.a<Pair<Effect, ExceptionResult>> f1169e;

    /* renamed from: f, reason: collision with root package name */
    private final EffectConfig f1170f;

    /* renamed from: g, reason: collision with root package name */
    private final List<Effect> f1171g;
    private final String h;
    private final DownloadEffectExtra i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadEffectListTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c extends Lambda implements Function0<ab> {
        final /* synthetic */ ExceptionResult b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ExceptionResult exceptionResult) {
            super(0);
            this.b = exceptionResult;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ ab invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            IEffectPlatformBaseListener a = DownloadEffectListTask.this.f1170f.getL().a(DownloadEffectListTask.this.h);
            if (a != null) {
                a.a(DownloadEffectListTask.this.f1171g, this.b);
            }
            DownloadEffectListTask.this.f1170f.getL().b(DownloadEffectListTask.this.h);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadEffectListTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class d extends Lambda implements Function0<ab> {
        final /* synthetic */ DownloadEffectListTask a;
        final /* synthetic */ List b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(DownloadEffectListTask downloadEffectListTask, List list) {
            super(0);
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.a = downloadEffectListTask;
            this.b = list2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ ab invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            IEffectPlatformBaseListener a = this.a.f1170f.getL().a(this.a.h);
            if (a != null) {
                a.a(this.b);
            }
            this.a.f1170f.getL().b(this.a.h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadEffectListTask(EffectConfig effectConfig, List<? extends Effect> list, String taskFlag, DownloadEffectExtra downloadEffectExtra) {
        super(taskFlag, effectConfig.getL());
        List<Effect> effectList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(effectConfig, "effectConfig");
        kotlin.jvm.internal.l.d(effectList, "effectList");
        kotlin.jvm.internal.l.d(taskFlag, "taskFlag");
        this.f1170f = effectConfig;
        this.f1171g = effectList;
        this.h = taskFlag;
        this.i = downloadEffectExtra;
        c.a.a.a<Effect> aVar = new c.a.a.a<>(true);
        this.b = aVar;
        this.c = new c.a.a.a<>(true);
        this.f1168d = new c.a.a.a<>(true);
        this.f1169e = new c.a.a.a<>(true);
        aVar.addAll((Collection) ZeusTransformUtils.preCheckCast(effectList, Collection.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: DownloadEffectListTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/task/DownloadEffectListTask$Companion;", "", "()V", "MAX_DOWNLOAD_SIZE", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public void f() {
        if (this.b.isEmpty()) {
            a((List<? extends Effect>) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite"));
        } else {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        ExceptionResult exceptionResult;
        Pair pair;
        c.a.b.c.g gVar;
        Effect effect;
        if (!((Collection) ZeusTransformUtils.preCheckCast(this.b, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            if (this.c.size() < 5) {
                int size = 5 - this.c.size();
                int i = 0;
                while (i <= size && (!((Collection) ZeusTransformUtils.preCheckCast(this.b, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                    gVar = e.a;
                    gVar.a();
                    try {
                        c.a.a.a<Effect> aVar = this.b;
                        if (!(!((Collection) ZeusTransformUtils.preCheckCast(aVar, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                            aVar = null;
                        }
                        if (aVar != null && (effect = (Effect) ZeusTransformUtils.preCheckCast(aVar.remove(0), Effect.class, "com.byted.broadcast.lite")) != null) {
                            a(effect);
                            int i2 = i + 1;
                            Integer.valueOf(i);
                            i = i2;
                        }
                    } finally {
                        gVar.b();
                    }
                }
                return;
            }
            return;
        }
        if (this.f1168d.size() + this.f1169e.size() == this.f1171g.size()) {
            if (this.f1168d.size() == this.f1171g.size()) {
                a(this.f1171g);
                return;
            }
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.f1169e, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(kotlin.collections.s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                collection.add((Effect) ZeusTransformUtils.preCheckCast(((Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite")).a(), Effect.class, "com.byted.broadcast.lite"));
            }
            List<? extends Effect> list = (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
            c.a.a.a<Pair<Effect, ExceptionResult>> aVar2 = this.f1169e;
            c.a.a.a<Pair<Effect, ExceptionResult>> aVar3 = ((Collection) ZeusTransformUtils.preCheckCast(aVar2, Collection.class, "com.byted.broadcast.lite")).isEmpty() ^ true ? aVar2 : null;
            if (aVar3 == null || (pair = (Pair) ZeusTransformUtils.preCheckCast(aVar3.get(0), Pair.class, "com.byted.broadcast.lite")) == null || (exceptionResult = (ExceptionResult) ZeusTransformUtils.preCheckCast(pair.b(), ExceptionResult.class, "com.byted.broadcast.lite")) == null) {
                exceptionResult = new ExceptionResult(10002);
            }
            a(list, exceptionResult);
        }
    }

    private final void a(Effect effect) {
        this.c.add(effect.getId());
        String a2 = TaskUtil.a.a();
        this.f1170f.getL().a(a2, (IEffectPlatformBaseListener) ZeusTransformUtils.preCheckCast(new b(), IEffectPlatformBaseListener.class, "com.byted.broadcast.lite"));
        DownloadEffectTask downloadEffectTask = new DownloadEffectTask(effect, this.f1170f, a2, this.i);
        TaskManager a3 = this.f1170f.getA();
        if (a3 != null) {
            a3.a((c.a.f.c) ZeusTransformUtils.preCheckCast(downloadEffectTask, c.a.f.c.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: DownloadEffectListTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\"\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0011"}, d2 = {"com/ss/ugc/effectplatform/task/DownloadEffectListTask$downloadEffect$iFetchEffectListener$1", "Lcom/ss/ugc/effectplatform/listener/IFetchEffectListener;", "onFail", "", "failedResult", "Lcom/ss/ugc/effectplatform/model/Effect;", "exception", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onProgress", "effect", "progress", "", "contentLength", "", "onStart", "onSuccess", "response", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b implements IFetchEffectListener {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.ss.ugc.effectplatform.listener.IFetchEffectListener
        public void a(Effect effect) {
        }

        @Override // com.ss.ugc.effectplatform.listener.IFetchEffectListener
        public void a(Effect effect, int i, long j) {
        }

        b() {
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(Effect effect) {
            b((Effect) ZeusTransformUtils.preCheckCast(effect, Effect.class, "com.byted.broadcast.lite"));
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(Effect effect, ExceptionResult exceptionResult) {
            a2((Effect) ZeusTransformUtils.preCheckCast(effect, Effect.class, "com.byted.broadcast.lite"), exceptionResult);
        }

        public void b(Effect effect) {
            if (effect != null) {
                DownloadEffectListTask.this.c.remove(effect.getId());
                DownloadEffectListTask.this.f1168d.add(effect);
            }
            DownloadEffectListTask.this.c();
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(Effect effect, ExceptionResult exception) {
            kotlin.jvm.internal.l.d(exception, "exception");
            if (effect != null) {
                DownloadEffectListTask.this.c.remove(effect.getId());
                DownloadEffectListTask.this.f1169e.add(new Pair(effect, exception));
            }
            DownloadEffectListTask.this.c();
        }
    }

    public final void a(List<? extends Effect> list) {
        List downloadedEffectList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(downloadedEffectList, "downloadedEffectList");
        a((Function0<ab>) ZeusTransformUtils.preCheckCast(new d(this, downloadedEffectList), Function0.class, "com.byted.broadcast.lite"));
    }

    public final void a(List<? extends Effect> list, ExceptionResult e2) {
        List failedList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(failedList, "failedList");
        kotlin.jvm.internal.l.d(e2, "e");
        if (!((Collection) ZeusTransformUtils.preCheckCast(failedList, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            a((Function0<ab>) ZeusTransformUtils.preCheckCast(new c(e2), Function0.class, "com.byted.broadcast.lite"));
        }
    }
}
