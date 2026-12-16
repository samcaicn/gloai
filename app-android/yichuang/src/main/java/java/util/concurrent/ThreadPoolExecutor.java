package java.util.concurrent;

import dalvik.annotation.optimization.ReachabilitySensitive;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ThreadPoolExecutor extends AbstractExecutorService {
    private static final int COUNT_BITS = 29;
    private static final int COUNT_MASK = 536870911;
    private static final boolean ONLY_ONE = true;
    private static final int RUNNING = -536870912;
    private static final int SHUTDOWN = 0;
    private static final int STOP = 536870912;
    private static final int TERMINATED = 1610612736;
    private static final int TIDYING = 1073741824;
    private static final RejectedExecutionHandler defaultHandler = new AbortPolicy();
    private static final RuntimePermission shutdownPerm = new RuntimePermission("modifyThread");
    private volatile boolean allowCoreThreadTimeOut;
    private long completedTaskCount;
    private volatile int corePoolSize;

    @ReachabilitySensitive
    private final AtomicInteger ctl;
    private volatile RejectedExecutionHandler handler;
    private volatile long keepAliveTime;
    private int largestPoolSize;
    private final ReentrantLock mainLock;
    private volatile int maximumPoolSize;
    private final Condition termination;
    private volatile ThreadFactory threadFactory;
    private final BlockingQueue<Runnable> workQueue;

    @ReachabilitySensitive
    private final HashSet<Worker> workers;

    private static int runStateOf(int c) {
        return RUNNING & c;
    }

    private static int workerCountOf(int c) {
        return COUNT_MASK & c;
    }

    private static int ctlOf(int rs, int wc) {
        return rs | wc;
    }

    private static boolean runStateLessThan(int c, int s) {
        if (c < s) {
            return ONLY_ONE;
        }
        return false;
    }

    private static boolean runStateAtLeast(int c, int s) {
        if (c >= s) {
            return ONLY_ONE;
        }
        return false;
    }

    private static boolean isRunning(int c) {
        if (c < 0) {
            return ONLY_ONE;
        }
        return false;
    }

    private boolean compareAndIncrementWorkerCount(int expect) {
        return this.ctl.compareAndSet(expect, expect + 1);
    }

    private boolean compareAndDecrementWorkerCount(int expect) {
        return this.ctl.compareAndSet(expect, expect - 1);
    }

    private void decrementWorkerCount() {
        this.ctl.addAndGet(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public final class Worker extends AbstractQueuedSynchronizer implements Runnable {
        private static final long serialVersionUID = 6138294804551838833L;
        volatile long completedTasks;
        Runnable firstTask;
        final Thread thread;

        Worker(Runnable firstTask) {
            setState(-1);
            this.firstTask = firstTask;
            this.thread = ThreadPoolExecutor.this.getThreadFactory().newThread(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            ThreadPoolExecutor.this.runWorker(this);
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        protected boolean isHeldExclusively() {
            if (getState() != 0) {
                return ThreadPoolExecutor.ONLY_ONE;
            }
            return false;
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        protected boolean tryAcquire(int unused) {
            if (!compareAndSetState(0, 1)) {
                return false;
            }
            setExclusiveOwnerThread(Thread.currentThread());
            return ThreadPoolExecutor.ONLY_ONE;
        }

        @Override // java.util.concurrent.locks.AbstractQueuedSynchronizer
        protected boolean tryRelease(int unused) {
            setExclusiveOwnerThread(null);
            setState(0);
            return ThreadPoolExecutor.ONLY_ONE;
        }

        public void lock() {
            acquire(1);
        }

        public boolean tryLock() {
            return tryAcquire(1);
        }

        public void unlock() {
            release(1);
        }

        public boolean isLocked() {
            return isHeldExclusively();
        }

        void interruptIfStarted() {
            Thread t;
            if (getState() >= 0 && (t = this.thread) != null && !t.isInterrupted()) {
                try {
                    t.interrupt();
                } catch (SecurityException e) {
                }
            }
        }
    }

    private void advanceRunState(int targetState) {
        int c;
        do {
            c = this.ctl.get();
            if (runStateAtLeast(c, targetState)) {
                return;
            }
        } while (!this.ctl.compareAndSet(c, ctlOf(targetState, workerCountOf(c))));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void tryTerminate() {
        while (true) {
            int c = this.ctl.get();
            if (!isRunning(c) && !runStateAtLeast(c, TIDYING)) {
                if (runStateLessThan(c, STOP) && !this.workQueue.isEmpty()) {
                    return;
                }
                if (workerCountOf(c) != 0) {
                    interruptIdleWorkers(ONLY_ONE);
                    return;
                }
                ReentrantLock mainLock = this.mainLock;
                mainLock.lock();
                try {
                    if (this.ctl.compareAndSet(c, ctlOf(TIDYING, 0))) {
                        try {
                            terminated();
                            return;
                        } finally {
                            this.ctl.set(ctlOf(TERMINATED, 0));
                            this.termination.signalAll();
                        }
                    }
                } finally {
                    mainLock.unlock();
                }
            } else {
                return;
            }
        }
    }

    private void checkShutdownAccess() {
        SecurityManager security = System.getSecurityManager();
        if (security != null) {
            security.checkPermission(shutdownPerm);
            Iterator<Worker> it = this.workers.iterator();
            while (it.hasNext()) {
                Worker w = it.next();
                security.checkAccess(w.thread);
            }
        }
    }

    private void interruptWorkers() {
        Iterator<Worker> it = this.workers.iterator();
        while (it.hasNext()) {
            Worker w = it.next();
            w.interruptIfStarted();
        }
    }

    private void interruptIdleWorkers(boolean onlyOne) {
        ReentrantLock mainLock = this.mainLock;
        mainLock.lock();
        try {
            Iterator<Worker> it = this.workers.iterator();
            while (it.hasNext()) {
                Worker w = it.next();
                Thread t = w.thread;
                if (!t.isInterrupted() && w.tryLock()) {
                    try {
                        t.interrupt();
                    } catch (SecurityException e) {
                    } catch (Throwable th) {
                        w.unlock();
                        throw th;
                    }
                    w.unlock();
                }
                if (onlyOne) {
                    break;
                }
            }
        } finally {
            mainLock.unlock();
        }
    }

    private void interruptIdleWorkers() {
        interruptIdleWorkers(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void reject(Runnable command) {
        this.handler.rejectedExecution(command, this);
    }

    void onShutdown() {
    }

    private List<Runnable> drainQueue() {
        BlockingQueue<Runnable> q = this.workQueue;
        ArrayList<Runnable> taskList = new ArrayList<>();
        q.drainTo(taskList);
        if (!q.isEmpty()) {
            for (Runnable r : (Runnable[]) q.toArray(new Runnable[0])) {
                if (q.remove(r)) {
                    taskList.add(r);
                }
            }
        }
        return taskList;
    }

    private boolean addWorker(Runnable firstTask, boolean core) {
        int c = this.ctl.get();
        while (true) {
            if (!runStateAtLeast(c, 0) || (!runStateAtLeast(c, STOP) && firstTask == null && !this.workQueue.isEmpty())) {
                do {
                    if (workerCountOf(c) >= ((core ? this.corePoolSize : this.maximumPoolSize) & COUNT_MASK)) {
                        return false;
                    }
                    if (!compareAndIncrementWorkerCount(c)) {
                        c = this.ctl.get();
                    } else {
                        boolean workerStarted = false;
                        boolean workerAdded = false;
                        Worker w = null;
                        try {
                            w = new Worker(firstTask);
                            Thread t = w.thread;
                            if (t != null) {
                                ReentrantLock mainLock = this.mainLock;
                                mainLock.lock();
                                try {
                                    int c2 = this.ctl.get();
                                    if (isRunning(c2) || (runStateLessThan(c2, STOP) && firstTask == null)) {
                                        if (t.getState() != Thread.State.NEW) {
                                            throw new IllegalThreadStateException();
                                        }
                                        this.workers.add(w);
                                        workerAdded = ONLY_ONE;
                                        int s = this.workers.size();
                                        if (s > this.largestPoolSize) {
                                            this.largestPoolSize = s;
                                        }
                                    }
                                    if (workerAdded) {
                                        t.start();
                                        workerStarted = ONLY_ONE;
                                    }
                                } finally {
                                    mainLock.unlock();
                                }
                            }
                            return workerStarted;
                        } finally {
                            if (0 == 0) {
                                addWorkerFailed(w);
                            }
                        }
                    }
                } while (!runStateAtLeast(c, 0));
            }
        }
        return false;
    }

    private void addWorkerFailed(Worker w) {
        ReentrantLock mainLock = this.mainLock;
        mainLock.lock();
        if (w != null) {
            try {
                this.workers.remove(w);
            } finally {
                mainLock.unlock();
            }
        }
        decrementWorkerCount();
        tryTerminate();
    }

    private void processWorkerExit(Worker w, boolean completedAbruptly) {
        if (completedAbruptly) {
            decrementWorkerCount();
        }
        ReentrantLock mainLock = this.mainLock;
        mainLock.lock();
        try {
            this.completedTaskCount += w.completedTasks;
            this.workers.remove(w);
            mainLock.unlock();
            tryTerminate();
            int c = this.ctl.get();
            if (runStateLessThan(c, STOP)) {
                if (!completedAbruptly) {
                    int min = this.allowCoreThreadTimeOut ? 0 : this.corePoolSize;
                    if (min == 0 && !this.workQueue.isEmpty()) {
                        min = 1;
                    }
                    if (workerCountOf(c) >= min) {
                        return;
                    }
                }
                addWorker(null, false);
            }
        } catch (Throwable th) {
            mainLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0046, code lost:
    
        r4 = r8.workQueue.poll(r8.keepAliveTime, java.util.concurrent.TimeUnit.NANOSECONDS);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        decrementWorkerCount();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Runnable getTask() {
        /*
            r8 = this;
            r0 = 0
        L1:
            java.util.concurrent.atomic.AtomicInteger r1 = r8.ctl
            int r1 = r1.get()
            r2 = 0
            boolean r3 = runStateAtLeast(r1, r2)
            r4 = 0
            if (r3 == 0) goto L23
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            boolean r3 = runStateAtLeast(r1, r3)
            if (r3 != 0) goto L1f
            java.util.concurrent.BlockingQueue<java.lang.Runnable> r3 = r8.workQueue
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L23
        L1f:
            r8.decrementWorkerCount()
            return r4
        L23:
            int r3 = workerCountOf(r1)
            boolean r5 = r8.allowCoreThreadTimeOut
            r6 = 1
            if (r5 != 0) goto L30
            int r5 = r8.corePoolSize
            if (r3 <= r5) goto L31
        L30:
            r2 = r6
        L31:
            int r5 = r8.maximumPoolSize
            if (r3 > r5) goto L39
            if (r2 == 0) goto L44
            if (r0 == 0) goto L44
        L39:
            if (r3 > r6) goto L64
            java.util.concurrent.BlockingQueue<java.lang.Runnable> r5 = r8.workQueue
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L44
            goto L64
        L44:
            if (r2 == 0) goto L53
            java.util.concurrent.BlockingQueue<java.lang.Runnable> r4 = r8.workQueue     // Catch: java.lang.InterruptedException -> L61
            long r5 = r8.keepAliveTime     // Catch: java.lang.InterruptedException -> L61
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch: java.lang.InterruptedException -> L61
            java.lang.Object r4 = r4.poll(r5, r7)     // Catch: java.lang.InterruptedException -> L61
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.InterruptedException -> L61
            goto L5b
        L53:
            java.util.concurrent.BlockingQueue<java.lang.Runnable> r4 = r8.workQueue     // Catch: java.lang.InterruptedException -> L61
            java.lang.Object r4 = r4.take()     // Catch: java.lang.InterruptedException -> L61
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.InterruptedException -> L61
        L5b:
            if (r4 == 0) goto L5f
            return r4
        L5f:
            r0 = 1
            goto L63
        L61:
            r4 = move-exception
            r0 = 0
        L63:
            goto L1
        L64:
            boolean r5 = r8.compareAndDecrementWorkerCount(r1)
            if (r5 == 0) goto L1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ThreadPoolExecutor.getTask():java.lang.Runnable");
    }

    /* JADX WARN: Finally extract failed */
    final void runWorker(Worker w) {
        Thread wt = Thread.currentThread();
        Runnable task = w.firstTask;
        w.firstTask = null;
        w.unlock();
        boolean completedAbruptly = ONLY_ONE;
        while (true) {
            if (task == null) {
                try {
                    Runnable task2 = getTask();
                    task = task2;
                    if (task2 == null) {
                        completedAbruptly = false;
                        return;
                    }
                } finally {
                    processWorkerExit(w, completedAbruptly);
                }
            }
            w.lock();
            if ((runStateAtLeast(this.ctl.get(), STOP) || (Thread.interrupted() && runStateAtLeast(this.ctl.get(), STOP))) && !wt.isInterrupted()) {
                wt.interrupt();
            }
            try {
                beforeExecute(wt, task);
                try {
                    task.run();
                    afterExecute(task, null);
                    task = null;
                    w.completedTasks++;
                    w.unlock();
                } finally {
                }
            } catch (Throwable ex) {
                w.completedTasks++;
                w.unlock();
                throw ex;
            }
        }
    }

    public ThreadPoolExecutor(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue) {
        this(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, Executors.defaultThreadFactory(), defaultHandler);
    }

    public ThreadPoolExecutor(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue, ThreadFactory threadFactory) {
        this(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, threadFactory, defaultHandler);
    }

    public ThreadPoolExecutor(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue, RejectedExecutionHandler handler) {
        this(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, Executors.defaultThreadFactory(), handler);
    }

    public ThreadPoolExecutor(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue, ThreadFactory threadFactory, RejectedExecutionHandler handler) {
        this.ctl = new AtomicInteger(ctlOf(RUNNING, 0));
        this.mainLock = new ReentrantLock();
        this.workers = new HashSet<>();
        this.termination = this.mainLock.newCondition();
        if (corePoolSize < 0 || maximumPoolSize <= 0 || maximumPoolSize < corePoolSize || keepAliveTime < 0) {
            throw new IllegalArgumentException();
        }
        if (workQueue == null || threadFactory == null || handler == null) {
            throw new NullPointerException();
        }
        this.corePoolSize = corePoolSize;
        this.maximumPoolSize = maximumPoolSize;
        this.workQueue = workQueue;
        this.keepAliveTime = unit.toNanos(keepAliveTime);
        this.threadFactory = threadFactory;
        this.handler = handler;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        if (command == null) {
            throw new NullPointerException();
        }
        int c = this.ctl.get();
        if (workerCountOf(c) < this.corePoolSize) {
            if (addWorker(command, ONLY_ONE)) {
                return;
            } else {
                c = this.ctl.get();
            }
        }
        if (isRunning(c) && this.workQueue.offer(command)) {
            int recheck = this.ctl.get();
            if (!isRunning(recheck) && remove(command)) {
                reject(command);
                return;
            } else {
                if (workerCountOf(recheck) == 0) {
                    addWorker(null, false);
                    return;
                }
                return;
            }
        }
        if (!addWorker(command, false)) {
            reject(command);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        ReentrantLock mainLock = this.mainLock;
        mainLock.lock();
        try {
            checkShutdownAccess();
            advanceRunState(0);
            interruptIdleWorkers();
            onShutdown();
            mainLock.unlock();
            tryTerminate();
        } catch (Throwable th) {
            mainLock.unlock();
            throw th;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        ReentrantLock mainLock = this.mainLock;
        mainLock.lock();
        try {
            checkShutdownAccess();
            advanceRunState(STOP);
            interruptWorkers();
            List<Runnable> tasks = drainQueue();
            mainLock.unlock();
            tryTerminate();
            return tasks;
        } catch (Throwable th) {
            mainLock.unlock();
            throw th;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return runStateAtLeast(this.ctl.get(), 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isStopped() {
        return runStateAtLeast(this.ctl.get(), STOP);
    }

    public boolean isTerminating() {
        int c = this.ctl.get();
        if (runStateAtLeast(c, 0) && runStateLessThan(c, TERMINATED)) {
            return ONLY_ONE;
        }
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return runStateAtLeast(this.ctl.get(), TERMINATED);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
        long nanos = unit.toNanos(timeout);
        ReentrantLock mainLock = this.mainLock;
        mainLock.lock();
        while (runStateLessThan(this.ctl.get(), TERMINATED)) {
            try {
                if (nanos > 0) {
                    nanos = this.termination.awaitNanos(nanos);
                } else {
                    mainLock.unlock();
                    return false;
                }
            } catch (Throwable th) {
                mainLock.unlock();
                throw th;
            }
        }
        mainLock.unlock();
        return ONLY_ONE;
    }

    @Deprecated(since = "9")
    protected void finalize() {
    }

    public void setThreadFactory(ThreadFactory threadFactory) {
        if (threadFactory == null) {
            throw new NullPointerException();
        }
        this.threadFactory = threadFactory;
    }

    public ThreadFactory getThreadFactory() {
        return this.threadFactory;
    }

    public void setRejectedExecutionHandler(RejectedExecutionHandler handler) {
        if (handler == null) {
            throw new NullPointerException();
        }
        this.handler = handler;
    }

    public RejectedExecutionHandler getRejectedExecutionHandler() {
        return this.handler;
    }

    public void setCorePoolSize(int corePoolSize) {
        if (corePoolSize < 0) {
            throw new IllegalArgumentException();
        }
        int delta = corePoolSize - this.corePoolSize;
        this.corePoolSize = corePoolSize;
        if (workerCountOf(this.ctl.get()) > corePoolSize) {
            interruptIdleWorkers();
            return;
        }
        if (delta > 0) {
            int k = Math.min(delta, this.workQueue.size());
            while (true) {
                int k2 = k - 1;
                if (k > 0 && addWorker(null, ONLY_ONE) && !this.workQueue.isEmpty()) {
                    k = k2;
                } else {
                    return;
                }
            }
        }
    }

    public int getCorePoolSize() {
        return this.corePoolSize;
    }

    public boolean prestartCoreThread() {
        if (workerCountOf(this.ctl.get()) >= this.corePoolSize || !addWorker(null, ONLY_ONE)) {
            return false;
        }
        return ONLY_ONE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void ensurePrestart() {
        int wc = workerCountOf(this.ctl.get());
        if (wc < this.corePoolSize) {
            addWorker(null, ONLY_ONE);
        } else if (wc == 0) {
            addWorker(null, false);
        }
    }

    public int prestartAllCoreThreads() {
        int n = 0;
        while (addWorker(null, ONLY_ONE)) {
            n++;
        }
        return n;
    }

    public boolean allowsCoreThreadTimeOut() {
        return this.allowCoreThreadTimeOut;
    }

    public void allowCoreThreadTimeOut(boolean value) {
        if (value && this.keepAliveTime <= 0) {
            throw new IllegalArgumentException("Core threads must have nonzero keep alive times");
        }
        if (value != this.allowCoreThreadTimeOut) {
            this.allowCoreThreadTimeOut = value;
            if (value) {
                interruptIdleWorkers();
            }
        }
    }

    public void setMaximumPoolSize(int maximumPoolSize) {
        if (maximumPoolSize <= 0 || maximumPoolSize < this.corePoolSize) {
            throw new IllegalArgumentException();
        }
        this.maximumPoolSize = maximumPoolSize;
        if (workerCountOf(this.ctl.get()) > maximumPoolSize) {
            interruptIdleWorkers();
        }
    }

    public int getMaximumPoolSize() {
        return this.maximumPoolSize;
    }

    public void setKeepAliveTime(long time, TimeUnit unit) {
        if (time < 0) {
            throw new IllegalArgumentException();
        }
        if (time == 0 && allowsCoreThreadTimeOut()) {
            throw new IllegalArgumentException("Core threads must have nonzero keep alive times");
        }
        long keepAliveTime = unit.toNanos(time);
        long delta = keepAliveTime - this.keepAliveTime;
        this.keepAliveTime = keepAliveTime;
        if (delta < 0) {
            interruptIdleWorkers();
        }
    }

    public long getKeepAliveTime(TimeUnit unit) {
        return unit.convert(this.keepAliveTime, TimeUnit.NANOSECONDS);
    }

    public BlockingQueue<Runnable> getQueue() {
        return this.workQueue;
    }

    public boolean remove(Runnable task) {
        boolean removed = this.workQueue.remove(task);
        tryTerminate();
        return removed;
    }

    public void purge() {
        BlockingQueue<Runnable> q = this.workQueue;
        try {
            Iterator<Runnable> it = q.iterator();
            while (it.hasNext()) {
                Runnable r = it.next();
                if ((r instanceof Future) && ((Future) r).isCancelled()) {
                    it.remove();
                }
            }
        } catch (ConcurrentModificationException e) {
            for (Object r2 : q.toArray()) {
                if ((r2 instanceof Future) && ((Future) r2).isCancelled()) {
                    q.remove(r2);
                }
            }
        }
        tryTerminate();
    }

    public int getPoolSize() {
        ReentrantLock mainLock = this.mainLock;
        mainLock.lock();
        try {
            return runStateAtLeast(this.ctl.get(), TIDYING) ? 0 : this.workers.size();
        } finally {
            mainLock.unlock();
        }
    }

    public int getActiveCount() {
        ReentrantLock mainLock = this.mainLock;
        mainLock.lock();
        int n = 0;
        try {
            Iterator<Worker> it = this.workers.iterator();
            while (it.hasNext()) {
                Worker w = it.next();
                if (w.isLocked()) {
                    n++;
                }
            }
            return n;
        } finally {
            mainLock.unlock();
        }
    }

    public int getLargestPoolSize() {
        ReentrantLock mainLock = this.mainLock;
        mainLock.lock();
        try {
            return this.largestPoolSize;
        } finally {
            mainLock.unlock();
        }
    }

    public long getTaskCount() {
        ReentrantLock mainLock = this.mainLock;
        mainLock.lock();
        try {
            long n = this.completedTaskCount;
            Iterator<Worker> it = this.workers.iterator();
            while (it.hasNext()) {
                Worker w = it.next();
                n += w.completedTasks;
                if (w.isLocked()) {
                    n++;
                }
            }
            return this.workQueue.size() + n;
        } finally {
            mainLock.unlock();
        }
    }

    public long getCompletedTaskCount() {
        ReentrantLock mainLock = this.mainLock;
        mainLock.lock();
        try {
            long n = this.completedTaskCount;
            Iterator<Worker> it = this.workers.iterator();
            while (it.hasNext()) {
                Worker w = it.next();
                n += w.completedTasks;
            }
            return n;
        } finally {
            mainLock.unlock();
        }
    }

    public String toString() {
        String runState;
        ReentrantLock mainLock = this.mainLock;
        mainLock.lock();
        try {
            long ncompleted = this.completedTaskCount;
            int nactive = 0;
            int nworkers = this.workers.size();
            Iterator<Worker> it = this.workers.iterator();
            while (it.hasNext()) {
                Worker w = it.next();
                ncompleted += w.completedTasks;
                if (w.isLocked()) {
                    nactive++;
                }
            }
            mainLock.unlock();
            int c = this.ctl.get();
            if (isRunning(c)) {
                runState = "Running";
            } else {
                runState = runStateAtLeast(c, TERMINATED) ? "Terminated" : "Shutting down";
            }
            return super.toString() + "[" + runState + ", pool size = " + nworkers + ", active threads = " + nactive + ", queued tasks = " + this.workQueue.size() + ", completed tasks = " + ncompleted + "]";
        } catch (Throwable th) {
            mainLock.unlock();
            throw th;
        }
    }

    protected void beforeExecute(Thread t, Runnable r) {
    }

    protected void afterExecute(Runnable r, Throwable t) {
    }

    protected void terminated() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class CallerRunsPolicy implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable r, ThreadPoolExecutor e) {
            if (!e.isShutdown()) {
                r.run();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class AbortPolicy implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable r, ThreadPoolExecutor e) {
            throw new RejectedExecutionException("Task " + r.toString() + " rejected from " + e.toString());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class DiscardPolicy implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable r, ThreadPoolExecutor e) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class DiscardOldestPolicy implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable r, ThreadPoolExecutor e) {
            if (!e.isShutdown()) {
                e.getQueue().poll();
                e.execute(r);
            }
        }
    }
}
