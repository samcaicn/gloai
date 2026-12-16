package c.a.concurrent.scheduler;

import c.a.concurrent.scheduler.Scheduler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ExecutorServiceScheduler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lbytekn/foundation/concurrent/scheduler/ExecutorServiceScheduler;", "Lbytekn/foundation/concurrent/scheduler/Scheduler;", "executorServiceStrategy", "Lbytekn/foundation/concurrent/scheduler/ExecutorServiceStrategy;", "(Lbytekn/foundation/concurrent/scheduler/ExecutorServiceStrategy;)V", "destroy", "", "newExecutor", "Lbytekn/foundation/concurrent/scheduler/Scheduler$Executor;", "ExecutorImpl", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.b.d.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ExecutorServiceScheduler implements Scheduler {

    /* renamed from: a, reason: collision with root package name */
    private final ExecutorServiceStrategy f208a;

    public ExecutorServiceScheduler(ExecutorServiceStrategy executorServiceStrategy) {
        ExecutorServiceStrategy executorServiceStrategy2 = (ExecutorServiceStrategy) ZeusTransformUtils.wrapperContextForParams(executorServiceStrategy, ExecutorServiceStrategy.class, "com.byted.broadcast.lite");
        l.d(executorServiceStrategy2, "executorServiceStrategy");
        this.f208a = executorServiceStrategy2;
    }

    @Override // c.a.concurrent.scheduler.Scheduler
    public Scheduler.a a() {
        return (Scheduler.a) ZeusTransformUtils.preCheckCast(new a(this.f208a), Scheduler.a.class, "com.byted.broadcast.lite");
    }

    /* compiled from: ExecutorServiceScheduler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0016J*\u0010\u000b\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\f0\u000eH\u0082\b¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0014H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lbytekn/foundation/concurrent/scheduler/ExecutorServiceScheduler$ExecutorImpl;", "Lbytekn/foundation/concurrent/scheduler/Scheduler$Executor;", "executorServiceStrategy", "Lbytekn/foundation/concurrent/scheduler/ExecutorServiceStrategy;", "(Lbytekn/foundation/concurrent/scheduler/ExecutorServiceStrategy;)V", "executor", "Ljava/util/concurrent/ScheduledExecutorService;", "monitor", "", "cancel", "", "executeIfNotRecycled", "T", "block", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "submit", "delayMillis", "", "task", "Lkotlin/Function0;", "Companion", "kn_common_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: c.a.b.d.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static final class a implements Scheduler.a {

        /* renamed from: a, reason: collision with root package name */
        @Deprecated
        public static final C0008a f209a = new C0008a(null);

        /* renamed from: b, reason: collision with root package name */
        private volatile ScheduledExecutorService f210b;

        /* renamed from: c, reason: collision with root package name */
        private final Object f211c;
        private final ExecutorServiceStrategy d;

        public a(ExecutorServiceStrategy executorServiceStrategy) {
            ExecutorServiceStrategy executorServiceStrategy2 = (ExecutorServiceStrategy) ZeusTransformUtils.wrapperContextForParams(executorServiceStrategy, ExecutorServiceStrategy.class, "com.byted.broadcast.lite");
            l.d(executorServiceStrategy2, "executorServiceStrategy");
            this.d = executorServiceStrategy2;
            this.f210b = executorServiceStrategy2.a();
            this.f211c = new Object();
        }

        /* compiled from: ExecutorServiceScheduler.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¨\u0006\b"}, d2 = {"Lbytekn/foundation/concurrent/scheduler/ExecutorServiceScheduler$ExecutorImpl$Companion;", "", "()V", "wrapSchedulerTaskSafe", "Ljava/lang/Runnable;", "task", "Lkotlin/Function0;", "", "kn_common_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: c.a.b.d.e$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        private static final class C0008a {
            private C0008a() {
            }

            public /* synthetic */ C0008a(g gVar) {
                this();
            }

            public static final /* synthetic */ Runnable a(C0008a c0008a, Function0 function0) {
                return c0008a.a((Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"));
            }

            private final Runnable a(Function0<ab> function0) {
                return (Runnable) ZeusTransformUtils.preCheckCast(new RunnableC0009a((Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite")), Runnable.class, "com.byted.broadcast.lite");
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: ExecutorServiceScheduler.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
            /* renamed from: c.a.b.d.e$a$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
            public static final class RunnableC0009a implements Runnable {

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ Function0 f212a;

                RunnableC0009a(Function0 function0) {
                    this.f212a = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.f212a.invoke();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        }

        @Override // c.a.concurrent.scheduler.Scheduler.a
        public void a(long j, Function0<ab> function0) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            l.d(function02, "task");
            if (this.f210b != null) {
                synchronized (this.f211c) {
                    ScheduledExecutorService scheduledExecutorService = this.f210b;
                    if (scheduledExecutorService != null) {
                        scheduledExecutorService.schedule(C0008a.a(f209a, function02), j, TimeUnit.MILLISECONDS);
                    }
                }
            }
        }
    }
}
