package c.a.utils;

import c.a.concurrent.scheduler.Scheduler;
import c.a.concurrent.scheduler.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: Transmitter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lbytekn/foundation/utils/Transmitter;", "", "()V", "TAG", "", "mainExecutor", "Lbytekn/foundation/concurrent/scheduler/Scheduler$Executor;", "transmitToMainThread", "", "runnable", "Ljava/lang/Runnable;", "transmitToMainThreadWithDelay", "delay", "", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.g.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class Transmitter {

    /* renamed from: a, reason: collision with root package name */
    public static final Transmitter f289a = new Transmitter();

    /* renamed from: b, reason: collision with root package name */
    private static final Scheduler.a f290b = k.a().a();

    /* compiled from: Transmitter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: c.a.g.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f291a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Runnable runnable) {
            super(0);
            this.f291a = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            this.f291a.run();
        }
    }

    private Transmitter() {
    }

    public final void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        l.d(runnable2, "runnable");
        Scheduler.a.C0010a.a(f290b, 0L, (Function0) ZeusTransformUtils.preCheckCast(new a(runnable2), Function0.class, "com.byted.broadcast.lite"), 1, null);
    }
}
