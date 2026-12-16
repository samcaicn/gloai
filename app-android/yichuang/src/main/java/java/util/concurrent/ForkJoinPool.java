package java.util.concurrent;

import java.lang.Thread;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.Permission;
import java.security.Permissions;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ForkJoinTask;
import java.util.concurrent.ForkJoinWorkerThread;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.LockSupport;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ForkJoinPool extends AbstractExecutorService {
    private static final long ADD_WORKER = 140737488355328L;
    private static final int COMMON_MAX_SPARES;
    static final int COMMON_PARALLELISM;
    private static final VarHandle CTL;
    private static final int DEFAULT_COMMON_MAX_SPARES = 256;
    private static final long DEFAULT_KEEPALIVE = 60000;
    static final int FIFO = 65536;
    static final int INITIAL_QUEUE_CAPACITY = 256;
    static final int INNOCUOUS = 262144;
    static final int MAX_CAP = 32767;
    private static final VarHandle MODE;
    private static final VarHandle POOLIDS;
    static final int QUIET = 524288;
    private static final long RC_MASK = -281474976710656L;
    private static final int RC_SHIFT = 48;
    private static final long RC_UNIT = 281474976710656L;
    static final int SHUTDOWN = 16777216;
    static final int SMASK = 65535;
    private static final long SP_MASK = 4294967295L;
    static final int SRC = 131072;
    static final int SS_SEQ = 65536;
    static final int STOP = Integer.MIN_VALUE;
    static final int SWIDTH = 16;
    private static final long TC_MASK = 281470681743360L;
    private static final int TC_SHIFT = 32;
    private static final long TC_UNIT = 4294967296L;
    static final int TERMINATED = 33554432;
    private static final VarHandle THREADIDS;
    private static final long TIMEOUT_SLOP = 20;
    private static final long UC_MASK = -4294967296L;
    static final int UNCOMPENSATE = 65536;
    static final int UNSIGNALLED = Integer.MIN_VALUE;
    static final ForkJoinPool common;
    public static final ForkJoinWorkerThreadFactory defaultForkJoinWorkerThreadFactory;
    static final RuntimePermission modifyThreadPermission;
    private static volatile int poolIds;
    final int bounds;
    volatile long ctl;
    final ForkJoinWorkerThreadFactory factory;
    final long keepAlive;
    volatile int mode;
    WorkQueue[] queues;
    final ReentrantLock registrationLock;
    final Predicate<? super ForkJoinPool> saturate;
    int scanRover;
    volatile long stealCount;
    Condition termination;
    volatile int threadIds;
    final Thread.UncaughtExceptionHandler ueh;
    final String workerNamePrefix;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface ForkJoinWorkerThreadFactory {
        ForkJoinWorkerThread newThread(ForkJoinPool forkJoinPool);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public interface ManagedBlocker {
        boolean block() throws InterruptedException;

        boolean isReleasable();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Runnable runnable, Object obj) {
        return submit(runnable, (Runnable) obj);
    }

    private static void checkPermission() {
        SecurityManager security = System.getSecurityManager();
        if (security != null) {
            security.checkPermission(modifyThreadPermission);
        }
    }

    static AccessControlContext contextWithPermissions(Permission... perms) {
        Permissions permissions = new Permissions();
        for (Permission perm : perms) {
            permissions.add(perm);
        }
        return new AccessControlContext(new ProtectionDomain[]{new ProtectionDomain(null, permissions)});
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class DefaultForkJoinWorkerThreadFactory implements ForkJoinWorkerThreadFactory {
        private static final AccessControlContext ACC = ForkJoinPool.contextWithPermissions(new RuntimePermission("getClassLoader"), new RuntimePermission("setContextClassLoader"));

        DefaultForkJoinWorkerThreadFactory() {
        }

        @Override // java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory
        public final ForkJoinWorkerThread newThread(final ForkJoinPool pool) {
            return (ForkJoinWorkerThread) AccessController.doPrivileged(new PrivilegedAction<ForkJoinWorkerThread>() { // from class: java.util.concurrent.ForkJoinPool.DefaultForkJoinWorkerThreadFactory.1
                @Override // java.security.PrivilegedAction
                public ForkJoinWorkerThread run() {
                    return new ForkJoinWorkerThread(null, pool, true, false);
                }
            }, ACC);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class DefaultCommonPoolForkJoinWorkerThreadFactory implements ForkJoinWorkerThreadFactory {
        private static final AccessControlContext ACC = ForkJoinPool.contextWithPermissions(ForkJoinPool.modifyThreadPermission, new RuntimePermission("enableContextClassLoaderOverride"), new RuntimePermission("modifyThreadGroup"), new RuntimePermission("getClassLoader"), new RuntimePermission("setContextClassLoader"));

        DefaultCommonPoolForkJoinWorkerThreadFactory() {
        }

        @Override // java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory
        public final ForkJoinWorkerThread newThread(final ForkJoinPool pool) {
            return (ForkJoinWorkerThread) AccessController.doPrivileged(new PrivilegedAction<ForkJoinWorkerThread>() { // from class: java.util.concurrent.ForkJoinPool.DefaultCommonPoolForkJoinWorkerThreadFactory.1
                @Override // java.security.PrivilegedAction
                public ForkJoinWorkerThread run() {
                    if (System.getSecurityManager() == null) {
                        return new ForkJoinWorkerThread(null, pool, true, true);
                    }
                    return new ForkJoinWorkerThread.InnocuousForkJoinWorkerThread(pool);
                }
            }, ACC);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class WorkQueue {
        private static final VarHandle BASE;
        private static AccessControlContext INNOCUOUS_ACC;
        private static final VarHandle QA;
        private static final VarHandle SOURCE;
        ForkJoinTask<?>[] array;
        int base;
        int config;
        int nsteals;
        final ForkJoinWorkerThread owner;
        volatile int phase;
        volatile int source;
        int stackPred;
        int top;

        static final ForkJoinTask<?> getSlot(ForkJoinTask<?>[] a, int i) {
            return (ForkJoinTask) QA.getAcquire(a, i);
        }

        static final ForkJoinTask<?> getAndClearSlot(ForkJoinTask<?>[] a, int i) {
            return (ForkJoinTask) QA.getAndSet(a, i, null);
        }

        static final void setSlotVolatile(ForkJoinTask<?>[] a, int i, ForkJoinTask<?> v) {
            (void) QA.setVolatile(a, i, v);
        }

        static final boolean casSlotToNull(ForkJoinTask<?>[] a, int i, ForkJoinTask<?> c) {
            return (boolean) QA.compareAndSet(a, i, c, null);
        }

        final boolean tryLock() {
            return (boolean) SOURCE.compareAndSet(this, 0, 1);
        }

        final void setBaseOpaque(int b) {
            (void) BASE.setOpaque(this, b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public WorkQueue(ForkJoinWorkerThread owner, boolean isInnocuous) {
            this.config = isInnocuous ? 262144 : 0;
            this.owner = owner;
        }

        WorkQueue(int config) {
            this.array = new ForkJoinTask[256];
            this.config = config;
            this.owner = null;
            this.phase = -1;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final int getPoolIndex() {
            return (this.config & ForkJoinPool.SMASK) >>> 1;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final int queueSize() {
            VarHandle.acquireFence();
            int n = this.top - this.base;
            if (n < 0) {
                return 0;
            }
            return n;
        }

        final boolean isEmpty() {
            return (this.source == 0 || this.owner != null) && this.top - this.base <= 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final void push(ForkJoinTask<?> task, ForkJoinPool pool) {
            int cap;
            ForkJoinTask<?>[] a = this.array;
            int s = this.top;
            this.top = s + 1;
            int d = s - this.base;
            if (a != null && pool != null && (cap = a.length) > 0) {
                int m = cap - 1;
                setSlotVolatile(a, m & s, task);
                if (d == m) {
                    growArray();
                }
                if (d == m || a[(s - 1) & m] == null) {
                    pool.signalWork();
                }
            }
        }

        final boolean lockedPush(ForkJoinTask<?> task) {
            int cap;
            ForkJoinTask<?>[] a = this.array;
            int s = this.top;
            this.top = s + 1;
            int d = s - this.base;
            if (a != null && (cap = a.length) > 0) {
                int m = cap - 1;
                a[m & s] = task;
                if (d == m) {
                    growArray();
                }
                this.source = 0;
                if (d == m || a[(s - 1) & m] == null) {
                    return true;
                }
            }
            return false;
        }

        final void growArray() {
            int oldCap;
            int newCap;
            ForkJoinTask<?>[] oldArray = this.array;
            int s = this.top - 1;
            if (oldArray != null && (oldCap = oldArray.length) > 0 && (newCap = oldCap << 1) > 0) {
                try {
                    ForkJoinTask<?>[] newArray = new ForkJoinTask[newCap];
                    int newMask = newCap - 1;
                    int oldMask = oldCap - 1;
                    int k = oldCap;
                    while (k > 0) {
                        ForkJoinTask<?> x = getAndClearSlot(oldArray, s & oldMask);
                        if (x == null) {
                            break;
                        }
                        newArray[s & newMask] = x;
                        k--;
                        s--;
                    }
                    VarHandle.releaseFence();
                    this.array = newArray;
                } catch (Throwable th) {
                    this.top = s;
                    if (this.owner == null) {
                        this.source = 0;
                    }
                    throw new RejectedExecutionException("Queue capacity exceeded");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ForkJoinTask<?> pop() {
            int cap;
            ForkJoinTask<?> t = null;
            int s = this.top;
            ForkJoinTask<?>[] a = this.array;
            if (a != null && (cap = a.length) > 0) {
                int s2 = s - 1;
                if (this.base != s) {
                    ForkJoinTask<?> andClearSlot = getAndClearSlot(a, (cap - 1) & s2);
                    t = andClearSlot;
                    if (andClearSlot != null) {
                        this.top = s2;
                    }
                }
            }
            return t;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final boolean tryUnpush(ForkJoinTask<?> task) {
            int cap;
            int s = this.top;
            ForkJoinTask<?>[] a = this.array;
            if (a == null || (cap = a.length) <= 0) {
                return false;
            }
            int s2 = s - 1;
            if (this.base == s || !casSlotToNull(a, (cap - 1) & s2, task)) {
                return false;
            }
            this.top = s2;
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final boolean externalTryUnpush(ForkJoinTask<?> task) {
            int cap;
            boolean taken = false;
            while (true) {
                int s = this.top;
                ForkJoinTask<?>[] a = this.array;
                if (a == null || (cap = a.length) <= 0) {
                    break;
                }
                int k = (cap - 1) & (s - 1);
                if (a[k] != task) {
                    break;
                }
                if (tryLock()) {
                    if (this.top == s && this.array == a) {
                        boolean casSlotToNull = casSlotToNull(a, k, task);
                        taken = casSlotToNull;
                        if (casSlotToNull) {
                            this.top = s - 1;
                            this.source = 0;
                            break;
                        }
                    }
                    this.source = 0;
                }
                Thread.yield();
            }
            return taken;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final boolean tryRemove(ForkJoinTask<?> task, boolean owned) {
            int cap;
            boolean taken = false;
            int p = this.top;
            ForkJoinTask<?>[] a = this.array;
            if (a != null && task != null && (cap = a.length) > 0) {
                int m = cap - 1;
                int s = p - 1;
                int d = p - this.base;
                int i = s;
                while (true) {
                    if (d <= 0) {
                        break;
                    }
                    int k = i & m;
                    ForkJoinTask<?> t = a[k];
                    if (t != task) {
                        i--;
                        d--;
                    } else if (owned || tryLock()) {
                        if (owned || (this.array == a && this.top == p)) {
                            boolean casSlotToNull = casSlotToNull(a, k, t);
                            taken = casSlotToNull;
                            if (casSlotToNull) {
                                int j = i;
                                while (j != s) {
                                    int i2 = j & m;
                                    j++;
                                    a[i2] = getAndClearSlot(a, j & m);
                                }
                                this.top = s;
                            }
                        }
                        if (!owned) {
                            this.source = 0;
                        }
                    }
                }
            }
            return taken;
        }

        final ForkJoinTask<?> tryPoll() {
            int cap;
            ForkJoinTask<?>[] a = this.array;
            if (a != null && (cap = a.length) > 0) {
                int b = this.base;
                int k = (cap - 1) & b;
                ForkJoinTask<?> t = getSlot(a, k);
                int b2 = b + 1;
                if (this.base == b && t != null && casSlotToNull(a, k, t)) {
                    setBaseOpaque(b2);
                    return t;
                }
                return null;
            }
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((65536 & r9) != 0) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
        
            r2 = r2 + 1;
            r5 = getAndClearSlot(r2, r2 & (r2 - 1));
            r0 = r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
        
            if (r5 == null) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
        
            setBaseOpaque(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
        
            r1 = r1 - 1;
            r2 = getAndClearSlot(r2, (r2 - 1) & r1);
            r0 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
        
            if (r2 == null) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
        
            r8.top = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
        
            if (r2 > 0) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
        
            r2 = r8.base;
            r2 = r1 - r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
        
            if (r2 > 0) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
        
            if (r2 == 1) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final java.util.concurrent.ForkJoinTask<?> nextLocalTask(int r9) {
            /*
                r8 = this;
                r0 = 0
                int r1 = r8.top
                java.util.concurrent.ForkJoinTask<?>[] r2 = r8.array
                r3 = r2
                if (r2 == 0) goto L3c
                int r2 = r3.length
                r4 = r2
                if (r2 <= 0) goto L3c
            Lc:
                int r2 = r8.base
                r5 = r2
                int r2 = r1 - r2
                r6 = r2
                if (r2 > 0) goto L15
                goto L3c
            L15:
                r2 = 1
                if (r6 == r2) goto L2e
                r2 = 65536(0x10000, float:9.18355E-41)
                r2 = r2 & r9
                if (r2 != 0) goto L1e
                goto L2e
            L1e:
                int r2 = r5 + 1
                int r7 = r4 + (-1)
                r5 = r5 & r7
                java.util.concurrent.ForkJoinTask r5 = getAndClearSlot(r3, r5)
                r0 = r5
                if (r5 == 0) goto Lc
                r8.setBaseOpaque(r2)
                goto L3c
            L2e:
                int r1 = r1 + (-1)
                int r2 = r4 + (-1)
                r2 = r2 & r1
                java.util.concurrent.ForkJoinTask r2 = getAndClearSlot(r3, r2)
                r0 = r2
                if (r2 == 0) goto L3c
                r8.top = r1
            L3c:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ForkJoinPool.WorkQueue.nextLocalTask(int):java.util.concurrent.ForkJoinTask");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final ForkJoinTask<?> nextLocalTask() {
            return nextLocalTask(this.config);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final ForkJoinTask<?> peek() {
            int cap;
            VarHandle.acquireFence();
            ForkJoinTask<?>[] a = this.array;
            if (a == null || (cap = a.length) <= 0) {
                return null;
            }
            return a[(cap - 1) & ((this.config & 65536) != 0 ? this.base : this.top - 1)];
        }

        final void topLevelExec(ForkJoinTask<?> task, WorkQueue q) {
            int cfg = this.config;
            int nstolen = 1;
            while (task != null) {
                task.doExec();
                ForkJoinTask<?> nextLocalTask = nextLocalTask(cfg);
                task = nextLocalTask;
                if (nextLocalTask == null && q != null) {
                    ForkJoinTask<?> tryPoll = q.tryPoll();
                    task = tryPoll;
                    if (tryPoll != null) {
                        nstolen++;
                    }
                }
            }
            this.nsteals += nstolen;
            this.source = 0;
            if ((262144 & cfg) != 0) {
                ThreadLocalRandom.eraseThreadLocals(Thread.currentThread());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final int helpComplete(ForkJoinTask<?> task, boolean owned, int limit) {
            ForkJoinTask<?>[] a;
            int cap;
            int status = 0;
            while (task != null) {
                int i = task.status;
                status = i;
                if (i < 0 || (a = this.array) == null || (cap = a.length) <= 0) {
                    break;
                }
                int p = this.top;
                int s = p - 1;
                int k = (cap - 1) & s;
                ForkJoinTask<?> t = a[k];
                if (!(t instanceof CountedCompleter)) {
                    break;
                }
                CountedCompleter<?> f = (CountedCompleter) t;
                boolean taken = false;
                while (true) {
                    if (f == task) {
                        if (owned) {
                            boolean casSlotToNull = casSlotToNull(a, k, t);
                            taken = casSlotToNull;
                            if (casSlotToNull) {
                                this.top = s;
                            }
                        } else if (tryLock()) {
                            if (this.top == p && this.array == a) {
                                boolean casSlotToNull2 = casSlotToNull(a, k, t);
                                taken = casSlotToNull2;
                                if (casSlotToNull2) {
                                    this.top = s;
                                }
                            }
                            this.source = 0;
                        }
                        if (taken) {
                            t.doExec();
                        } else if (!owned) {
                            Thread.yield();
                        }
                    } else {
                        CountedCompleter<?> countedCompleter = f.completer;
                        f = countedCompleter;
                        if (countedCompleter == null) {
                            break;
                        }
                    }
                }
                if (taken && limit != 0 && limit - 1 == 0) {
                    break;
                }
            }
            return status;
        }

        final void helpAsyncBlocker(ManagedBlocker blocker) {
            ForkJoinTask<?>[] a;
            int cap;
            while (blocker != null) {
                int i = this.top;
                int b = this.base;
                int d = i - b;
                if (d > 0 && (a = this.array) != null && (cap = a.length) > 0) {
                    int k = (cap - 1) & b;
                    ForkJoinTask<?> t = getSlot(a, k);
                    if (((t == null && d > 1) || (t instanceof CompletableFuture.AsynchronousCompletionTask)) && !blocker.isReleasable()) {
                        if (t != null) {
                            int b2 = b + 1;
                            if (this.base == b && casSlotToNull(a, k, t)) {
                                setBaseOpaque(b2);
                                t.doExec();
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        final void initializeInnocuousWorker() {
            AccessControlContext accessControlContext = INNOCUOUS_ACC;
            AccessControlContext acc = accessControlContext;
            if (accessControlContext == null) {
                AccessControlContext accessControlContext2 = new AccessControlContext(new ProtectionDomain[]{new ProtectionDomain(null, null)});
                acc = accessControlContext2;
                INNOCUOUS_ACC = accessControlContext2;
            }
            Thread t = Thread.currentThread();
            ThreadLocalRandom.setInheritedAccessControlContext(t, acc);
            ThreadLocalRandom.eraseThreadLocals(t);
        }

        final boolean isApparentlyUnblocked() {
            Thread.State s;
            Thread wt = this.owner;
            return (wt == null || (s = wt.getState()) == Thread.State.BLOCKED || s == Thread.State.WAITING || s == Thread.State.TIMED_WAITING) ? false : true;
        }

        static {
            try {
                QA = MethodHandles.arrayElementVarHandle(ForkJoinTask[].class);
                MethodHandles.Lookup l = MethodHandles.lookup();
                SOURCE = l.findVarHandle(WorkQueue.class, "source", Integer.TYPE);
                BASE = l.findVarHandle(WorkQueue.class, "base", Integer.TYPE);
            } catch (ReflectiveOperationException e) {
                throw new ExceptionInInitializerError(e);
            }
        }
    }

    private boolean compareAndSetCtl(long c, long v) {
        return (boolean) CTL.compareAndSet(this, c, v);
    }

    private long compareAndExchangeCtl(long c, long v) {
        return (long) CTL.compareAndExchange(this, c, v);
    }

    private long getAndAddCtl(long v) {
        return (long) CTL.getAndAdd(this, v);
    }

    private int getAndBitwiseOrMode(int v) {
        return (int) MODE.getAndBitwiseOr(this, v);
    }

    private int getAndAddThreadIds(int x) {
        return (int) THREADIDS.getAndAdd(this, x);
    }

    private static int getAndAddPoolIds(int x) {
        return (int) POOLIDS.getAndAdd(x);
    }

    private boolean createWorker() {
        ForkJoinWorkerThreadFactory fac = this.factory;
        Throwable ex = null;
        ForkJoinWorkerThread wt = null;
        if (fac != null) {
            try {
                ForkJoinWorkerThread newThread = fac.newThread(this);
                wt = newThread;
                if (newThread != null) {
                    wt.start();
                    return true;
                }
            } catch (Throwable rex) {
                ex = rex;
            }
        }
        deregisterWorker(wt, ex);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String nextWorkerThreadName() {
        String prefix = this.workerNamePrefix;
        int tid = getAndAddThreadIds(1) + 1;
        if (prefix == null) {
            prefix = "ForkJoinPool.commonPool-worker-";
        }
        return prefix.concat(Integer.toString(tid));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void registerWorker(WorkQueue w) {
        int n;
        int id;
        ReentrantLock lock = this.registrationLock;
        ThreadLocalRandom.localInit();
        int seed = ThreadLocalRandom.getProbe();
        if (w != null && lock != null) {
            int modebits = (this.mode & 65536) | w.config;
            w.array = new ForkJoinTask[256];
            w.stackPred = seed;
            if ((262144 & modebits) != 0) {
                w.initializeInnocuousWorker();
            }
            int id2 = (seed << 1) | 1;
            lock.lock();
            try {
                WorkQueue[] qs = this.queues;
                if (qs != null && (n = qs.length) > 0) {
                    int k = n;
                    int m = n - 1;
                    while (true) {
                        int i = id2 & m;
                        id = i;
                        if (qs[i] == null || k <= 0) {
                            break;
                        }
                        id2 = id - 2;
                        k -= 2;
                    }
                    if (k == 0) {
                        id = n | 1;
                    }
                    int i2 = id | modebits;
                    w.config = i2;
                    w.phase = i2;
                    if (id < n) {
                        qs[id] = w;
                    } else {
                        int an = n << 1;
                        int am = an - 1;
                        WorkQueue[] as = new WorkQueue[an];
                        as[id & am] = w;
                        for (int j = 1; j < n; j += 2) {
                            as[j] = qs[j];
                        }
                        for (int j2 = 0; j2 < n; j2 += 2) {
                            WorkQueue q = qs[j2];
                            if (q != null) {
                                as[q.config & am] = q;
                            }
                        }
                        VarHandle.releaseFence();
                        this.queues = as;
                    }
                }
            } finally {
                lock.unlock();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071 A[LOOP:1: B:19:0x006a->B:21:0x0071, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0075 A[EDGE_INSN: B:22:0x0075->B:27:0x0075 BREAK  A[LOOP:1: B:19:0x006a->B:21:0x0071], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void deregisterWorker(java.util.concurrent.ForkJoinWorkerThread r20, java.lang.Throwable r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            java.util.concurrent.locks.ReentrantLock r2 = r0.registrationLock
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L75
            java.util.concurrent.ForkJoinPool$WorkQueue r5 = r1.workQueue
            r3 = r5
            if (r5 == 0) goto L75
            if (r2 == 0) goto L75
            int r4 = r3.config
            int r5 = r3.nsteals
            long r5 = (long) r5
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r7
            r2.lock()
            java.util.concurrent.ForkJoinPool$WorkQueue[] r9 = r0.queues
            r10 = r9
            if (r9 == 0) goto L33
            int r9 = r10.length
            r11 = r9
            if (r9 <= 0) goto L33
            int r9 = r11 + (-1)
            r9 = r9 & r4
            r12 = r9
            r9 = r10[r9]
            if (r9 != r3) goto L33
            r9 = 0
            r10[r12] = r9
        L33:
            long r11 = r0.stealCount
            long r11 = r11 + r5
            r0.stealCount = r11
            r2.unlock()
            long r11 = r0.ctl
            r9 = 524288(0x80000, float:7.34684E-40)
            r9 = r9 & r4
            if (r9 != 0) goto L66
        L42:
            r13 = 281474976710656(0x1000000000000, double:1.390671161567E-309)
            long r13 = r11 - r13
            r15 = -281474976710656(0xffff000000000000, double:NaN)
            long r13 = r13 & r15
            r15 = 4294967296(0x100000000, double:2.121995791E-314)
            long r15 = r11 - r15
            r17 = 281470681743360(0xffff00000000, double:1.39064994160909E-309)
            long r15 = r15 & r17
            long r13 = r13 | r15
            long r15 = r11 & r7
            long r13 = r13 | r15
            long r13 = r0.compareAndExchangeCtl(r11, r13)
            r15 = r13
            int r9 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            r11 = r15
            if (r9 != 0) goto L42
            goto L6a
        L66:
            int r7 = (int) r11
            if (r7 != 0) goto L6a
            r4 = 0
        L6a:
            java.util.concurrent.ForkJoinTask r7 = java.util.concurrent.ForkJoinPool.WorkQueue.m387$$Nest$mpop(r3)
            r8 = r7
            if (r7 == 0) goto L75
            java.util.concurrent.ForkJoinTask.cancelIgnoringExceptions(r8)
            goto L6a
        L75:
            r5 = 0
            boolean r5 = r0.tryTerminate(r5, r5)
            if (r5 != 0) goto L86
            if (r3 == 0) goto L86
            r5 = 131072(0x20000, float:1.83671E-40)
            r5 = r5 & r4
            if (r5 == 0) goto L86
            r19.signalWork()
        L86:
            if (r21 == 0) goto L8b
            java.util.concurrent.ForkJoinTask.rethrow(r21)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ForkJoinPool.deregisterWorker(java.util.concurrent.ForkJoinWorkerThread, java.lang.Throwable):void");
    }

    final void signalWork() {
        WorkQueue v;
        long c = this.ctl;
        while (c < 0) {
            int sp = ((int) c) & Integer.MAX_VALUE;
            if (sp != 0) {
                WorkQueue[] qs = this.queues;
                if (qs != null) {
                    int length = qs.length;
                    int i = SMASK & sp;
                    if (length > i && (v = qs[i]) != null) {
                        long nc = ((RC_UNIT + c) & UC_MASK) | (v.stackPred & SP_MASK);
                        Thread vt = v.owner;
                        long c2 = compareAndExchangeCtl(c, nc);
                        if (c != c2) {
                            c = c2;
                        } else {
                            v.phase = sp;
                            LockSupport.unpark(vt);
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else if ((ADD_WORKER & c) != 0) {
                long c3 = compareAndExchangeCtl(c, (RC_MASK & (RC_UNIT + c)) | ((TC_UNIT + c) & TC_MASK));
                if (c != c3) {
                    c = c3;
                } else {
                    createWorker();
                    return;
                }
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void runWorker(WorkQueue w) {
        if (this.mode >= 0 && w != null) {
            w.config |= 131072;
            int r = w.stackPred;
            int src = 0;
            while (true) {
                int r2 = r ^ (r << 13);
                int r3 = r2 ^ (r2 >>> 17);
                r = r3 ^ (r3 << 5);
                int scan = scan(w, src, r);
                src = scan;
                if (scan < 0) {
                    int awaitWork = awaitWork(w);
                    src = awaitWork;
                    if (awaitWork != 0) {
                        return;
                    }
                }
            }
        }
    }

    private int scan(WorkQueue w, int prevSrc, int r) {
        int n;
        WorkQueue[] qs = this.queues;
        int n2 = (w == null || qs == null) ? 0 : qs.length;
        int step = (r >>> 16) | 1;
        int i = n2;
        int r2 = r;
        while (i > 0) {
            int j = (n2 - 1) & r2;
            WorkQueue q = qs[j];
            if (q != null) {
                ForkJoinTask<?>[] a = q.array;
                if (a != null) {
                    int cap = a.length;
                    if (cap <= 0) {
                        n = n2;
                    } else {
                        int b = q.base;
                        int k = (cap - 1) & b;
                        int nextBase = b + 1;
                        int nextIndex = (cap - 1) & nextBase;
                        n = n2;
                        int n3 = j | 131072;
                        ForkJoinTask<?> t = WorkQueue.getSlot(a, k);
                        if (q.base != b) {
                            return prevSrc;
                        }
                        if (t != null && WorkQueue.casSlotToNull(a, k, t)) {
                            q.base = nextBase;
                            ForkJoinTask<?> next = a[nextIndex];
                            w.source = n3;
                            if (n3 != prevSrc && next != null) {
                                signalWork();
                            }
                            w.topLevelExec(t, q);
                            return n3;
                        }
                        ForkJoinTask<?> next2 = a[nextIndex];
                        if (next2 != null) {
                            return prevSrc;
                        }
                    }
                } else {
                    n = n2;
                }
            } else {
                n = n2;
            }
            i--;
            r2 += step;
            n2 = n;
        }
        if (this.queues != qs) {
            return prevSrc;
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b6, code lost:
    
        if (compareAndSetCtl(r6, r10) == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b8, code lost:
    
        r33.phase = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ba, code lost:
    
        r13 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int awaitWork(java.util.concurrent.ForkJoinPool.WorkQueue r33) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ForkJoinPool.awaitWork(java.util.concurrent.ForkJoinPool$WorkQueue):int");
    }

    final boolean canStop() {
        int i;
        ForkJoinTask<?>[] a;
        int cap;
        long oldSum = 0;
        loop0: while (true) {
            WorkQueue[] qs = this.queues;
            if (qs != null) {
                int i2 = this.mode;
                int md = i2;
                i = Integer.MIN_VALUE;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    return true;
                }
                int i3 = SMASK & md;
                long c = this.ctl;
                if (i3 + ((int) (c >> 48)) > 0) {
                    break;
                }
                long checkSum = c;
                int i4 = 1;
                while (i4 < qs.length) {
                    int s = 0;
                    WorkQueue q = qs[i4];
                    if (q != null && (a = q.array) != null && (cap = a.length) > 0) {
                        int i5 = q.top;
                        s = i5;
                        if (i5 != q.base || a[(cap - 1) & s] != null || q.source != 0) {
                            break loop0;
                        }
                    }
                    long j = s ^ (i4 << 32);
                    i4 += 2;
                    i = Integer.MIN_VALUE;
                    md = md;
                    checkSum = j + checkSum;
                }
                long checkSum2 = checkSum;
                if (oldSum == checkSum2 && this.queues == qs) {
                    return true;
                }
                oldSum = checkSum2;
            } else {
                return true;
            }
        }
        return (this.mode & i) != 0;
    }

    private int tryCompensate(long c) {
        int i;
        int n;
        WorkQueue v;
        int md = this.mode;
        int b = this.bounds;
        int minActive = (short) (b & SMASK);
        int maxTotal = b >>> 16;
        int active = (int) (c >> 48);
        int total = (short) (c >>> 32);
        int sp = ((int) c) & Integer.MAX_VALUE;
        if ((SMASK & md) == 0) {
            return 0;
        }
        if (total < 0) {
            i = 65536;
        } else {
            if (sp != 0) {
                WorkQueue[] qs = this.queues;
                if (qs != null && (n = qs.length) > 0 && (v = qs[(n - 1) & sp]) != null) {
                    Thread vt = v.owner;
                    long nc = (v.stackPred & SP_MASK) | (c & UC_MASK);
                    if (compareAndSetCtl(c, nc)) {
                        v.phase = sp;
                        LockSupport.unpark(vt);
                        return 65536;
                    }
                    return -1;
                }
                return -1;
            }
            i = 65536;
            if (active > minActive) {
                long nc2 = ((c - RC_UNIT) & RC_MASK) | (c & 281474976710655L);
                return compareAndSetCtl(c, nc2) ? 65536 : -1;
            }
        }
        if (total < maxTotal) {
            long nc3 = ((TC_UNIT + c) & TC_MASK) | (c & (-281470681743361L));
            if (!compareAndSetCtl(c, nc3)) {
                return -1;
            }
            if (createWorker()) {
                return i;
            }
            return 0;
        }
        if (!compareAndSetCtl(c, c)) {
            return -1;
        }
        Predicate<? super ForkJoinPool> sat = this.saturate;
        if (sat == null || !sat.test(this)) {
            throw new RejectedExecutionException("Thread limit exceeded replacing blocked worker");
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void uncompensate() {
        getAndAddCtl(RC_UNIT);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b4, code lost:
    
        if ((r4.source & java.util.concurrent.ForkJoinPool.SMASK) != r5) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int helpJoin(java.util.concurrent.ForkJoinTask<?> r31, java.util.concurrent.ForkJoinPool.WorkQueue r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ForkJoinPool.helpJoin(java.util.concurrent.ForkJoinTask, java.util.concurrent.ForkJoinPool$WorkQueue, boolean):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int helpComplete(ForkJoinTask<?> task, WorkQueue w, boolean owned) {
        long c;
        int s;
        boolean locals;
        CountedCompleter<?> countedCompleter;
        ForkJoinPool forkJoinPool = this;
        WorkQueue workQueue = w;
        if (task == null || workQueue == null) {
            return 0;
        }
        int r = workQueue.config;
        boolean scan = true;
        boolean locals2 = true;
        long c2 = 0;
        while (true) {
            if (locals2) {
                int s2 = workQueue.helpComplete(task, owned, 0);
                if (s2 < 0) {
                    return s2;
                }
                locals2 = false;
            } else {
                int i = task.status;
                int nextBase = i;
                if (i >= 0) {
                    boolean z = !scan;
                    scan = z;
                    if (z) {
                        long c3 = forkJoinPool.ctl;
                        if (c2 != c3) {
                            c2 = c3;
                        } else {
                            return nextBase;
                        }
                    } else {
                        WorkQueue[] qs = forkJoinPool.queues;
                        int n = qs == null ? 0 : qs.length;
                        int i2 = n;
                        while (true) {
                            if (i2 <= 0) {
                                c = c2;
                                break;
                            }
                            boolean eligible = false;
                            WorkQueue q = qs[r & (n - 1)];
                            if (q != null) {
                                ForkJoinTask<?>[] a = q.array;
                                if (a != null) {
                                    int cap = a.length;
                                    if (cap <= 0) {
                                        s = nextBase;
                                        locals = locals2;
                                        c = c2;
                                    } else {
                                        int b = q.base;
                                        int k = (cap - 1) & b;
                                        int s3 = b + 1;
                                        locals = locals2;
                                        ForkJoinTask<?> t = WorkQueue.getSlot(a, k);
                                        c = c2;
                                        if (t instanceof CountedCompleter) {
                                            CountedCompleter<?> f = (CountedCompleter) t;
                                            do {
                                                boolean z2 = f == task;
                                                eligible = z2;
                                                if (z2) {
                                                    break;
                                                }
                                                countedCompleter = f.completer;
                                                f = countedCompleter;
                                            } while (countedCompleter != null);
                                        }
                                        int s4 = task.status;
                                        if (s4 < 0) {
                                            return s4;
                                        }
                                        if (q.base != b) {
                                            scan = true;
                                            nextBase = s4;
                                        } else if (t == null) {
                                            scan |= (a[(cap + (-1)) & s3] == null && q.top == b) ? false : true;
                                            nextBase = s4;
                                        } else if (!eligible) {
                                            nextBase = s4;
                                        } else {
                                            if (WorkQueue.casSlotToNull(a, k, t)) {
                                                q.setBaseOpaque(s3);
                                                t.doExec();
                                                locals = true;
                                            }
                                            scan = true;
                                            locals2 = locals;
                                        }
                                        i2--;
                                        r++;
                                        locals2 = locals;
                                        c2 = c;
                                    }
                                } else {
                                    s = nextBase;
                                    locals = locals2;
                                    c = c2;
                                }
                            } else {
                                s = nextBase;
                                locals = locals2;
                                c = c2;
                            }
                            nextBase = s;
                            i2--;
                            r++;
                            locals2 = locals;
                            c2 = c;
                        }
                        forkJoinPool = this;
                        workQueue = w;
                        c2 = c;
                    }
                } else {
                    return nextBase;
                }
            }
        }
    }

    private ForkJoinTask<?> pollScan(boolean submissionsOnly) {
        int n;
        ForkJoinTask<?>[] a;
        int cap;
        VarHandle.acquireFence();
        int r = this.scanRover + 1640531527;
        this.scanRover = r;
        if (submissionsOnly) {
            r &= -2;
        }
        int step = submissionsOnly ? 2 : 1;
        while (true) {
            WorkQueue[] qs = this.queues;
            if (qs != null && (n = qs.length) > 0) {
                boolean scan = false;
                for (int i = 0; i < n; i += step) {
                    WorkQueue q = qs[(n - 1) & (r + i)];
                    if (q != null && (a = q.array) != null && (cap = a.length) > 0) {
                        int b = q.base;
                        int k = (cap - 1) & b;
                        int nextBase = b + 1;
                        ForkJoinTask<?> t = WorkQueue.getSlot(a, k);
                        if (q.base != b) {
                            scan = true;
                        } else if (t == null) {
                            scan = ((q.top == b && a[(cap + (-1)) & nextBase] == null) ? false : true) | scan;
                        } else {
                            boolean scan2 = WorkQueue.casSlotToNull(a, k, t);
                            if (!scan2) {
                                scan = true;
                            } else {
                                q.setBaseOpaque(nextBase);
                                return t;
                            }
                        }
                    }
                }
                if (!scan && this.queues == qs) {
                    return null;
                }
            } else {
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int helpQuiescePool(WorkQueue w, long nanos, boolean interruptible) {
        int cfg;
        long startTime;
        long parkTime;
        boolean interrupted;
        int n;
        boolean locals;
        boolean scan;
        boolean scan2;
        int n2 = 0;
        if (w == null) {
            return 0;
        }
        long startTime2 = System.nanoTime();
        long parkTime2 = 0;
        int prevSrc = w.source;
        int wsrc = prevSrc;
        int cfg2 = w.config;
        int r = cfg2 + 1;
        boolean active = true;
        boolean locals2 = true;
        while (true) {
            boolean busy = false;
            boolean scan3 = false;
            if (locals2) {
                locals2 = false;
                while (true) {
                    ForkJoinTask<?> u = w.nextLocalTask(cfg2);
                    if (u == null) {
                        break;
                    }
                    u.doExec();
                }
            }
            WorkQueue[] qs = this.queues;
            if (qs != null) {
                n2 = qs.length;
            }
            int i = n2;
            while (true) {
                int wsrc2 = wsrc;
                cfg = cfg2;
                if (i <= 0) {
                    startTime = startTime2;
                    parkTime = parkTime2;
                    wsrc = wsrc2;
                    break;
                }
                int j = (n2 - 1) & r;
                WorkQueue q = qs[j];
                if (q == null) {
                    n = n2;
                    startTime = startTime2;
                    parkTime = parkTime2;
                    locals = locals2;
                    scan = scan3;
                } else if (q != w) {
                    ForkJoinTask<?>[] a = q.array;
                    if (a != null) {
                        n = n2;
                        int n3 = a.length;
                        if (n3 <= 0) {
                            startTime = startTime2;
                            parkTime = parkTime2;
                            locals = locals2;
                            scan = scan3;
                        } else {
                            locals = locals2;
                            int b = q.base;
                            int k = (n3 - 1) & b;
                            scan = scan3;
                            int nextBase = b + 1;
                            startTime = startTime2;
                            int src = j | 131072;
                            ForkJoinTask<?> t = WorkQueue.getSlot(a, k);
                            parkTime = parkTime2;
                            if (q.base != b) {
                                busy = true;
                                scan3 = true;
                            } else if (t != null) {
                                busy = true;
                                if (active) {
                                    scan2 = true;
                                } else {
                                    active = true;
                                    scan2 = true;
                                    getAndAddCtl(RC_UNIT);
                                }
                                if (!WorkQueue.casSlotToNull(a, k, t)) {
                                    wsrc = wsrc2;
                                    locals2 = locals;
                                    scan3 = scan2;
                                } else {
                                    q.base = nextBase;
                                    w.source = src;
                                    t.doExec();
                                    w.source = prevSrc;
                                    wsrc = prevSrc;
                                    locals2 = true;
                                    scan3 = scan2;
                                }
                            } else if (!busy) {
                                if (q.top != b || a[(n3 - 1) & nextBase] != null) {
                                    busy = true;
                                    scan3 = true;
                                } else if (q.source != QUIET && q.phase >= 0) {
                                    busy = true;
                                    scan3 = scan;
                                }
                            }
                            i--;
                            r++;
                            cfg2 = cfg;
                            wsrc = wsrc2;
                            n2 = n;
                            locals2 = locals;
                            startTime2 = startTime;
                            parkTime2 = parkTime;
                        }
                    } else {
                        startTime = startTime2;
                        parkTime = parkTime2;
                        locals = locals2;
                        scan = scan3;
                        n = n2;
                    }
                } else {
                    n = n2;
                    startTime = startTime2;
                    parkTime = parkTime2;
                    locals = locals2;
                    scan = scan3;
                }
                scan3 = scan;
                i--;
                r++;
                cfg2 = cfg;
                wsrc = wsrc2;
                n2 = n;
                locals2 = locals;
                startTime2 = startTime;
                parkTime2 = parkTime;
            }
            VarHandle.acquireFence();
            if (scan3 || this.queues != qs) {
                parkTime2 = parkTime;
            } else {
                if (!busy) {
                    w.source = prevSrc;
                    if (!active) {
                        getAndAddCtl(RC_UNIT);
                        return 1;
                    }
                    return 1;
                }
                if (wsrc != QUIET) {
                    wsrc = QUIET;
                    w.source = QUIET;
                }
                if (active) {
                    getAndAddCtl(RC_MASK);
                    active = false;
                    parkTime2 = 0;
                } else if (parkTime == 0) {
                    Thread.yield();
                    parkTime2 = 1024;
                } else {
                    boolean z = interruptible && Thread.interrupted();
                    interrupted = z;
                    if (!z && System.nanoTime() - startTime <= nanos) {
                        parkTime2 = parkTime;
                        LockSupport.parkNanos(this, parkTime2);
                        if (parkTime2 < (nanos >>> 8) && parkTime2 < 1048576) {
                            parkTime2 <<= 1;
                        }
                    }
                }
            }
            cfg2 = cfg;
            startTime2 = startTime;
            n2 = 0;
        }
        getAndAddCtl(RC_UNIT);
        return interrupted ? -1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int externalHelpQuiescePool(long nanos, boolean interruptible) {
        long startTime = System.nanoTime();
        long parkTime = 0;
        while (true) {
            ForkJoinTask<?> t = pollScan(false);
            if (t != null) {
                t.doExec();
                parkTime = 0;
            } else {
                if (canStop()) {
                    return 1;
                }
                if (parkTime == 0) {
                    parkTime = 1024;
                    Thread.yield();
                } else {
                    if (System.nanoTime() - startTime > nanos) {
                        return 0;
                    }
                    if (interruptible && Thread.interrupted()) {
                        return -1;
                    }
                    LockSupport.parkNanos(this, parkTime);
                    if (parkTime < (nanos >>> 8) && parkTime < 1048576) {
                        parkTime <<= 1;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ForkJoinTask<?> nextTaskFor(WorkQueue w) {
        ForkJoinTask<?> t;
        return (w == null || (t = w.nextLocalTask(w.config)) == null) ? pollScan(false) : t;
    }

    final WorkQueue submissionQueue() {
        int n;
        int probe = ThreadLocalRandom.getProbe();
        int r = probe;
        if (probe == 0) {
            ThreadLocalRandom.localInit();
            r = ThreadLocalRandom.getProbe();
        }
        int id = r << 1;
        while (true) {
            int md = this.mode;
            WorkQueue[] qs = this.queues;
            if ((SHUTDOWN & md) != 0 || qs == null || (n = qs.length) <= 0) {
                return null;
            }
            int i = (n - 1) & id;
            WorkQueue q = qs[i];
            if (q == null) {
                ReentrantLock lock = this.registrationLock;
                if (lock != null) {
                    WorkQueue w = new WorkQueue(131072 | id);
                    lock.lock();
                    if (qs[i] == null) {
                        qs[i] = w;
                    }
                    lock.unlock();
                }
            } else {
                if (q.tryLock()) {
                    return q;
                }
                int advanceProbe = ThreadLocalRandom.advanceProbe(r);
                r = advanceProbe;
                id = advanceProbe << 1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void externalPush(ForkJoinTask<?> task) {
        WorkQueue q = submissionQueue();
        if (q == null) {
            throw new RejectedExecutionException();
        }
        if (q.lockedPush(task)) {
            signalWork();
        }
    }

    private <T> ForkJoinTask<T> externalSubmit(ForkJoinTask<T> task) {
        ForkJoinWorkerThread wt;
        WorkQueue q;
        if (task == null) {
            throw new NullPointerException();
        }
        Thread t = Thread.currentThread();
        if ((t instanceof ForkJoinWorkerThread) && (q = (wt = (ForkJoinWorkerThread) t).workQueue) != null && wt.pool == this) {
            q.push(task, this);
        } else {
            externalPush(task);
        }
        return task;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static WorkQueue commonQueue() {
        WorkQueue[] qs;
        int n;
        int r = ThreadLocalRandom.getProbe();
        ForkJoinPool p = common;
        if (p == null || (qs = p.queues) == null || (n = qs.length) <= 0 || r == 0) {
            return null;
        }
        return qs[(n - 1) & (r << 1)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final WorkQueue externalQueue() {
        int n;
        int r = ThreadLocalRandom.getProbe();
        WorkQueue[] qs = this.queues;
        if (qs == null || (n = qs.length) <= 0 || r == 0) {
            return null;
        }
        return qs[(n - 1) & (r << 1)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void helpAsyncBlocker(Executor e, ManagedBlocker blocker) {
        WorkQueue w = null;
        Thread t = Thread.currentThread();
        if (t instanceof ForkJoinWorkerThread) {
            ForkJoinWorkerThread wt = (ForkJoinWorkerThread) t;
            if (wt.pool == e) {
                w = wt.workQueue;
            }
        } else if (e instanceof ForkJoinPool) {
            w = ((ForkJoinPool) e).externalQueue();
        }
        if (w != null) {
            w.helpAsyncBlocker(blocker);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getSurplusQueuedTaskCount() {
        ForkJoinWorkerThread wt;
        ForkJoinPool pool;
        WorkQueue q;
        Thread t = Thread.currentThread();
        int i = 0;
        if (!(t instanceof ForkJoinWorkerThread) || (pool = (wt = (ForkJoinWorkerThread) t).pool) == null || (q = wt.workQueue) == null) {
            return 0;
        }
        int p = pool.mode & SMASK;
        int a = ((int) (pool.ctl >> 48)) + p;
        int n = q.top - q.base;
        int p2 = p >>> 1;
        if (a <= p2) {
            int p3 = p2 >>> 1;
            if (a > p3) {
                i = 1;
            } else {
                int p4 = p3 >>> 1;
                if (a > p4) {
                    i = 2;
                } else {
                    i = a > (p4 >>> 1) ? 4 : 8;
                }
            }
        }
        return n - i;
    }

    private boolean tryTerminate(boolean now, boolean enable) {
        ReentrantLock lock;
        int n;
        Thread thread;
        int i = this.mode;
        int md = i;
        if ((i & SHUTDOWN) == 0) {
            if (!enable) {
                return false;
            }
            md = getAndBitwiseOrMode(SHUTDOWN);
        }
        if ((md & Integer.MIN_VALUE) == 0) {
            if (!now && !canStop()) {
                return false;
            }
            getAndBitwiseOrMode(Integer.MIN_VALUE);
        }
        boolean rescan = true;
        while (true) {
            boolean changed = false;
            while (true) {
                ForkJoinTask<?> t = pollScan(false);
                if (t == null) {
                    break;
                }
                changed = true;
                ForkJoinTask.cancelIgnoringExceptions(t);
            }
            WorkQueue[] qs = this.queues;
            if (qs != null && (n = qs.length) > 0) {
                for (int j = 1; j < n; j += 2) {
                    WorkQueue q = qs[j];
                    if (q != null && (thread = q.owner) != null && !thread.isInterrupted()) {
                        changed = true;
                        try {
                            thread.interrupt();
                        } catch (Throwable th) {
                        }
                    }
                }
            }
            int j2 = this.mode;
            if ((j2 & TERMINATED) == 0 && (SMASK & j2) + ((short) (this.ctl >>> 32)) <= 0 && (getAndBitwiseOrMode(TERMINATED) & TERMINATED) == 0 && (lock = this.registrationLock) != null) {
                lock.lock();
                Condition cond = this.termination;
                if (cond != null) {
                    cond.signalAll();
                }
                lock.unlock();
            }
            if (changed) {
                rescan = true;
            } else if (rescan) {
                rescan = false;
            } else {
                return true;
            }
        }
    }

    public ForkJoinPool() {
        this(Math.min(MAX_CAP, Runtime.getRuntime().availableProcessors()), defaultForkJoinWorkerThreadFactory, null, false, 0, MAX_CAP, 1, null, DEFAULT_KEEPALIVE, TimeUnit.MILLISECONDS);
    }

    public ForkJoinPool(int parallelism) {
        this(parallelism, defaultForkJoinWorkerThreadFactory, null, false, 0, MAX_CAP, 1, null, DEFAULT_KEEPALIVE, TimeUnit.MILLISECONDS);
    }

    public ForkJoinPool(int parallelism, ForkJoinWorkerThreadFactory factory, Thread.UncaughtExceptionHandler handler, boolean asyncMode) {
        this(parallelism, factory, handler, asyncMode, 0, MAX_CAP, 1, null, DEFAULT_KEEPALIVE, TimeUnit.MILLISECONDS);
    }

    public ForkJoinPool(int parallelism, ForkJoinWorkerThreadFactory factory, Thread.UncaughtExceptionHandler handler, boolean asyncMode, int corePoolSize, int maximumPoolSize, int minimumRunnable, Predicate<? super ForkJoinPool> saturate, long keepAliveTime, TimeUnit unit) {
        checkPermission();
        if (parallelism <= 0 || parallelism > MAX_CAP || parallelism > maximumPoolSize || keepAliveTime <= 0) {
            throw new IllegalArgumentException();
        }
        if (factory == null || unit == null) {
            throw new NullPointerException();
        }
        this.factory = factory;
        this.ueh = handler;
        this.saturate = saturate;
        this.keepAlive = Math.max(unit.toMillis(keepAliveTime), TIMEOUT_SLOP);
        int size = 1 << (33 - Integer.numberOfLeadingZeros(parallelism - 1));
        int corep = Math.min(Math.max(corePoolSize, parallelism), MAX_CAP);
        int maxSpares = Math.min(maximumPoolSize, MAX_CAP) - parallelism;
        int minAvail = Math.min(Math.max(minimumRunnable, 0), MAX_CAP);
        this.bounds = ((minAvail - parallelism) & SMASK) | (maxSpares << 16);
        this.mode = parallelism | (asyncMode ? 65536 : 0);
        this.ctl = (((-corep) << 32) & TC_MASK) | (((-parallelism) << 48) & RC_MASK);
        this.registrationLock = new ReentrantLock();
        this.queues = new WorkQueue[size];
        String pid = Integer.toString(getAndAddPoolIds(1) + 1);
        this.workerNamePrefix = "ForkJoinPool-" + pid + "-worker-";
    }

    private static Object newInstanceFromSystemProperty(String property) throws ReflectiveOperationException {
        String className = System.getProperty(property);
        if (className == null) {
            return null;
        }
        return ClassLoader.getSystemClassLoader().loadClass(className).getConstructor(new Class[0]).newInstance(new Object[0]);
    }

    private ForkJoinPool(byte forCommonPoolOnly) {
        int size;
        int parallelism = Math.max(1, Runtime.getRuntime().availableProcessors() - 1);
        ForkJoinWorkerThreadFactory fac = null;
        Thread.UncaughtExceptionHandler handler = null;
        try {
            fac = (ForkJoinWorkerThreadFactory) newInstanceFromSystemProperty("java.util.concurrent.ForkJoinPool.common.threadFactory");
            handler = (Thread.UncaughtExceptionHandler) newInstanceFromSystemProperty("java.util.concurrent.ForkJoinPool.common.exceptionHandler");
            String pp = System.getProperty("java.util.concurrent.ForkJoinPool.common.parallelism");
            if (pp != null) {
                parallelism = Integer.parseInt(pp);
            }
        } catch (Exception e) {
        }
        this.ueh = handler;
        this.keepAlive = DEFAULT_KEEPALIVE;
        this.saturate = null;
        this.workerNamePrefix = null;
        int p = Math.min(Math.max(parallelism, 0), MAX_CAP);
        this.mode = p;
        if (p > 0) {
            size = 1 << (33 - Integer.numberOfLeadingZeros(p - 1));
            this.bounds = ((1 - p) & SMASK) | (COMMON_MAX_SPARES << 16);
            this.ctl = (((-p) << 32) & TC_MASK) | (((-p) << 48) & RC_MASK);
        } else {
            size = 1;
            this.bounds = 0;
            this.ctl = 0L;
        }
        this.factory = fac != null ? fac : new DefaultCommonPoolForkJoinWorkerThreadFactory();
        this.queues = new WorkQueue[size];
        this.registrationLock = new ReentrantLock();
    }

    public static ForkJoinPool commonPool() {
        return common;
    }

    public <T> T invoke(ForkJoinTask<T> task) {
        externalSubmit(task);
        return task.joinForPoolInvoke(this);
    }

    public void execute(ForkJoinTask<?> task) {
        externalSubmit(task);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        ForkJoinTask runnableExecuteAction;
        if (runnable instanceof ForkJoinTask) {
            runnableExecuteAction = (ForkJoinTask) runnable;
        } else {
            runnableExecuteAction = new ForkJoinTask.RunnableExecuteAction(runnable);
        }
        externalSubmit(runnableExecuteAction);
    }

    public <T> ForkJoinTask<T> submit(ForkJoinTask<T> task) {
        return externalSubmit(task);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> ForkJoinTask<T> submit(Callable<T> task) {
        return externalSubmit(new ForkJoinTask.AdaptedCallable(task));
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> ForkJoinTask<T> submit(Runnable task, T result) {
        return externalSubmit(new ForkJoinTask.AdaptedRunnable(task, result));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public ForkJoinTask<?> submit(Runnable runnable) {
        ForkJoinTask adaptedRunnableAction;
        if (runnable instanceof ForkJoinTask) {
            adaptedRunnableAction = (ForkJoinTask) runnable;
        } else {
            adaptedRunnableAction = new ForkJoinTask.AdaptedRunnableAction(runnable);
        }
        return externalSubmit(adaptedRunnableAction);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks) {
        ArrayList<Future<T>> futures = new ArrayList<>(tasks.size());
        try {
            for (Callable<T> t : tasks) {
                ForkJoinTask.AdaptedInterruptibleCallable adaptedInterruptibleCallable = new ForkJoinTask.AdaptedInterruptibleCallable(t);
                futures.add(adaptedInterruptibleCallable);
                externalSubmit(adaptedInterruptibleCallable);
            }
            for (int i = futures.size() - 1; i >= 0; i--) {
                ((ForkJoinTask) futures.get(i)).awaitPoolInvoke(this);
            }
            return futures;
        } catch (Throwable t2) {
            Iterator<Future<T>> it = futures.iterator();
            while (it.hasNext()) {
                Future<T> e = it.next();
                ForkJoinTask.cancelIgnoringExceptions(e);
            }
            throw t2;
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit) throws InterruptedException {
        long j;
        long nanos = unit.toNanos(timeout);
        ArrayList<Future<T>> futures = new ArrayList<>(tasks.size());
        try {
            for (Callable<T> t : tasks) {
                ForkJoinTask.AdaptedInterruptibleCallable adaptedInterruptibleCallable = new ForkJoinTask.AdaptedInterruptibleCallable(t);
                futures.add(adaptedInterruptibleCallable);
                externalSubmit(adaptedInterruptibleCallable);
            }
            long startTime = System.nanoTime();
            long ns = nanos;
            long j2 = 0;
            boolean timedOut = ns < 0;
            int i = futures.size() - 1;
            while (i >= 0) {
                Future<T> f = futures.get(i);
                if (f.isDone()) {
                    j = j2;
                } else if (!timedOut) {
                    ((ForkJoinTask) f).awaitPoolInvoke(this, ns);
                    long nanoTime = nanos - (System.nanoTime() - startTime);
                    ns = nanoTime;
                    j = 0;
                    if (nanoTime < 0) {
                        timedOut = true;
                    }
                } else {
                    ForkJoinTask.cancelIgnoringExceptions(f);
                    j = j2;
                }
                i--;
                j2 = j;
            }
            return futures;
        } catch (Throwable t2) {
            Iterator<Future<T>> it = futures.iterator();
            while (it.hasNext()) {
                Future<T> e = it.next();
                ForkJoinTask.cancelIgnoringExceptions(e);
            }
            throw t2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class InvokeAnyRoot<E> extends ForkJoinTask<E> {
        private static final long serialVersionUID = 2838392045355241008L;
        final AtomicInteger count;
        final ForkJoinPool pool;
        volatile E result;

        InvokeAnyRoot(int n, ForkJoinPool p) {
            this.pool = p;
            this.count = new AtomicInteger(n);
        }

        final void tryComplete(Callable<E> c) {
            boolean failed;
            Throwable ex = null;
            if (c == null || Thread.interrupted() || (this.pool != null && this.pool.mode < 0)) {
                failed = true;
            } else if (isDone()) {
                failed = false;
            } else {
                try {
                    complete(c.call());
                    failed = false;
                } catch (Throwable tx) {
                    ex = tx;
                    failed = true;
                }
            }
            if ((this.pool != null && this.pool.mode < 0) || (failed && this.count.getAndDecrement() <= 1)) {
                trySetThrown(ex != null ? ex : new CancellationException());
            }
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final boolean exec() {
            return false;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final E getRawResult() {
            return this.result;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final void setRawResult(E v) {
            this.result = v;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class InvokeAnyTask<E> extends ForkJoinTask<E> {
        private static final long serialVersionUID = 2838392045355241008L;
        final Callable<E> callable;
        final InvokeAnyRoot<E> root;
        volatile transient Thread runner;

        InvokeAnyTask(InvokeAnyRoot<E> root, Callable<E> callable) {
            this.root = root;
            this.callable = callable;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final boolean exec() {
            Thread.interrupted();
            this.runner = Thread.currentThread();
            this.root.tryComplete(this.callable);
            this.runner = null;
            Thread.interrupted();
            return true;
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

        @Override // java.util.concurrent.ForkJoinTask
        public final void setRawResult(E v) {
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final E getRawResult() {
            return null;
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws InterruptedException, ExecutionException {
        int size = collection.size();
        if (size <= 0) {
            throw new IllegalArgumentException();
        }
        InvokeAnyRoot invokeAnyRoot = new InvokeAnyRoot(size, this);
        ArrayList arrayList = new ArrayList(size);
        try {
            for (Callable<T> callable : collection) {
                if (callable == null) {
                    throw new NullPointerException();
                }
                InvokeAnyTask invokeAnyTask = new InvokeAnyTask(invokeAnyRoot, callable);
                arrayList.add(invokeAnyTask);
                externalSubmit(invokeAnyTask);
                if (invokeAnyRoot.isDone()) {
                    break;
                }
            }
            return (T) invokeAnyRoot.getForPoolInvoke(this);
        } finally {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ForkJoinTask.cancelIgnoringExceptions((InvokeAnyTask) it.next());
            }
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        int size = collection.size();
        if (size <= 0) {
            throw new IllegalArgumentException();
        }
        InvokeAnyRoot invokeAnyRoot = new InvokeAnyRoot(size, this);
        ArrayList arrayList = new ArrayList(size);
        try {
            for (Callable<T> callable : collection) {
                if (callable == null) {
                    throw new NullPointerException();
                }
                InvokeAnyTask invokeAnyTask = new InvokeAnyTask(invokeAnyRoot, callable);
                arrayList.add(invokeAnyTask);
                externalSubmit(invokeAnyTask);
                if (invokeAnyRoot.isDone()) {
                    break;
                }
            }
            return (T) invokeAnyRoot.getForPoolInvoke(this, nanos);
        } finally {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ForkJoinTask.cancelIgnoringExceptions((InvokeAnyTask) it.next());
            }
        }
    }

    public ForkJoinWorkerThreadFactory getFactory() {
        return this.factory;
    }

    public Thread.UncaughtExceptionHandler getUncaughtExceptionHandler() {
        return this.ueh;
    }

    public int getParallelism() {
        int par = this.mode & SMASK;
        if (par > 0) {
            return par;
        }
        return 1;
    }

    public static int getCommonPoolParallelism() {
        return COMMON_PARALLELISM;
    }

    public int getPoolSize() {
        return (this.mode & SMASK) + ((short) (this.ctl >>> 32));
    }

    public boolean getAsyncMode() {
        return (this.mode & 65536) != 0;
    }

    public int getRunningThreadCount() {
        VarHandle.acquireFence();
        int rc = 0;
        WorkQueue[] qs = this.queues;
        if (qs != null) {
            for (int i = 1; i < qs.length; i += 2) {
                WorkQueue q = qs[i];
                if (q != null && q.isApparentlyUnblocked()) {
                    rc++;
                }
            }
        }
        return rc;
    }

    public int getActiveThreadCount() {
        int r = (this.mode & SMASK) + ((int) (this.ctl >> 48));
        if (r <= 0) {
            return 0;
        }
        return r;
    }

    public boolean isQuiescent() {
        return canStop();
    }

    public long getStealCount() {
        long count = this.stealCount;
        WorkQueue[] qs = this.queues;
        if (qs != null) {
            for (int i = 1; i < qs.length; i += 2) {
                WorkQueue q = qs[i];
                if (q != null) {
                    count += q.nsteals & SP_MASK;
                }
            }
        }
        return count;
    }

    public long getQueuedTaskCount() {
        VarHandle.acquireFence();
        int count = 0;
        WorkQueue[] qs = this.queues;
        if (qs != null) {
            for (int i = 1; i < qs.length; i += 2) {
                WorkQueue q = qs[i];
                if (q != null) {
                    count += q.queueSize();
                }
            }
        }
        return count;
    }

    public int getQueuedSubmissionCount() {
        VarHandle.acquireFence();
        int count = 0;
        WorkQueue[] qs = this.queues;
        if (qs != null) {
            for (int i = 0; i < qs.length; i += 2) {
                WorkQueue q = qs[i];
                if (q != null) {
                    count += q.queueSize();
                }
            }
        }
        return count;
    }

    public boolean hasQueuedSubmissions() {
        VarHandle.acquireFence();
        WorkQueue[] qs = this.queues;
        if (qs != null) {
            for (int i = 0; i < qs.length; i += 2) {
                WorkQueue q = qs[i];
                if (q != null && !q.isEmpty()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ForkJoinTask<?> pollSubmission() {
        return pollScan(true);
    }

    protected int drainTasksTo(Collection<? super ForkJoinTask<?>> c) {
        int count = 0;
        while (true) {
            ForkJoinTask<?> t = pollScan(false);
            if (t != null) {
                c.add(t);
                count++;
            } else {
                return count;
            }
        }
    }

    public String toString() {
        long c;
        String level;
        long c2;
        int md = this.mode;
        long c3 = this.ctl;
        long st = this.stealCount;
        long qt = 0;
        long ss = 0;
        int rc = 0;
        WorkQueue[] qs = this.queues;
        if (qs == null) {
            c = c3;
        } else {
            int i = 0;
            while (i < qs.length) {
                WorkQueue q = qs[i];
                if (q == null) {
                    c2 = c3;
                } else {
                    int size = q.queueSize();
                    if ((i & 1) == 0) {
                        c2 = c3;
                        ss += size;
                    } else {
                        c2 = c3;
                        qt += size;
                        st += q.nsteals & SP_MASK;
                        if (q.isApparentlyUnblocked()) {
                            rc++;
                        }
                    }
                }
                i++;
                c3 = c2;
            }
            c = c3;
        }
        int pc = SMASK & md;
        int tc = ((short) (c >>> 32)) + pc;
        int ac = ((int) (c >> 48)) + pc;
        if (ac < 0) {
            ac = 0;
        }
        if ((TERMINATED & md) != 0) {
            level = "Terminated";
        } else if ((Integer.MIN_VALUE & md) != 0) {
            level = "Terminating";
        } else {
            level = (SHUTDOWN & md) != 0 ? "Shutting down" : "Running";
        }
        return super.toString() + "[" + level + ", parallelism = " + pc + ", size = " + tc + ", active = " + ac + ", running = " + rc + ", steals = " + st + ", tasks = " + qt + ", submissions = " + ss + "]";
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        checkPermission();
        if (this != common) {
            tryTerminate(false, true);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        checkPermission();
        if (this != common) {
            tryTerminate(true, true);
        }
        return Collections.emptyList();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return (this.mode & TERMINATED) != 0;
    }

    public boolean isTerminating() {
        return (this.mode & (-2113929216)) == Integer.MIN_VALUE;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return (this.mode & SHUTDOWN) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    @Override // java.util.concurrent.ExecutorService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean awaitTermination(long r12, java.util.concurrent.TimeUnit r14) throws java.lang.InterruptedException {
        /*
            r11 = this;
            long r0 = r14.toNanos(r12)
            r2 = 0
            java.util.concurrent.ForkJoinPool r3 = java.util.concurrent.ForkJoinPool.common
            r4 = 1
            if (r11 != r3) goto L2f
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            r5 = r3
            boolean r3 = r3 instanceof java.util.concurrent.ForkJoinWorkerThread
            if (r3 == 0) goto L22
            r3 = r5
            java.util.concurrent.ForkJoinWorkerThread r3 = (java.util.concurrent.ForkJoinWorkerThread) r3
            r6 = r3
            java.util.concurrent.ForkJoinPool r3 = r3.pool
            if (r3 != r11) goto L22
            java.util.concurrent.ForkJoinPool$WorkQueue r3 = r6.workQueue
            int r3 = r11.helpQuiescePool(r3, r0, r4)
            goto L26
        L22:
            int r3 = r11.externalHelpQuiescePool(r0, r4)
        L26:
            if (r3 < 0) goto L29
            goto L71
        L29:
            java.lang.InterruptedException r4 = new java.lang.InterruptedException
            r4.<init>()
            throw r4
        L2f:
            int r3 = r11.mode
            r5 = 33554432(0x2000000, float:9.403955E-38)
            r3 = r3 & r5
            r6 = 0
            if (r3 == 0) goto L39
            r3 = r4
            goto L3a
        L39:
            r3 = r6
        L3a:
            r2 = r3
            if (r3 != 0) goto L71
            java.util.concurrent.locks.ReentrantLock r3 = r11.registrationLock
            r7 = r3
            if (r3 == 0) goto L71
            r7.lock()
            java.util.concurrent.locks.Condition r3 = r11.termination     // Catch: java.lang.Throwable -> L6c
            r8 = r3
            if (r3 != 0) goto L51
            java.util.concurrent.locks.Condition r3 = r7.newCondition()     // Catch: java.lang.Throwable -> L6c
            r8 = r3
            r11.termination = r3     // Catch: java.lang.Throwable -> L6c
        L51:
            int r3 = r11.mode     // Catch: java.lang.Throwable -> L6c
            r3 = r3 & r5
            if (r3 == 0) goto L58
            r3 = r4
            goto L59
        L58:
            r3 = r6
        L59:
            r2 = r3
            if (r3 != 0) goto L68
            r9 = 0
            int r3 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r3 <= 0) goto L68
            long r9 = r8.awaitNanos(r0)     // Catch: java.lang.Throwable -> L6c
            r0 = r9
            goto L51
        L68:
            r7.unlock()
            goto L71
        L6c:
            r3 = move-exception
            r7.unlock()
            throw r3
        L71:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ForkJoinPool.awaitTermination(long, java.util.concurrent.TimeUnit):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean awaitQuiescence(long r7, java.util.concurrent.TimeUnit r9) {
        /*
            r6 = this;
            long r0 = r9.toNanos(r7)
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r3 = r2
            boolean r2 = r2 instanceof java.util.concurrent.ForkJoinWorkerThread
            r4 = 0
            if (r2 == 0) goto L1d
            r2 = r3
            java.util.concurrent.ForkJoinWorkerThread r2 = (java.util.concurrent.ForkJoinWorkerThread) r2
            r5 = r2
            java.util.concurrent.ForkJoinPool r2 = r2.pool
            if (r2 != r6) goto L1d
            java.util.concurrent.ForkJoinPool$WorkQueue r2 = r5.workQueue
            int r2 = r6.helpQuiescePool(r2, r0, r4)
            goto L21
        L1d:
            int r2 = r6.externalHelpQuiescePool(r0, r4)
        L21:
            if (r2 <= 0) goto L24
            r4 = 1
        L24:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ForkJoinPool.awaitQuiescence(long, java.util.concurrent.TimeUnit):boolean");
    }

    public static void managedBlock(ManagedBlocker blocker) throws InterruptedException {
        ForkJoinPool p;
        Thread t = Thread.currentThread();
        if ((t instanceof ForkJoinWorkerThread) && (p = ((ForkJoinWorkerThread) t).pool) != null) {
            p.compensatedBlock(blocker);
        } else {
            unmanagedBlock(blocker);
        }
    }

    private void compensatedBlock(ManagedBlocker blocker) throws InterruptedException {
        if (blocker == null) {
            throw new NullPointerException();
        }
        while (true) {
            long c = this.ctl;
            if (!blocker.isReleasable()) {
                int comp = tryCompensate(c);
                if (comp >= 0) {
                    long post = comp == 0 ? 0L : RC_UNIT;
                    try {
                        boolean done = blocker.block();
                        if (done) {
                            return;
                        }
                    } finally {
                        getAndAddCtl(post);
                    }
                }
            } else {
                return;
            }
        }
    }

    private static void unmanagedBlock(ManagedBlocker blocker) throws InterruptedException {
        if (blocker == null) {
            throw new NullPointerException();
        }
        while (!blocker.isReleasable() && !blocker.block()) {
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected <T> RunnableFuture<T> newTaskFor(Runnable runnable, T value) {
        return new ForkJoinTask.AdaptedRunnable(runnable, value);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected <T> RunnableFuture<T> newTaskFor(Callable<T> callable) {
        return new ForkJoinTask.AdaptedCallable(callable);
    }

    static {
        try {
            MethodHandles.Lookup l = MethodHandles.lookup();
            CTL = l.findVarHandle(ForkJoinPool.class, "ctl", Long.TYPE);
            MODE = l.findVarHandle(ForkJoinPool.class, "mode", Integer.TYPE);
            THREADIDS = l.findVarHandle(ForkJoinPool.class, "threadIds", Integer.TYPE);
            POOLIDS = l.findStaticVarHandle(ForkJoinPool.class, "poolIds", Integer.TYPE);
            int commonMaxSpares = 256;
            try {
                String p = System.getProperty("java.util.concurrent.ForkJoinPool.common.maximumSpares");
                if (p != null) {
                    commonMaxSpares = Integer.parseInt(p);
                }
            } catch (Exception e) {
            }
            COMMON_MAX_SPARES = commonMaxSpares;
            defaultForkJoinWorkerThreadFactory = new DefaultForkJoinWorkerThreadFactory();
            modifyThreadPermission = new RuntimePermission("modifyThread");
            ForkJoinPool tmp = (ForkJoinPool) AccessController.doPrivileged(new PrivilegedAction<ForkJoinPool>() { // from class: java.util.concurrent.ForkJoinPool.1
                @Override // java.security.PrivilegedAction
                public ForkJoinPool run() {
                    return new ForkJoinPool((byte) 0);
                }
            });
            common = tmp;
            COMMON_PARALLELISM = Math.max(common.mode & SMASK, 1);
        } catch (ReflectiveOperationException e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }
}
