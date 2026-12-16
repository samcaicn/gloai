package io.reactivex.internal.schedulers;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class InstantPeriodicTask implements Disposable, Callable<Void> {
    static final FutureTask<Void> CANCELLED = new FutureTask<>(Functions.EMPTY_RUNNABLE, null);
    final ExecutorService executor;
    final AtomicReference<Future<?>> first;
    final AtomicReference<Future<?>> rest;
    Thread runner;
    final Runnable task;

    /* JADX INFO: Access modifiers changed from: package-private */
    public InstantPeriodicTask(Runnable runnable, ExecutorService executorService) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, "com.byted.broadcast.lite");
        this.task = runnable2;
        this.first = new AtomicReference<>();
        this.rest = new AtomicReference<>();
        this.executor = executorService2;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        this.runner = Thread.currentThread();
        try {
            this.task.run();
            setRest(this.executor.submit(this));
            this.runner = null;
        } catch (Throwable th) {
            this.runner = null;
            RxJavaPlugins.onError(th);
        }
        return null;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        AtomicReference<Future<?>> atomicReference = this.first;
        FutureTask<Void> futureTask = CANCELLED;
        Future<?> future = (Future) ZeusTransformUtils.preCheckCast(atomicReference.getAndSet(futureTask), Future.class, "com.byted.broadcast.lite");
        if (future != null && future != futureTask) {
            future.cancel(this.runner != Thread.currentThread());
        }
        Future<?> future2 = (Future) ZeusTransformUtils.preCheckCast(this.rest.getAndSet(futureTask), Future.class, "com.byted.broadcast.lite");
        if (future2 == null || future2 == futureTask) {
            return;
        }
        future2.cancel(this.runner != Thread.currentThread());
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.first.get() == CANCELLED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setFirst(Future<?> future) {
        Future<?> future2;
        Future<?> future3 = (Future) ZeusTransformUtils.wrapperContextForParams(future, Future.class, "com.byted.broadcast.lite");
        do {
            future2 = (Future) ZeusTransformUtils.preCheckCast(this.first.get(), Future.class, "com.byted.broadcast.lite");
            if (future2 == CANCELLED) {
                future3.cancel(this.runner != Thread.currentThread());
                return;
            }
        } while (!this.first.compareAndSet(future2, future3));
    }

    void setRest(Future<?> future) {
        Future<?> future2;
        Future<?> future3 = (Future) ZeusTransformUtils.wrapperContextForParams(future, Future.class, "com.byted.broadcast.lite");
        do {
            future2 = (Future) ZeusTransformUtils.preCheckCast(this.rest.get(), Future.class, "com.byted.broadcast.lite");
            if (future2 == CANCELLED) {
                future3.cancel(this.runner != Thread.currentThread());
                return;
            }
        } while (!this.rest.compareAndSet(future2, future3));
    }
}
