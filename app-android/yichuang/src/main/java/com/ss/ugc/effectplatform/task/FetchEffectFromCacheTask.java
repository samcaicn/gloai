package com.ss.ugc.effectplatform.task;

import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.cache.ICache;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FetchEffectFromCacheTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\nH\u0014J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/ss/ugc/effectplatform/task/FetchEffectFromCacheTask;", "Lcom/ss/ugc/effectplatform/task/BaseTask;", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "effect", "Lcom/ss/ugc/effectplatform/model/Effect;", "taskFlag", "", "(Lcom/ss/ugc/effectplatform/EffectConfig;Lcom/ss/ugc/effectplatform/model/Effect;Ljava/lang/String;)V", "execute", "", "onCancel", "onFail", "e", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class FetchEffectFromCacheTask extends BaseTask {
    private final EffectConfig a;
    private final Effect b;
    private final String c;

    /* compiled from: FetchEffectFromCacheTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class a extends Lambda implements Function0<ab> {
        final /* synthetic */ Effect b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Effect effect) {
            super(0);
            this.b = effect;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ ab invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            IEffectPlatformBaseListener a = FetchEffectFromCacheTask.this.a.getL().a(FetchEffectFromCacheTask.this.c);
            if (a != null) {
                a.a(this.b);
            }
            FetchEffectFromCacheTask.this.a.getL().b(FetchEffectFromCacheTask.this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FetchEffectFromCacheTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.i$b */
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
            IEffectPlatformBaseListener a = FetchEffectFromCacheTask.this.a.getL().a(FetchEffectFromCacheTask.this.c);
            if (a != null) {
                a.a(FetchEffectFromCacheTask.this.b, this.b);
            }
            FetchEffectFromCacheTask.this.a.getL().b(FetchEffectFromCacheTask.this.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchEffectFromCacheTask(EffectConfig effectConfig, Effect effect, String taskFlag) {
        super(taskFlag, null, 2, null);
        kotlin.jvm.internal.l.d(effectConfig, "effectConfig");
        kotlin.jvm.internal.l.d(taskFlag, "taskFlag");
        this.a = effectConfig;
        this.b = effect;
        this.c = taskFlag;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public void f() {
        Effect effect;
        if (this.b == null || this.a.w().a() == null) {
            a(new ExceptionResult(10003));
        }
        ICache iCache = (ICache) ZeusTransformUtils.preCheckCast(this.a.w().a(), ICache.class, "com.byted.broadcast.lite");
        if (iCache == null || (effect = this.b) == null) {
            return;
        }
        try {
            if (iCache.e(effect.getId())) {
                a((Function0<ab>) ZeusTransformUtils.preCheckCast(new a(effect), Function0.class, "com.byted.broadcast.lite"));
            } else {
                a(new ExceptionResult(10003));
            }
        } catch (Exception e2) {
            a(new ExceptionResult(e2));
        }
    }

    private final void a(ExceptionResult exceptionResult) {
        a((Function0<ab>) ZeusTransformUtils.preCheckCast(new b(exceptionResult), Function0.class, "com.byted.broadcast.lite"));
    }
}
