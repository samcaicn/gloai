package com.ss.ugc.effectplatform.task;

import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.cache.ICache;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.EffectChannelModel;
import com.ss.ugc.effectplatform.model.EffectChannelResponse;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.util.BuildEffectChannelResponse;
import com.ss.ugc.effectplatform.util.EffectCacheKeyGenerator;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FetchPanelEffectListCacheTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/ss/ugc/effectplatform/task/FetchPanelEffectListCacheTask;", "Lcom/ss/ugc/effectplatform/task/BaseTask;", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "panel", "", "taskFlag", "(Lcom/ss/ugc/effectplatform/EffectConfig;Ljava/lang/String;Ljava/lang/String;)V", "execute", "", "onCancel", "onFail", "exceptionResult", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onSuccess", "result", "Lcom/ss/ugc/effectplatform/model/EffectChannelResponse;", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class FetchPanelEffectListCacheTask extends BaseTask {
    public static final a a = new a(null);
    private final EffectConfig b;
    private final String c;

    /* renamed from: d, reason: collision with root package name */
    private final String f1182d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FetchPanelEffectListCacheTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.l$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b extends Lambda implements Function0<ab> {
        final /* synthetic */ ExceptionResult b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ExceptionResult exceptionResult) {
            super(0);
            this.b = exceptionResult;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ ab invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            IEffectPlatformBaseListener a = FetchPanelEffectListCacheTask.this.b.getL().a(FetchPanelEffectListCacheTask.this.f1182d);
            if (a != null) {
                a.a(null, this.b);
            }
            FetchPanelEffectListCacheTask.this.b.getL().b(FetchPanelEffectListCacheTask.this.f1182d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FetchPanelEffectListCacheTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.l$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c extends Lambda implements Function0<ab> {
        final /* synthetic */ EffectChannelResponse b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(EffectChannelResponse effectChannelResponse) {
            super(0);
            this.b = effectChannelResponse;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ ab invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            IEffectPlatformBaseListener a = FetchPanelEffectListCacheTask.this.b.getL().a(FetchPanelEffectListCacheTask.this.f1182d);
            if (a != null) {
                a.a(this.b);
            }
            FetchPanelEffectListCacheTask.this.b.getL().b(FetchPanelEffectListCacheTask.this.f1182d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchPanelEffectListCacheTask(EffectConfig effectConfig, String panel, String taskFlag) {
        super(taskFlag, null, 2, null);
        kotlin.jvm.internal.l.d(effectConfig, "effectConfig");
        kotlin.jvm.internal.l.d(panel, "panel");
        kotlin.jvm.internal.l.d(taskFlag, "taskFlag");
        this.b = effectConfig;
        this.c = panel;
        this.f1182d = taskFlag;
    }

    /* compiled from: FetchPanelEffectListCacheTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/task/FetchPanelEffectListCacheTask$Companion;", "", "()V", "TAG", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.l$a */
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
        ICache iCache = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(this.b.w()), ICache.class, "com.byted.broadcast.lite");
        c.a.d.a.c c2 = iCache != null ? iCache.c(EffectCacheKeyGenerator.a.a(this.b.getF1073g(), this.c)) : null;
        if (c2 == null) {
            a(new ExceptionResult(10004));
            return;
        }
        EffectChannelModel effectChannelModel = (EffectChannelModel) ZeusTransformUtils.preCheckCast(null, EffectChannelModel.class, "com.byted.broadcast.lite");
        try {
            try {
                String a2 = c.a.d.a.d.a(c.a.d.a.d.a, c2, (c.a.d.a.b) null, 2, (Object) null);
                IJsonConverter r = this.b.getR();
                EffectChannelModel effectChannelModel2 = r != null ? (EffectChannelModel) ZeusTransformUtils.preCheckCast(r.getA().a(a2, EffectChannelModel.class), EffectChannelModel.class, "com.byted.broadcast.lite") : null;
                c.a.d.a.d.a.a((c.a.d.a.k) ZeusTransformUtils.preCheckCast(c2, c.a.d.a.k.class, "com.byted.broadcast.lite"));
                effectChannelModel = effectChannelModel2;
            } catch (Exception e2) {
                c.a.e.b.a(c.a.e.b.a, "FetchPanelEffectListCacheTask", "Json Parse Exception: " + e2, (Throwable) null, 4, (Object) null);
                ICache iCache2 = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(this.b.w()), ICache.class, "com.byted.broadcast.lite");
                if (iCache2 != null) {
                    iCache2.d(EffectCacheKeyGenerator.a.a(this.b.getF1073g(), this.c));
                }
                c.a.d.a.d.a.a((c.a.d.a.k) ZeusTransformUtils.preCheckCast(c2, c.a.d.a.k.class, "com.byted.broadcast.lite"));
            }
            if (effectChannelModel == null || !effectChannelModel.checkValued()) {
                a(new ExceptionResult(10004));
            } else {
                a(new BuildEffectChannelResponse(this.c, this.b.getJ(), true).a(effectChannelModel));
            }
        } catch (Throwable th) {
            c.a.d.a.d.a.a((c.a.d.a.k) ZeusTransformUtils.preCheckCast(c2, c.a.d.a.k.class, "com.byted.broadcast.lite"));
            throw th;
        }
    }

    private final void a(ExceptionResult exceptionResult) {
        a((Function0<ab>) ZeusTransformUtils.preCheckCast(new b(exceptionResult), Function0.class, "com.byted.broadcast.lite"));
    }

    private final void a(EffectChannelResponse effectChannelResponse) {
        a((Function0<ab>) ZeusTransformUtils.preCheckCast(new c(effectChannelResponse), Function0.class, "com.byted.broadcast.lite"));
    }
}
