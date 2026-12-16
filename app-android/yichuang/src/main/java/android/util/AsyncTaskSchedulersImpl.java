package android.util;

import android.app.ActivityThread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public enum AsyncTaskSchedulersImpl implements IAsyncTaskSchedulers {
    INSTANCE;

    private static final String TAG = "OplusAsyncSchedulers";

    public ExecutorService ioScheduler() {
        return IoHolder.DEFAULT;
    }

    public ScheduledExecutorService singleScheduler() {
        return SingleHolder.DEFAULT;
    }

    public ScheduledExecutorService computeScheduler() {
        return ComputationHolder.DEFAULT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ScheduledExecutorService create(int coreSize, ThreadFactory factory) {
        ScheduledThreadPoolExecutor exec = new ScheduledThreadPoolExecutor(coreSize, factory);
        exec.setRemoveOnCancelPolicy(true);
        return Executors.unconfigurableScheduledExecutorService(exec);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static final class SingleHolder {
        private static final ThreadFactory SINGLE_THREAD_FACTORY = new AsyncThreadFactory("SinglePool", 5);
        static final ScheduledExecutorService DEFAULT = AsyncTaskSchedulersImpl.create(1, SINGLE_THREAD_FACTORY);

        private SingleHolder() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static final class ComputationHolder {
        private static final ThreadFactory COMPUTATION_THREAD_FACTORY = new AsyncThreadFactory("ComputePool", 5);
        static final ScheduledExecutorService DEFAULT = AsyncTaskSchedulersImpl.create(Runtime.getRuntime().availableProcessors(), COMPUTATION_THREAD_FACTORY);

        private ComputationHolder() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static final class IoHolder {
        private static final ExecutorService DEFAULT;
        private static final ThreadFactory IO_THREAD_FACTORY = new AsyncThreadFactory("CachedPool", 5);
        private static final long KEEP_ALIVE_TIME_SEC = 40;
        private static final int MAX_IO_PARALLEL_TASK = 128;
        private static final int MIN_IO_CORE_SIZE = 2;

        private IoHolder() {
        }

        static {
            ThreadPoolExecutor executor = new ThreadPoolExecutor(2, 128, KEEP_ALIVE_TIME_SEC, TimeUnit.SECONDS, new SynchronousQueue(), IO_THREAD_FACTORY, new RejectedHandler("I/O"));
            if (!ActivityThread.isSystem()) {
                executor.allowCoreThreadTimeOut(true);
            }
            DEFAULT = Executors.unconfigurableExecutorService(executor);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class RejectedHandler implements RejectedExecutionHandler {
        private static final int BACKUP_POOL_SIZE = 2;
        private static final long KEEP_ALIVE_SECONDS = 3;
        private static ThreadPoolExecutor sBackupExecutor;
        private final String mRejectWarningMsg;

        public RejectedHandler(String poolName) {
            this.mRejectWarningMsg = "Exceeded " + poolName + " pool size !!!";
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
            Log.w(AsyncTaskSchedulersImpl.TAG, this.mRejectWarningMsg);
            synchronized (RejectedHandler.class) {
                if (sBackupExecutor == null) {
                    sBackupExecutor = new ThreadPoolExecutor(2, 2, KEEP_ALIVE_SECONDS, TimeUnit.SECONDS, new LinkedBlockingQueue(), new AsyncThreadFactory("backup", 5));
                    sBackupExecutor.allowCoreThreadTimeOut(true);
                }
                sBackupExecutor.execute(r);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class AsyncThreadFactory extends AtomicLong implements ThreadFactory {
        private final String mPrefix;
        private final int mPriority;

        public AsyncThreadFactory(String prefix, int priority) {
            this.mPrefix = prefix;
            this.mPriority = priority;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r) {
            Thread t = new Thread(r, this.mPrefix + '-' + incrementAndGet());
            t.setPriority(this.mPriority);
            t.setDaemon(true);
            return t;
        }
    }
}
