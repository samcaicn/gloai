package k.a.t.g;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.schedulers.RxThreadFactory;
import io.reactivex.internal.schedulers.ScheduledDirectTask;
import io.reactivex.internal.schedulers.ScheduledRunnable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import k.a.m;

/* compiled from: SingleScheduler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class f extends m {
    public static final RxThreadFactory b;
    public static final ScheduledExecutorService c;
    public final AtomicReference<ScheduledExecutorService> a;

    /* compiled from: SingleScheduler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a extends m.b {
        public final ScheduledExecutorService a;
        public final k.a.q.a b = new k.a.q.a();
        public volatile boolean c;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.a = scheduledExecutorService;
        }

        @Override // k.a.m.b
        public k.a.q.b c(Runnable runnable, long j2, TimeUnit timeUnit) {
            Future schedule;
            if (this.c) {
                return EmptyDisposable.INSTANCE;
            }
            k.a.q.b scheduledRunnable = new ScheduledRunnable(k.a.v.a.s(runnable), this.b);
            this.b.b(scheduledRunnable);
            try {
                if (j2 <= 0) {
                    schedule = this.a.submit((Callable) scheduledRunnable);
                } else {
                    schedule = this.a.schedule((Callable) scheduledRunnable, j2, timeUnit);
                }
                scheduledRunnable.setFuture(schedule);
                return scheduledRunnable;
            } catch (RejectedExecutionException e) {
                dispose();
                k.a.v.a.q(e);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // k.a.q.b
        public void dispose() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.dispose();
        }

        @Override // k.a.q.b
        public boolean isDisposed() {
            return this.c;
        }
    }

    static {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(0);
        c = newScheduledThreadPool;
        newScheduledThreadPool.shutdown();
        b = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public f() {
        this(b);
    }

    public static ScheduledExecutorService d(ThreadFactory threadFactory) {
        return e.a(threadFactory);
    }

    @Override // k.a.m
    public m.b a() {
        return new a(this.a.get());
    }

    @Override // k.a.m
    public k.a.q.b c(Runnable runnable, long j2, TimeUnit timeUnit) {
        Future schedule;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(k.a.v.a.s(runnable));
        try {
            if (j2 <= 0) {
                schedule = this.a.get().submit((Callable) scheduledDirectTask);
            } else {
                schedule = this.a.get().schedule((Callable) scheduledDirectTask, j2, timeUnit);
            }
            scheduledDirectTask.setFuture(schedule);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            k.a.v.a.q(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    public f(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.a = atomicReference;
        atomicReference.lazySet(d(threadFactory));
    }
}
