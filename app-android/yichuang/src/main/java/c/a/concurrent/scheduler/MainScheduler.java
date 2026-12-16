package c.a.concurrent.scheduler;

import android.os.Handler;
import android.os.Looper;
import c.a.concurrent.scheduler.Scheduler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: MainScheduler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lbytekn/foundation/concurrent/scheduler/MainScheduler;", "Lbytekn/foundation/concurrent/scheduler/Scheduler;", "()V", "destroy", "", "newExecutor", "Lbytekn/foundation/concurrent/scheduler/Scheduler$Executor;", "ExecutorImpl", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.b.d.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MainScheduler implements Scheduler {
    @Override // c.a.concurrent.scheduler.Scheduler
    public Scheduler.a a() {
        return (Scheduler.a) ZeusTransformUtils.preCheckCast(new a(), Scheduler.a.class, "com.byted.broadcast.lite");
    }

    /* compiled from: MainScheduler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J*\u0010\t\u001a\u0004\u0018\u0001H\n\"\u0004\b\u0000\u0010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\n0\fH\u0082\b¢\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lbytekn/foundation/concurrent/scheduler/MainScheduler$ExecutorImpl;", "Lbytekn/foundation/concurrent/scheduler/Scheduler$Executor;", "()V", "handler", "Landroid/os/Handler;", "monitor", "", "cancel", "", "executeIfNotRecycled", "T", "block", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "submit", "delayMillis", "", "task", "Lkotlin/Function0;", "kn_common_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: c.a.b.d.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static final class a implements Scheduler.a {

        /* renamed from: a, reason: collision with root package name */
        private volatile Handler f217a = new Handler(Looper.getMainLooper());

        /* renamed from: b, reason: collision with root package name */
        private final Object f218b = new Object();

        @Override // c.a.concurrent.scheduler.Scheduler.a
        public void a(long j, Function0<ab> function0) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            l.d(function02, "task");
            if (this.f217a != null) {
                synchronized (this.f218b) {
                    Handler handler = this.f217a;
                    if (handler != null) {
                        Boolean.valueOf(handler.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new i(function02), Runnable.class, "com.byted.broadcast.lite"), j));
                    }
                }
            }
        }
    }
}
