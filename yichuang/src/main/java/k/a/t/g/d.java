package k.a.t.g;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.schedulers.ScheduledDirectTask;
import io.reactivex.internal.schedulers.ScheduledRunnable;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import k.a.m;

/* compiled from: NewThreadWorker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class d extends m.b implements k.a.q.b {
    public final ScheduledExecutorService a;
    public volatile boolean b;

    public d(ThreadFactory threadFactory) {
        this.a = e.a(threadFactory);
    }

    @Override // k.a.m.b
    public k.a.q.b b(Runnable runnable) {
        return c(runnable, 0L, null);
    }

    @Override // k.a.m.b
    public k.a.q.b c(Runnable runnable, long j2, TimeUnit timeUnit) {
        if (this.b) {
            return EmptyDisposable.INSTANCE;
        }
        return d(runnable, j2, timeUnit, null);
    }

    public ScheduledRunnable d(Runnable runnable, long j2, TimeUnit timeUnit, k.a.t.a.a aVar) {
        Future schedule;
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(k.a.v.a.s(runnable), aVar);
        if (aVar != null && !aVar.b(scheduledRunnable)) {
            return scheduledRunnable;
        }
        try {
            if (j2 <= 0) {
                schedule = this.a.submit((Callable) scheduledRunnable);
            } else {
                schedule = this.a.schedule((Callable) scheduledRunnable, j2, timeUnit);
            }
            scheduledRunnable.setFuture(schedule);
        } catch (RejectedExecutionException e) {
            if (aVar != null) {
                aVar.a(scheduledRunnable);
            }
            k.a.v.a.q(e);
        }
        return scheduledRunnable;
    }

    @Override // k.a.q.b
    public void dispose() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdownNow();
    }

    public k.a.q.b e(Runnable runnable, long j2, TimeUnit timeUnit) {
        Future schedule;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(k.a.v.a.s(runnable));
        try {
            if (j2 <= 0) {
                schedule = this.a.submit((Callable) scheduledDirectTask);
            } else {
                schedule = this.a.schedule((Callable) scheduledDirectTask, j2, timeUnit);
            }
            scheduledDirectTask.setFuture(schedule);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            k.a.v.a.q(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    public void f() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.shutdown();
    }

    @Override // k.a.q.b
    public boolean isDisposed() {
        return this.b;
    }
}
