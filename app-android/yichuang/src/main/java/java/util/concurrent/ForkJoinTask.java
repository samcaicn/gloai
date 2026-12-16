package java.util.concurrent;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.Thread;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Constructor;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.locks.LockSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class ForkJoinTask<V> implements Future<V>, Serializable {
    private static final int ABNORMAL = 65536;
    private static final VarHandle AUX;
    private static final int DONE = Integer.MIN_VALUE;
    private static final int SMASK = 65535;
    private static final VarHandle STATUS;
    private static final int THROWN = 131072;
    private static final int UNCOMPENSATE = 65536;
    private static final long serialVersionUID = -7721805057305804111L;
    private volatile transient Aux aux;
    volatile int status;

    protected abstract boolean exec();

    public abstract V getRawResult();

    protected abstract void setRawResult(V v);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Aux {
        private static final VarHandle NEXT;
        final Throwable ex;
        Aux next;
        final Thread thread;

        Aux(Thread thread, Throwable ex) {
            this.thread = thread;
            this.ex = ex;
        }

        final boolean casNext(Aux c, Aux v) {
            return (boolean) NEXT.compareAndSet(this, c, v);
        }

        static {
            try {
                NEXT = MethodHandles.lookup().findVarHandle(Aux.class, "next", Aux.class);
            } catch (ReflectiveOperationException e) {
                throw new ExceptionInInitializerError(e);
            }
        }
    }

    private int getAndBitwiseOrStatus(int v) {
        return (int) STATUS.getAndBitwiseOr(this, v);
    }

    private boolean casStatus(int c, int v) {
        return (boolean) STATUS.compareAndSet(this, c, v);
    }

    private boolean casAux(Aux c, Aux v) {
        return (boolean) AUX.compareAndSet(this, c, v);
    }

    private void signalWaiters() {
        Aux a;
        do {
            Aux aux = this.aux;
            a = aux;
            if (aux == null || a.ex != null) {
                return;
            }
        } while (!casAux(a, null));
        while (a != null) {
            Thread t = a.thread;
            if (t != Thread.currentThread() && t != null) {
                LockSupport.unpark(t);
            }
            a = a.next;
        }
    }

    private int setDone() {
        int s = Integer.MIN_VALUE | getAndBitwiseOrStatus(Integer.MIN_VALUE);
        signalWaiters();
        return s;
    }

    private int trySetCancelled() {
        int s;
        while (true) {
            int i = this.status;
            s = i;
            if (i < 0) {
                break;
            }
            int s2 = (-2147418112) | s;
            if (casStatus(s, s2)) {
                s = s2;
                break;
            }
        }
        signalWaiters();
        return s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int trySetThrown(Throwable ex) {
        int s;
        Aux a;
        Aux h = new Aux(Thread.currentThread(), ex);
        Aux p = null;
        boolean installed = false;
        while (true) {
            int i = this.status;
            s = i;
            if (i < 0) {
                break;
            }
            if (!installed && ((a = this.aux) == null || a.ex == null)) {
                boolean casAux = casAux(a, h);
                installed = casAux;
                if (casAux) {
                    p = a;
                }
            }
            if (installed) {
                int s2 = (-2147287040) | s;
                if (casStatus(s, s2)) {
                    s = s2;
                    break;
                }
            }
        }
        while (p != null) {
            LockSupport.unpark(p.thread);
            p = p.next;
        }
        return s;
    }

    int trySetException(Throwable ex) {
        return trySetThrown(ex);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isExceptionalStatus(int s) {
        return (131072 & s) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int doExec() {
        boolean completed;
        int i = this.status;
        int s = i;
        if (i >= 0) {
            try {
                completed = exec();
            } catch (Throwable rex) {
                s = trySetException(rex);
                completed = false;
            }
            if (completed) {
                return setDone();
            }
            return s;
        }
        return s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x017c, code lost:
    
        if (r0 == null) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0186, code lost:
    
        if (casAux(r2, r13) == false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x017e, code lost:
    
        r0.casNext(r0, r13);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int awaitDone(java.util.concurrent.ForkJoinPool r27, boolean r28, boolean r29, boolean r30, long r31) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ForkJoinTask.awaitDone(java.util.concurrent.ForkJoinPool, boolean, boolean, boolean, long):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void cancelIgnoringExceptions(Future<?> t) {
        if (t != null) {
            try {
                t.cancel(true);
            } catch (Throwable th) {
            }
        }
    }

    private Throwable getThrowableException() {
        Aux a = this.aux;
        if (a == null) {
            return null;
        }
        Throwable ex = a.ex;
        if (ex != null && a.thread != Thread.currentThread()) {
            Constructor<?> noArgCtor = null;
            Constructor<?> oneArgCtor = null;
            try {
                Constructor<?>[] constructors = ex.getClass().getConstructors();
                int length = constructors.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Constructor<?> c = constructors[i];
                    Class<?>[] ps = c.getParameterTypes();
                    if (ps.length == 0) {
                        noArgCtor = c;
                    } else if (ps.length == 1 && ps[0] == Throwable.class) {
                        oneArgCtor = c;
                        break;
                    }
                    i++;
                }
                if (oneArgCtor != null) {
                    return (Throwable) oneArgCtor.newInstance(ex);
                }
                if (noArgCtor == null) {
                    return ex;
                }
                Throwable rx = (Throwable) noArgCtor.newInstance(new Object[0]);
                rx.initCause(ex);
                return rx;
            } catch (Exception e) {
            }
        }
        return ex;
    }

    private Throwable getException(int s) {
        Throwable ex;
        if ((65536 & s) != 0) {
            return ((131072 & s) == 0 || (ex = getThrowableException()) == null) ? new CancellationException() : ex;
        }
        return null;
    }

    private void reportException(int s) {
        uncheckedThrow((131072 & s) != 0 ? getThrowableException() : null);
    }

    private void reportExecutionException(int s) {
        Throwable ex = null;
        if (s == 65536) {
            ex = new InterruptedException();
        } else if (s >= 0) {
            ex = new TimeoutException();
        } else if ((131072 & s) != 0) {
            Throwable throwableException = getThrowableException();
            ex = throwableException;
            if (throwableException != null) {
                ex = new ExecutionException(ex);
            }
        }
        uncheckedThrow(ex);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void rethrow(Throwable ex) {
        uncheckedThrow(ex);
    }

    static <T extends Throwable> void uncheckedThrow(Throwable t) throws Throwable {
        if (t == null) {
            throw new CancellationException();
        }
    }

    public final ForkJoinTask<V> fork() {
        Thread t = Thread.currentThread();
        if (t instanceof ForkJoinWorkerThread) {
            ForkJoinWorkerThread w = (ForkJoinWorkerThread) t;
            w.workQueue.push(this, w.pool);
        } else {
            ForkJoinPool.common.externalPush(this);
        }
        return this;
    }

    public final V join() {
        int i = this.status;
        int s = i;
        if (i >= 0) {
            s = awaitDone(null, false, false, false, 0L);
        }
        if ((65536 & s) != 0) {
            reportException(s);
        }
        return getRawResult();
    }

    public final V invoke() {
        int doExec = doExec();
        int s = doExec;
        if (doExec >= 0) {
            s = awaitDone(null, true, false, false, 0L);
        }
        if ((65536 & s) != 0) {
            reportException(s);
        }
        return getRawResult();
    }

    public static void invokeAll(ForkJoinTask<?> t1, ForkJoinTask<?> t2) {
        if (t1 == null || t2 == null) {
            throw new NullPointerException();
        }
        t2.fork();
        int doExec = t1.doExec();
        int s1 = doExec;
        if (doExec >= 0) {
            s1 = t1.awaitDone(null, true, false, false, 0L);
        }
        if ((s1 & 65536) != 0) {
            cancelIgnoringExceptions(t2);
            t1.reportException(s1);
        } else {
            int s2 = t2.awaitDone(null, false, false, false, 0L);
            if ((65536 & s2) != 0) {
                t2.reportException(s2);
            }
        }
    }

    public static void invokeAll(ForkJoinTask<?>... tasks) {
        Throwable ex = null;
        int last = tasks.length - 1;
        int i = last;
        while (true) {
            if (i < 0) {
                break;
            }
            ForkJoinTask<?> t = tasks[i];
            if (t == null) {
                ex = new NullPointerException();
                break;
            }
            if (i == 0) {
                int doExec = t.doExec();
                int s = doExec;
                if (doExec >= 0) {
                    s = t.awaitDone(null, true, false, false, 0L);
                }
                if ((s & 65536) != 0) {
                    ex = t.getException(s);
                }
            } else {
                t.fork();
                i--;
            }
        }
        if (ex == null) {
            for (int i2 = 1; i2 <= last; i2++) {
                ForkJoinTask<?> t2 = tasks[i2];
                if (t2 != null) {
                    int i3 = t2.status;
                    int s2 = i3;
                    if (i3 >= 0) {
                        s2 = t2.awaitDone(null, false, false, false, 0L);
                    }
                    if ((s2 & 65536) != 0) {
                        Throwable exception = t2.getException(s2);
                        ex = exception;
                        if (exception != null) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (ex != null) {
            for (int i4 = 1; i4 <= last; i4++) {
                cancelIgnoringExceptions(tasks[i4]);
            }
            rethrow(ex);
        }
    }

    public static <T extends ForkJoinTask<?>> Collection<T> invokeAll(Collection<T> tasks) {
        if (!(tasks instanceof RandomAccess) || !(tasks instanceof List)) {
            invokeAll((ForkJoinTask<?>[]) tasks.toArray(new ForkJoinTask[0]));
            return tasks;
        }
        List<? extends ForkJoinTask<?>> ts = (List) tasks;
        Throwable ex = null;
        int last = ts.size() - 1;
        int i = last;
        while (true) {
            if (i < 0) {
                break;
            }
            ForkJoinTask<?> t = ts.get(i);
            if (t == null) {
                ex = new NullPointerException();
                break;
            }
            if (i == 0) {
                int doExec = t.doExec();
                int s = doExec;
                if (doExec >= 0) {
                    s = t.awaitDone(null, true, false, false, 0L);
                }
                if ((s & 65536) != 0) {
                    ex = t.getException(s);
                }
            } else {
                t.fork();
                i--;
            }
        }
        if (ex == null) {
            for (int i2 = 1; i2 <= last; i2++) {
                ForkJoinTask<?> t2 = ts.get(i2);
                if (t2 != null) {
                    int i3 = t2.status;
                    int s2 = i3;
                    if (i3 >= 0) {
                        s2 = t2.awaitDone(null, false, false, false, 0L);
                    }
                    if ((s2 & 65536) != 0) {
                        Throwable exception = t2.getException(s2);
                        ex = exception;
                        if (exception != null) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (ex != null) {
            for (int i4 = 1; i4 <= last; i4++) {
                cancelIgnoringExceptions((Future) ts.get(i4));
            }
            rethrow(ex);
        }
        return tasks;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        return (trySetCancelled() & 196608) == 65536;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.status < 0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return (this.status & 196608) == 65536;
    }

    public final boolean isCompletedAbnormally() {
        return (this.status & 65536) != 0;
    }

    public final boolean isCompletedNormally() {
        return (this.status & (-2147418112)) == Integer.MIN_VALUE;
    }

    public final Throwable getException() {
        return getException(this.status);
    }

    public void completeExceptionally(Throwable ex) {
        Throwable th;
        if ((ex instanceof RuntimeException) || (ex instanceof Error)) {
            th = ex;
        } else {
            th = new RuntimeException(ex);
        }
        trySetException(th);
    }

    public void complete(V value) {
        try {
            setRawResult(value);
            setDone();
        } catch (Throwable rex) {
            trySetException(rex);
        }
    }

    public final void quietlyComplete() {
        setDone();
    }

    @Override // java.util.concurrent.Future
    public final V get() throws InterruptedException, ExecutionException {
        int s = awaitDone(null, false, true, false, 0L);
        if ((65536 & s) != 0) {
            reportExecutionException(s);
        }
        return getRawResult();
    }

    @Override // java.util.concurrent.Future
    public final V get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        long nanos = unit.toNanos(timeout);
        int s = awaitDone(null, false, true, true, nanos);
        if (s >= 0 || (65536 & s) != 0) {
            reportExecutionException(s);
        }
        return getRawResult();
    }

    public final void quietlyJoin() {
        if (this.status >= 0) {
            awaitDone(null, false, false, false, 0L);
        }
    }

    public final void quietlyInvoke() {
        if (doExec() >= 0) {
            awaitDone(null, true, false, false, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void awaitPoolInvoke(ForkJoinPool pool) {
        awaitDone(pool, false, false, false, 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void awaitPoolInvoke(ForkJoinPool pool, long nanos) {
        awaitDone(pool, false, true, true, nanos);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final V joinForPoolInvoke(ForkJoinPool pool) {
        int s = awaitDone(pool, false, false, false, 0L);
        if ((65536 & s) != 0) {
            reportException(s);
        }
        return getRawResult();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final V getForPoolInvoke(ForkJoinPool pool) throws InterruptedException, ExecutionException {
        int s = awaitDone(pool, false, true, false, 0L);
        if ((65536 & s) != 0) {
            reportExecutionException(s);
        }
        return getRawResult();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final V getForPoolInvoke(ForkJoinPool pool, long nanos) throws InterruptedException, ExecutionException, TimeoutException {
        int s = awaitDone(pool, false, true, true, nanos);
        if (s >= 0 || (65536 & s) != 0) {
            reportExecutionException(s);
        }
        return getRawResult();
    }

    public static void helpQuiesce() {
        ForkJoinWorkerThread w;
        ForkJoinPool p;
        Thread t = Thread.currentThread();
        if ((t instanceof ForkJoinWorkerThread) && (p = (w = (ForkJoinWorkerThread) t).pool) != null) {
            p.helpQuiescePool(w.workQueue, Long.MAX_VALUE, false);
        } else {
            ForkJoinPool.common.externalHelpQuiescePool(Long.MAX_VALUE, false);
        }
    }

    public void reinitialize() {
        this.aux = null;
        this.status = 0;
    }

    public static ForkJoinPool getPool() {
        Thread t = Thread.currentThread();
        if (t instanceof ForkJoinWorkerThread) {
            return ((ForkJoinWorkerThread) t).pool;
        }
        return null;
    }

    public static boolean inForkJoinPool() {
        return Thread.currentThread() instanceof ForkJoinWorkerThread;
    }

    public boolean tryUnfork() {
        Thread t = Thread.currentThread();
        if (t instanceof ForkJoinWorkerThread) {
            ForkJoinPool.WorkQueue q = ((ForkJoinWorkerThread) t).workQueue;
            return q != null && q.tryUnpush(this);
        }
        ForkJoinPool.WorkQueue q2 = ForkJoinPool.commonQueue();
        return q2 != null && q2.externalTryUnpush(this);
    }

    public static int getQueuedTaskCount() {
        ForkJoinPool.WorkQueue q;
        Thread t = Thread.currentThread();
        if (t instanceof ForkJoinWorkerThread) {
            q = ((ForkJoinWorkerThread) t).workQueue;
        } else {
            q = ForkJoinPool.commonQueue();
        }
        if (q == null) {
            return 0;
        }
        return q.queueSize();
    }

    public static int getSurplusQueuedTaskCount() {
        return ForkJoinPool.getSurplusQueuedTaskCount();
    }

    protected static ForkJoinTask<?> peekNextLocalTask() {
        ForkJoinPool.WorkQueue q;
        Thread t = Thread.currentThread();
        if (t instanceof ForkJoinWorkerThread) {
            q = ((ForkJoinWorkerThread) t).workQueue;
        } else {
            q = ForkJoinPool.commonQueue();
        }
        if (q == null) {
            return null;
        }
        return q.peek();
    }

    protected static ForkJoinTask<?> pollNextLocalTask() {
        Thread t = Thread.currentThread();
        if (t instanceof ForkJoinWorkerThread) {
            return ((ForkJoinWorkerThread) t).workQueue.nextLocalTask();
        }
        return null;
    }

    protected static ForkJoinTask<?> pollTask() {
        Thread t = Thread.currentThread();
        if (t instanceof ForkJoinWorkerThread) {
            ForkJoinWorkerThread w = (ForkJoinWorkerThread) t;
            return w.pool.nextTaskFor(w.workQueue);
        }
        return null;
    }

    protected static ForkJoinTask<?> pollSubmission() {
        Thread t = Thread.currentThread();
        if (t instanceof ForkJoinWorkerThread) {
            return ((ForkJoinWorkerThread) t).pool.pollSubmission();
        }
        return null;
    }

    public final short getForkJoinTaskTag() {
        return (short) this.status;
    }

    public final short setForkJoinTaskTag(short newValue) {
        int s;
        do {
            s = this.status;
        } while (!casStatus(s, ((-65536) & s) | (SMASK & newValue)));
        return (short) s;
    }

    public final boolean compareAndSetForkJoinTaskTag(short expect, short update) {
        int s;
        do {
            s = this.status;
            if (((short) s) != expect) {
                return false;
            }
        } while (!casStatus(s, ((-65536) & s) | (SMASK & update)));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class AdaptedRunnable<T> extends ForkJoinTask<T> implements RunnableFuture<T> {
        private static final long serialVersionUID = 5232453952276885070L;
        T result;
        final Runnable runnable;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AdaptedRunnable(Runnable runnable, T result) {
            if (runnable == null) {
                throw new NullPointerException();
            }
            this.runnable = runnable;
            this.result = result;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final T getRawResult() {
            return this.result;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final void setRawResult(T v) {
            this.result = v;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final boolean exec() {
            this.runnable.run();
            return true;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public final void run() {
            invoke();
        }

        public String toString() {
            return super.toString() + "[Wrapped task = " + ((Object) this.runnable) + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class AdaptedRunnableAction extends ForkJoinTask<Void> implements RunnableFuture<Void> {
        private static final long serialVersionUID = 5232453952276885070L;
        final Runnable runnable;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AdaptedRunnableAction(Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException();
            }
            this.runnable = runnable;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final Void getRawResult() {
            return null;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final void setRawResult(Void v) {
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final boolean exec() {
            this.runnable.run();
            return true;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public final void run() {
            invoke();
        }

        public String toString() {
            return super.toString() + "[Wrapped task = " + ((Object) this.runnable) + "]";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class RunnableExecuteAction extends ForkJoinTask<Void> {
        private static final long serialVersionUID = 5232453952276885070L;
        final Runnable runnable;

        /* JADX INFO: Access modifiers changed from: package-private */
        public RunnableExecuteAction(Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException();
            }
            this.runnable = runnable;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final Void getRawResult() {
            return null;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final void setRawResult(Void v) {
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final boolean exec() {
            this.runnable.run();
            return true;
        }

        @Override // java.util.concurrent.ForkJoinTask
        int trySetException(Throwable ex) {
            Thread t;
            Thread.UncaughtExceptionHandler h;
            int s = trySetThrown(ex);
            if (isExceptionalStatus(s) && (h = (t = Thread.currentThread()).getUncaughtExceptionHandler()) != null) {
                try {
                    h.uncaughtException(t, ex);
                } catch (Throwable th) {
                }
            }
            return s;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class AdaptedCallable<T> extends ForkJoinTask<T> implements RunnableFuture<T> {
        private static final long serialVersionUID = 2838392045355241008L;
        final Callable<? extends T> callable;
        T result;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AdaptedCallable(Callable<? extends T> callable) {
            if (callable == null) {
                throw new NullPointerException();
            }
            this.callable = callable;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final T getRawResult() {
            return this.result;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final void setRawResult(T v) {
            this.result = v;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final boolean exec() {
            try {
                this.result = this.callable.call();
                return true;
            } catch (RuntimeException rex) {
                throw rex;
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public final void run() {
            invoke();
        }

        public String toString() {
            return super.toString() + "[Wrapped task = " + ((Object) this.callable) + "]";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class AdaptedInterruptibleCallable<T> extends ForkJoinTask<T> implements RunnableFuture<T> {
        private static final long serialVersionUID = 2838392045355241008L;
        final Callable<? extends T> callable;
        T result;
        volatile transient Thread runner;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AdaptedInterruptibleCallable(Callable<? extends T> callable) {
            if (callable == null) {
                throw new NullPointerException();
            }
            this.callable = callable;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final T getRawResult() {
            return this.result;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final void setRawResult(T v) {
            this.result = v;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final boolean exec() {
            Thread.interrupted();
            this.runner = Thread.currentThread();
            try {
                try {
                    try {
                        if (!isDone()) {
                            this.result = this.callable.call();
                        }
                        this.runner = null;
                        Thread.interrupted();
                        return true;
                    } catch (RuntimeException rex) {
                        throw rex;
                    }
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            } catch (Throwable th) {
                this.runner = null;
                Thread.interrupted();
                throw th;
            }
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public final void run() {
            invoke();
        }

        @Override // java.util.concurrent.ForkJoinTask, java.util.concurrent.Future
        public final boolean cancel(boolean mayInterruptIfRunning) {
            Thread t;
            boolean stat = super.cancel(false);
            if (mayInterruptIfRunning && (t = this.runner) != null) {
                try {
                    t.interrupt();
                } catch (Throwable th) {
                }
            }
            return stat;
        }

        public String toString() {
            return super.toString() + "[Wrapped task = " + ((Object) this.callable) + "]";
        }
    }

    public static ForkJoinTask<?> adapt(Runnable runnable) {
        return new AdaptedRunnableAction(runnable);
    }

    public static <T> ForkJoinTask<T> adapt(Runnable runnable, T result) {
        return new AdaptedRunnable(runnable, result);
    }

    public static <T> ForkJoinTask<T> adapt(Callable<? extends T> callable) {
        return new AdaptedCallable(callable);
    }

    private static <T> ForkJoinTask<T> adaptInterruptible(Callable<? extends T> callable) {
        return new AdaptedInterruptibleCallable(callable);
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        Aux a = this.aux;
        s.writeObject(a == null ? null : a.ex);
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        Object ex = s.readObject();
        if (ex != null) {
            trySetThrown((Throwable) ex);
        }
    }

    static {
        try {
            MethodHandles.Lookup l = MethodHandles.lookup();
            STATUS = l.findVarHandle(ForkJoinTask.class, "status", Integer.TYPE);
            AUX = l.findVarHandle(ForkJoinTask.class, "aux", Aux.class);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
