package com.ss.ugc.effectplatform.task;

import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.cache.ICache;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WriteUpdateTagTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\nH\u0014J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/ss/ugc/effectplatform/task/WriteUpdateTagTask;", "Lcom/ss/ugc/effectplatform/task/BaseTask;", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "mTaskId", "", "tagsCachedMap", "Lbytekn/foundation/collections/SharedMutableMap;", "(Lcom/ss/ugc/effectplatform/EffectConfig;Ljava/lang/String;Lbytekn/foundation/collections/SharedMutableMap;)V", "execute", "", "onCancel", "onFail", "e", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onSuccess", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.s, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class WriteUpdateTagTask extends BaseTask {
    public static final a a = new a(null);
    private final EffectConfig b;
    private final String c;

    /* renamed from: d, reason: collision with root package name */
    private final c.a.a.b<String, String> f1189d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WriteUpdateTagTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.s$b */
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
            IEffectPlatformBaseListener a = WriteUpdateTagTask.this.b.getL().a(WriteUpdateTagTask.this.c);
            if (a != null) {
                a.a(null, this.b);
            }
            WriteUpdateTagTask.this.b.getL().b(WriteUpdateTagTask.this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WriteUpdateTagTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.s$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c extends Lambda implements Function0<ab> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ ab invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            IEffectPlatformBaseListener a = WriteUpdateTagTask.this.b.getL().a(WriteUpdateTagTask.this.c);
            if (a != null) {
                a.a("");
            }
            WriteUpdateTagTask.this.b.getL().b(WriteUpdateTagTask.this.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WriteUpdateTagTask(EffectConfig effectConfig, String mTaskId, c.a.a.b<String, String> bVar) {
        super(mTaskId, null, 2, null);
        kotlin.jvm.internal.l.d(effectConfig, "effectConfig");
        kotlin.jvm.internal.l.d(mTaskId, "mTaskId");
        this.b = effectConfig;
        this.c = mTaskId;
        this.f1189d = bVar;
    }

    /* compiled from: WriteUpdateTagTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/task/WriteUpdateTagTask$Companion;", "", "()V", "TAG", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.task.s$a */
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
        ICache iCache;
        HashMap hashMap = new HashMap();
        c.a.a.b<String, String> bVar = this.f1189d;
        if (bVar != null) {
            hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(bVar, Map.class, "com.byted.broadcast.lite"));
        }
        try {
            IJsonConverter r = this.b.getR();
            String a2 = r != null ? r.getA().a(hashMap) : null;
            if (a2 != null && (iCache = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(this.b.w()), ICache.class, "com.byted.broadcast.lite")) != null) {
                iCache.a("updatetime", a2);
            }
            c();
        } catch (Exception e2) {
            a(new ExceptionResult(e2));
            c.a.e.b.a(c.a.e.b.a, "WriteUpdateTagTask", String.valueOf(e2), (Throwable) null, 4, (Object) null);
        }
    }

    private final void c() {
        a((Function0<ab>) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));
    }

    private final void a(ExceptionResult exceptionResult) {
        a((Function0<ab>) ZeusTransformUtils.preCheckCast(new b(exceptionResult), Function0.class, "com.byted.broadcast.lite"));
    }
}
