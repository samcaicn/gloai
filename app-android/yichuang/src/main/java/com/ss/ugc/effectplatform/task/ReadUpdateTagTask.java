package com.ss.ugc.effectplatform.task;

import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.texturerender.effect.AbsEffect;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.cache.ICache;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReadUpdateTagTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002J,\u0010\r\u001a\u00020\b2\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/ss/ugc/effectplatform/task/ReadUpdateTagTask;", "Lcom/ss/ugc/effectplatform/task/BaseTask;", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", DBDefinition.TASK_ID, "", "(Lcom/ss/ugc/effectplatform/EffectConfig;Ljava/lang/String;)V", "execute", "", "onCancel", "onFail", "e", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onSuccess", "tagsCacheMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ReadUpdateTagTask extends BaseTask {
    private final EffectConfig a;
    private final String b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReadUpdateTagTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.o$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a extends Lambda implements Function0<ab> {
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
            IEffectPlatformBaseListener a = ReadUpdateTagTask.this.a.getL().a(ReadUpdateTagTask.this.b);
            if (a != null) {
                a.a(null, this.b);
            }
            ReadUpdateTagTask.this.a.getL().b(ReadUpdateTagTask.this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReadUpdateTagTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.o$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b extends Lambda implements Function0<ab> {
        final /* synthetic */ HashMap b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(HashMap hashMap) {
            super(0);
            this.b = hashMap;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ ab invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            IEffectPlatformBaseListener a = ReadUpdateTagTask.this.a.getL().a(ReadUpdateTagTask.this.b);
            if (a != null) {
                a.a(this.b);
            }
            ReadUpdateTagTask.this.a.getL().b(ReadUpdateTagTask.this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadUpdateTagTask(EffectConfig effectConfig, String taskId) {
        super(taskId, null, 2, null);
        kotlin.jvm.internal.l.d(effectConfig, "effectConfig");
        kotlin.jvm.internal.l.d(taskId, "taskId");
        this.a = effectConfig;
        this.b = taskId;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public void f() {
        ICache iCache = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(this.a.w()), ICache.class, "com.byted.broadcast.lite");
        String b2 = iCache != null ? iCache.b("updatetime") : null;
        if (b2 == null) {
            a(new ExceptionResult(AbsEffect.OPTION_EFFECT_INT_VIEWPORT_Y));
            return;
        }
        try {
            IJsonConverter r = this.a.getR();
            HashMap<String, String> hashMap = r != null ? (HashMap) ZeusTransformUtils.preCheckCast(r.getA().a(b2, HashMap.class), HashMap.class, "com.byted.broadcast.lite") : null;
            if (hashMap != null) {
                a(hashMap);
            } else {
                a(new ExceptionResult((Exception) ZeusTransformUtils.preCheckCast(new IllegalStateException("local file destroy"), Exception.class, "com.byted.broadcast.lite")));
            }
        } catch (Exception e2) {
            a(new ExceptionResult(e2));
        }
    }

    private final void a(HashMap<String, String> hashMap) {
        a((Function0<ab>) ZeusTransformUtils.preCheckCast(new b(hashMap), Function0.class, "com.byted.broadcast.lite"));
    }

    private final void a(ExceptionResult exceptionResult) {
        a((Function0<ab>) ZeusTransformUtils.preCheckCast(new a(exceptionResult), Function0.class, "com.byted.broadcast.lite"));
    }
}
