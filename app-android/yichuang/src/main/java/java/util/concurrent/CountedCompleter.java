package java.util.concurrent;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ForkJoinPool;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class CountedCompleter<T> extends ForkJoinTask<T> {
    private static final VarHandle PENDING;
    private static final long serialVersionUID = 5232453752276485070L;
    final CountedCompleter<?> completer;
    volatile int pending;

    public abstract void compute();

    /* JADX INFO: Access modifiers changed from: protected */
    public CountedCompleter(CountedCompleter<?> completer, int initialPendingCount) {
        this.completer = completer;
        this.pending = initialPendingCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CountedCompleter(CountedCompleter<?> completer) {
        this.completer = completer;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CountedCompleter() {
        this.completer = null;
    }

    public void onCompletion(CountedCompleter<?> caller) {
    }

    public boolean onExceptionalCompletion(Throwable ex, CountedCompleter<?> caller) {
        return true;
    }

    public final CountedCompleter<?> getCompleter() {
        return this.completer;
    }

    public final int getPendingCount() {
        return this.pending;
    }

    public final void setPendingCount(int count) {
        this.pending = count;
    }

    public final void addToPendingCount(int delta) {
        (void) PENDING.getAndAdd(this, delta);
    }

    public final boolean compareAndSetPendingCount(int expected, int count) {
        return (boolean) PENDING.compareAndSet(this, expected, count);
    }

    final boolean weakCompareAndSetPendingCount(int expected, int count) {
        return (boolean) PENDING.weakCompareAndSet(this, expected, count);
    }

    public final int decrementPendingCountUnlessZero() {
        int c;
        do {
            c = this.pending;
            if (c == 0) {
                break;
            }
        } while (!weakCompareAndSetPendingCount(c, c - 1));
        return c;
    }

    public final CountedCompleter<?> getRoot() {
        CountedCompleter countedCompleter = this;
        while (true) {
            CountedCompleter p = countedCompleter.completer;
            if (p != null) {
                countedCompleter = p;
            } else {
                return countedCompleter;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void tryComplete() {
        CountedCompleter countedCompleter = this;
        CountedCompleter s = countedCompleter;
        while (true) {
            int c = countedCompleter.pending;
            if (c == 0) {
                countedCompleter.onCompletion(s);
                s = countedCompleter;
                CountedCompleter countedCompleter2 = countedCompleter.completer;
                countedCompleter = countedCompleter2;
                if (countedCompleter2 == null) {
                    s.quietlyComplete();
                    return;
                }
            } else if (countedCompleter.weakCompareAndSetPendingCount(c, c - 1)) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void propagateCompletion() {
        CountedCompleter countedCompleter = this;
        while (true) {
            int c = countedCompleter.pending;
            if (c == 0) {
                CountedCompleter countedCompleter2 = countedCompleter;
                CountedCompleter countedCompleter3 = countedCompleter.completer;
                countedCompleter = countedCompleter3;
                if (countedCompleter3 == null) {
                    countedCompleter2.quietlyComplete();
                    return;
                }
            } else if (countedCompleter.weakCompareAndSetPendingCount(c, c - 1)) {
                return;
            }
        }
    }

    @Override // java.util.concurrent.ForkJoinTask
    public void complete(T rawResult) {
        setRawResult(rawResult);
        onCompletion(this);
        quietlyComplete();
        CountedCompleter<?> p = this.completer;
        if (p != null) {
            p.tryComplete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CountedCompleter<?> firstComplete() {
        int c;
        do {
            c = this.pending;
            if (c == 0) {
                return this;
            }
        } while (!weakCompareAndSetPendingCount(c, c - 1));
        return null;
    }

    public final CountedCompleter<?> nextComplete() {
        CountedCompleter<?> p = this.completer;
        if (p != null) {
            return p.firstComplete();
        }
        quietlyComplete();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void quietlyCompleteRoot() {
        CountedCompleter countedCompleter = this;
        while (true) {
            CountedCompleter countedCompleter2 = countedCompleter.completer;
            if (countedCompleter2 == null) {
                countedCompleter.quietlyComplete();
                return;
            }
            countedCompleter = countedCompleter2;
        }
    }

    public final void helpComplete(int maxTasks) {
        ForkJoinPool.WorkQueue q;
        Thread t = Thread.currentThread();
        boolean owned = t instanceof ForkJoinWorkerThread;
        if (owned) {
            q = ((ForkJoinWorkerThread) t).workQueue;
        } else {
            q = ForkJoinPool.commonQueue();
        }
        if (q != null && maxTasks > 0) {
            q.helpComplete(this, owned, maxTasks);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.ForkJoinTask
    final int trySetException(Throwable ex) {
        CountedCompleter countedCompleter = this;
        CountedCompleter p = countedCompleter;
        while (isExceptionalStatus(countedCompleter.trySetThrown(ex)) && countedCompleter.onExceptionalCompletion(ex, p)) {
            p = countedCompleter;
            CountedCompleter countedCompleter2 = countedCompleter.completer;
            countedCompleter = countedCompleter2;
            if (countedCompleter2 == null || countedCompleter.status < 0) {
                break;
            }
        }
        return this.status;
    }

    @Override // java.util.concurrent.ForkJoinTask
    protected final boolean exec() {
        compute();
        return false;
    }

    @Override // java.util.concurrent.ForkJoinTask
    public T getRawResult() {
        return null;
    }

    @Override // java.util.concurrent.ForkJoinTask
    protected void setRawResult(T t) {
    }

    static {
        try {
            MethodHandles.Lookup l = MethodHandles.lookup();
            PENDING = l.findVarHandle(CountedCompleter.class, "pending", Integer.TYPE);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
