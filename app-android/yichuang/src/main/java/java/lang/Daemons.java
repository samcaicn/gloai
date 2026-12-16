package java.lang;

import android.system.Os;
import android.system.OsConstants;
import dalvik.system.VMDebug;
import dalvik.system.VMRuntime;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.lang.ref.Cleaner;
import java.lang.ref.FinalizerReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import jdk.internal.ref.CleanerImpl;
import libcore.util.EmptyArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class Daemons {
    public static final String FD_OOM_MESSAGE = "Ignoring unexpected OOME in FinalizerDaemon";
    private static final int NANOS_PER_MILLI = 1000000;
    public static final String RQD_OOM_MESSAGE = "Ignoring unexpected OOME in ReferenceQueueDaemon";
    private static CountDownLatch zygoteStartLatch;
    private static long MAX_FINALIZE_NANOS = 120000000000L;
    private static final Daemon[] DAEMONS = {HeapTaskDaemon.INSTANCE, ReferenceQueueDaemon.INSTANCE, FinalizerDaemon.INSTANCE, FinalizerWatchdogDaemon.INSTANCE};
    private static boolean postZygoteFork = false;

    public static void start() {
        zygoteStartLatch = new CountDownLatch(DAEMONS.length);
        for (Daemon daemon : DAEMONS) {
            daemon.start();
        }
    }

    public static void startPostZygoteFork() {
        postZygoteFork = true;
        start();
    }

    public static void stop() {
        for (Daemon daemon : DAEMONS) {
            daemon.stop();
        }
    }

    private static void waitForDaemonStart() throws Exception {
        zygoteStartLatch.await();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static abstract class Daemon implements Runnable {
        private String name;
        private Thread thread;

        public abstract void runInternal();

        protected Daemon(String name) {
            this.name = name;
        }

        public synchronized void start() {
            startInternal();
        }

        public void startInternal() {
            if (this.thread != null) {
                throw new IllegalStateException("already running");
            }
            this.thread = new Thread(ThreadGroup.systemThreadGroup, this, this.name);
            this.thread.setDaemon(true);
            this.thread.setSystemDaemon(true);
            this.thread.start();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (Daemons.postZygoteFork) {
                VMRuntime.getRuntime();
                VMRuntime.setSystemDaemonThreadPriority();
            }
            Daemons.zygoteStartLatch.countDown();
            try {
                runInternal();
                Thread.currentThread().setPriority0(10);
            } catch (Throwable ex) {
                System.logE("Uncaught exception in system thread " + this.name, ex);
                throw ex;
            }
        }

        protected synchronized boolean isRunning() {
            return this.thread != null;
        }

        public synchronized void interrupt() {
            interrupt(this.thread);
        }

        public synchronized void interrupt(Thread thread) {
            if (thread == null) {
                throw new IllegalStateException("not running");
            }
            thread.interrupt();
        }

        public void stop() {
            Thread threadToStop;
            synchronized (this) {
                threadToStop = this.thread;
                this.thread = null;
            }
            if (threadToStop == null) {
                throw new IllegalStateException("not running");
            }
            interrupt(threadToStop);
            while (true) {
                try {
                    threadToStop.join();
                    return;
                } catch (InterruptedException e) {
                } catch (OutOfMemoryError e2) {
                }
            }
        }

        public synchronized StackTraceElement[] getStackTrace() {
            return this.thread != null ? this.thread.getStackTrace() : EmptyArray.STACK_TRACE_ELEMENT;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class ReferenceQueueDaemon extends Daemon {
        private static final ReferenceQueueDaemon INSTANCE = new ReferenceQueueDaemon();
        private final AtomicInteger progressCounter;

        ReferenceQueueDaemon() {
            super("ReferenceQueueDaemon");
            this.progressCounter = new AtomicInteger(0);
        }

        @Override // java.lang.Daemons.Daemon
        public void runInternal() {
            Reference<?> list;
            FinalizerWatchdogDaemon.INSTANCE.monitoringNeeded(2);
            FinalizerWatchdogDaemon.INSTANCE.resetTimeouts();
            while (isRunning()) {
                try {
                    synchronized (ReferenceQueue.class) {
                        if (ReferenceQueue.unenqueued == null) {
                            FinalizerWatchdogDaemon.INSTANCE.monitoringNotNeeded(2);
                            this.progressCounter.incrementAndGet();
                            do {
                                ReferenceQueue.class.wait();
                            } while (ReferenceQueue.unenqueued == null);
                            this.progressCounter.incrementAndGet();
                            FinalizerWatchdogDaemon.INSTANCE.monitoringNeeded(2);
                        }
                        list = ReferenceQueue.unenqueued;
                        ReferenceQueue.unenqueued = null;
                    }
                    ReferenceQueue.enqueuePending(list, this.progressCounter);
                    FinalizerWatchdogDaemon.INSTANCE.resetTimeouts();
                } catch (InterruptedException e) {
                } catch (OutOfMemoryError e2) {
                    System.logW(Daemons.RQD_OOM_MESSAGE);
                }
            }
        }

        Object currentlyProcessing() {
            return ReferenceQueue.getCurrentTarget();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public static class FinalizerDaemon extends Daemon {
        public volatile int exceptionLoggingState;
        private Object finalizingObject;
        private final AtomicInteger progressCounter;
        private final ReferenceQueue<Object> queue;
        private static final FinalizerDaemon INSTANCE = new FinalizerDaemon();
        public static int NONE = 0;
        public static int LOGGING = 1;
        public static int TIMED_OUT = 2;

        FinalizerDaemon() {
            super("FinalizerDaemon");
            this.queue = FinalizerReference.queue;
            this.progressCounter = new AtomicInteger(0);
            this.finalizingObject = null;
            this.exceptionLoggingState = NONE;
        }

        @Override // java.lang.Daemons.Daemon
        public void runInternal() {
            int localProgressCounter = this.progressCounter.get();
            FinalizerWatchdogDaemon.INSTANCE.monitoringNeeded(1);
            while (isRunning()) {
                try {
                    Object nextReference = this.queue.poll();
                    if (nextReference != null) {
                        localProgressCounter++;
                        this.progressCounter.lazySet(localProgressCounter);
                        processReference(nextReference);
                    } else {
                        this.finalizingObject = null;
                        FinalizerWatchdogDaemon.INSTANCE.monitoringNotNeeded(1);
                        int localProgressCounter2 = localProgressCounter + 1;
                        this.progressCounter.set(localProgressCounter2);
                        Object nextReference2 = this.queue.remove();
                        localProgressCounter = localProgressCounter2 + 1;
                        this.progressCounter.set(localProgressCounter);
                        FinalizerWatchdogDaemon.INSTANCE.monitoringNeeded(1);
                        processReference(nextReference2);
                    }
                } catch (InterruptedException e) {
                } catch (OutOfMemoryError e2) {
                    System.logW(Daemons.FD_OOM_MESSAGE);
                }
            }
        }

        private void processReference(Object ref) {
            if (ref instanceof FinalizerReference) {
                FinalizerReference finalizingReference = (FinalizerReference) ref;
                this.finalizingObject = finalizingReference.get();
                try {
                    doFinalize(finalizingReference);
                    return;
                } finally {
                    Reference.reachabilityFence(this.finalizingObject);
                }
            }
            if (ref instanceof Cleaner.Cleanable) {
                Cleaner.Cleanable cleanableReference = (Cleaner.Cleanable) ref;
                this.finalizingObject = cleanableReference;
                doClean(cleanableReference);
                return;
            }
            throw new AssertionError("Unknown class was placed into queue: " + ref);
        }

        private void doFinalize(FinalizerReference<?> reference) {
            FinalizerReference.remove(reference);
            Object object = reference.get();
            reference.clear();
            try {
                object.finalize();
            } catch (Throwable ex) {
                try {
                    this.exceptionLoggingState = LOGGING;
                    System.logE("Uncaught exception thrown by finalizer", ex);
                    if (this.exceptionLoggingState == TIMED_OUT) {
                        throw new AssertionError("Timed out logging finalizer exception", ex);
                    }
                } finally {
                    this.finalizingObject = null;
                    this.exceptionLoggingState = NONE;
                }
            }
        }

        private void doClean(Cleaner.Cleanable cleanable) {
            try {
                cleanable.clean();
            } finally {
                this.finalizingObject = null;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    private static class FinalizerWatchdogDaemon extends Daemon {
        static final int FINALIZER_DAEMON = 1;
        private static final FinalizerWatchdogDaemon INSTANCE = new FinalizerWatchdogDaemon();
        static final int RQ_DAEMON = 2;
        private static final int TOLERATED_REFERENCE_QUEUE_TIMEOUTS = 5;
        private static final VarHandle VH_ACTION;
        private static final AtomicInteger observedReferenceQueueTimeouts;
        private int activeWatchees;
        private long finalizerTimeoutNs;

        static {
            try {
                VH_ACTION = MethodHandles.privateLookupIn(CleanerImpl.PhantomCleanableRef.class, MethodHandles.lookup()).findVarHandle(CleanerImpl.PhantomCleanableRef.class, "action", Runnable.class);
                observedReferenceQueueTimeouts = new AtomicInteger(0);
            } catch (IllegalAccessException | NoSuchFieldException e) {
                throw new AssertionError("PhantomCleanableRef should have action field", e);
            }
        }

        FinalizerWatchdogDaemon() {
            super("FinalizerWatchdogDaemon");
            this.finalizerTimeoutNs = 0L;
        }

        void resetTimeouts() {
            observedReferenceQueueTimeouts.lazySet(0);
        }

        @Override // java.lang.Daemons.Daemon
        public void runInternal() {
            TimeoutException exception;
            while (isRunning()) {
                if (sleepUntilNeeded() && (exception = waitForProgress()) != null && !VMDebug.isDebuggerConnected()) {
                    timedOut(exception);
                    return;
                }
            }
        }

        private synchronized boolean sleepUntilNeeded() {
            while (this.activeWatchees == 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    return false;
                } catch (OutOfMemoryError e2) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void monitoringNotNeeded(int whichDaemon) {
            this.activeWatchees &= ~whichDaemon;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void monitoringNeeded(int whichDaemon) {
            int oldWatchees = this.activeWatchees;
            this.activeWatchees |= whichDaemon;
            if (oldWatchees == 0) {
                notify();
            }
        }

        private synchronized boolean isActive(int whichDaemon) {
            return (this.activeWatchees & whichDaemon) != 0;
        }

        private boolean sleepForNanos(long durationNanos) {
            long startNanos = System.nanoTime();
            while (true) {
                long elapsedNanos = System.nanoTime() - startNanos;
                long sleepNanos = durationNanos - elapsedNanos;
                if (sleepNanos <= 0) {
                    return true;
                }
                long sleepMillis = ((sleepNanos + 1000000) - 1) / 1000000;
                try {
                    Thread.sleep(sleepMillis);
                } catch (InterruptedException e) {
                    if (!isRunning()) {
                        return false;
                    }
                } catch (OutOfMemoryError e2) {
                    if (!isRunning()) {
                        return false;
                    }
                }
            }
        }

        private TimeoutException waitForProgress() {
            if (this.finalizerTimeoutNs == 0) {
                this.finalizerTimeoutNs = 120000000000L;
                Daemons.MAX_FINALIZE_NANOS = this.finalizerTimeoutNs;
            }
            int finalizerStartCount = FinalizerDaemon.INSTANCE.progressCounter.get();
            boolean monitorFinalizer = isActive(1);
            int refQueueStartCount = ReferenceQueueDaemon.INSTANCE.progressCounter.get();
            boolean monitorRefQueue = isActive(2);
            long startMillis = System.currentTimeMillis();
            long startNanos = System.nanoTime();
            int i = 1;
            while (i <= 5) {
                if (!sleepForNanos(this.finalizerTimeoutNs / 5)) {
                    return null;
                }
                if ((!monitorFinalizer || !isActive(1) || FinalizerDaemon.INSTANCE.progressCounter.get() != finalizerStartCount) && ((!monitorRefQueue || !isActive(2) || ReferenceQueueDaemon.INSTANCE.progressCounter.get() != refQueueStartCount) && i < 5)) {
                    sleepForNanos((this.finalizerTimeoutNs / 5) * (5 - i));
                    return null;
                }
                i++;
                refQueueStartCount = refQueueStartCount;
            }
            int refQueueStartCount2 = refQueueStartCount;
            if (monitorFinalizer && isActive(1) && FinalizerDaemon.INSTANCE.progressCounter.get() == finalizerStartCount) {
                if (FinalizerDaemon.INSTANCE.exceptionLoggingState == FinalizerDaemon.LOGGING) {
                    FinalizerDaemon.INSTANCE.exceptionLoggingState = FinalizerDaemon.TIMED_OUT;
                }
                Object finalizing = FinalizerDaemon.INSTANCE.finalizingObject;
                System.logE("Was finalizing " + finalizingObjectAsString(finalizing) + ", now finalizing " + finalizingObjectAsString(FinalizerDaemon.INSTANCE.finalizingObject));
                System.logE("Total elapsed millis: " + (System.currentTimeMillis() - startMillis));
                System.logE("Total elapsed nanos: " + (System.nanoTime() - startNanos));
                return finalizerTimeoutException(finalizing);
            }
            if (monitorRefQueue && isActive(2)) {
                if (ReferenceQueueDaemon.INSTANCE.progressCounter.get() == refQueueStartCount2) {
                    Object current = ReferenceQueueDaemon.INSTANCE.currentlyProcessing();
                    String currentTarget = current == null ? "unknown" : current.toString();
                    System.logE("ReferenceQueueDaemon timed out while targeting " + currentTarget + ". Total nanos: " + (System.nanoTime() - startNanos));
                    if (observedReferenceQueueTimeouts.incrementAndGet() > 5) {
                        return refQueueTimeoutException(currentTarget);
                    }
                }
            }
            return null;
        }

        private static TimeoutException finalizerTimeoutException(Object object) {
            if (object == null) {
                return new TimeoutException("Unknown finalizer timed out");
            }
            StringBuilder messageBuilder = new StringBuilder();
            if (object instanceof Cleaner.Cleanable) {
                messageBuilder.append((Object) VH_ACTION.get(object).getClass().getName());
            } else {
                messageBuilder.append(object.getClass().getName()).append(".finalize()");
            }
            messageBuilder.append(" timed out after ").append(VMRuntime.getRuntime().getFinalizerTimeoutMs() / 1000).append(" seconds");
            TimeoutException syntheticException = new TimeoutException(messageBuilder.toString());
            syntheticException.setStackTrace(FinalizerDaemon.INSTANCE.getStackTrace());
            return syntheticException;
        }

        private static String finalizingObjectAsString(Object obj) {
            if (obj == null) {
                return "unknown";
            }
            if (obj instanceof Cleaner.Cleanable) {
                return (Object) VH_ACTION.get(obj).toString();
            }
            return obj.toString();
        }

        private static TimeoutException refQueueTimeoutException(String target) {
            String message = "ReferenceQueueDaemon timed out while targeting " + target;
            return new TimeoutException(message);
        }

        private static void timedOut(TimeoutException exception) {
            try {
                Os.kill(Os.getpid(), OsConstants.SIGQUIT);
                Thread.sleep(5000L);
            } catch (Exception e) {
                System.logE("failed to send SIGQUIT", e);
            } catch (OutOfMemoryError e2) {
            }
            if (Thread.getUncaughtExceptionPreHandler() == null && Thread.getDefaultUncaughtExceptionHandler() == null) {
                System.logE(exception.getMessage(), exception);
                System.exit(2);
            }
            Thread.currentThread().dispatchUncaughtException(exception);
        }
    }

    public static void requestHeapTrim() {
        VMRuntime.getRuntime().requestHeapTrim();
    }

    public static void requestGC() {
        VMRuntime.getRuntime().requestConcurrentGC();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    private static class HeapTaskDaemon extends Daemon {
        private static final HeapTaskDaemon INSTANCE = new HeapTaskDaemon();

        HeapTaskDaemon() {
            super("HeapTaskDaemon");
        }

        @Override // java.lang.Daemons.Daemon
        public synchronized void interrupt(Thread thread) {
            VMRuntime.getRuntime().stopHeapTaskProcessor();
        }

        @Override // java.lang.Daemons.Daemon
        public void runInternal() {
            synchronized (this) {
                if (isRunning()) {
                    VMRuntime.getRuntime().startHeapTaskProcessor();
                }
            }
            VMRuntime.getRuntime().runHeapTasks();
        }
    }
}
