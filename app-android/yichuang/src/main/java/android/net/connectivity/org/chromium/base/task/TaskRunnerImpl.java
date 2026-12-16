package android.net.connectivity.org.chromium.base.task;

import android.net.connectivity.org.chromium.base.TraceEvent;
import android.net.connectivity.org.jni_zero.JNINamespace;
import android.os.Process;
import android.util.Pair;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

@JNINamespace("base")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class TaskRunnerImpl implements TaskRunner {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private boolean mDidOneTimeInitialization;
    private volatile long mNativeTaskRunnerAndroid;
    private List<Pair<Runnable, Long>> mPreNativeDelayedTasks;
    private final Object mPreNativeTaskLock;
    private LinkedList<Runnable> mPreNativeTasks;
    protected final Runnable mRunPreNativeTaskClosure;
    private final int mTaskRunnerType;
    private final int mTaskTraits;
    private final String mTraceEvent;
    private static final ReferenceQueue<Object> sQueue = new ReferenceQueue<>();
    private static final Set<TaskRunnerCleaner> sCleaners = new HashSet();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface Natives {
        boolean belongsToCurrentThread(long j);

        void destroy(long j);

        long init(int i, int i2);

        void postDelayedTask(long j, Runnable runnable, long j2, String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int clearTaskQueueForTesting() {
        int taskCount = 0;
        synchronized (this.mPreNativeTaskLock) {
            if (this.mPreNativeTasks != null) {
                taskCount = this.mPreNativeTasks.size() + this.mPreNativeDelayedTasks.size();
                this.mPreNativeTasks.clear();
                this.mPreNativeDelayedTasks.clear();
            }
        }
        return taskCount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class TaskRunnerCleaner extends WeakReference<TaskRunnerImpl> {
        final long mNativePtr;

        TaskRunnerCleaner(TaskRunnerImpl runner) {
            super(runner, TaskRunnerImpl.sQueue);
            this.mNativePtr = runner.mNativeTaskRunnerAndroid;
        }

        void destroy() {
            TaskRunnerImplJni.get().destroy(this.mNativePtr);
        }
    }

    private static void destroyGarbageCollectedTaskRunners() {
        while (true) {
            TaskRunnerCleaner cleaner = (TaskRunnerCleaner) sQueue.poll();
            if (cleaner == null) {
                return;
            }
            cleaner.destroy();
            synchronized (sCleaners) {
                sCleaners.remove(cleaner);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TaskRunnerImpl(int traits) {
        this(traits, "TaskRunnerImpl", 0);
        destroyGarbageCollectedTaskRunners();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TaskRunnerImpl(int traits, String traceCategory, int taskRunnerType) {
        this.mRunPreNativeTaskClosure = new Runnable() { // from class: android.net.connectivity.org.chromium.base.task.TaskRunnerImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TaskRunnerImpl.this.runPreNativeTask();
            }
        };
        this.mPreNativeTaskLock = new Object();
        this.mTaskTraits = traits;
        this.mTraceEvent = traceCategory + ".PreNativeTask.run";
        this.mTaskRunnerType = taskRunnerType;
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskRunner
    public void postTask(Runnable task) {
        postDelayedTask(task, 0L);
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskRunner
    public void postDelayedTask(Runnable task, long delay) {
        if (this.mNativeTaskRunnerAndroid != 0) {
            TaskRunnerImplJni.get().postDelayedTask(this.mNativeTaskRunnerAndroid, task, delay, task.getClass().getName());
            return;
        }
        synchronized (this.mPreNativeTaskLock) {
            oneTimeInitialization();
            if (this.mNativeTaskRunnerAndroid != 0) {
                TaskRunnerImplJni.get().postDelayedTask(this.mNativeTaskRunnerAndroid, task, delay, task.getClass().getName());
                return;
            }
            if (delay == 0) {
                this.mPreNativeTasks.add(task);
                schedulePreNativeTask();
            } else if (!schedulePreNativeDelayedTask(task, delay)) {
                Pair<Runnable, Long> preNativeDelayedTask = new Pair<>(task, Long.valueOf(delay));
                this.mPreNativeDelayedTasks.add(preNativeDelayedTask);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Boolean belongsToCurrentThreadInternal() {
        synchronized (this.mPreNativeTaskLock) {
            oneTimeInitialization();
        }
        if (this.mNativeTaskRunnerAndroid == 0) {
            return null;
        }
        return Boolean.valueOf(TaskRunnerImplJni.get().belongsToCurrentThread(this.mNativeTaskRunnerAndroid));
    }

    private void oneTimeInitialization() {
        if (this.mDidOneTimeInitialization) {
            return;
        }
        this.mDidOneTimeInitialization = true;
        if (!PostTask.registerPreNativeTaskRunner(this)) {
            initNativeTaskRunner();
        } else {
            this.mPreNativeTasks = new LinkedList<>();
            this.mPreNativeDelayedTasks = new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void schedulePreNativeTask() {
        PostTask.getPrenativeThreadPoolExecutor().execute(this.mRunPreNativeTaskClosure);
    }

    protected boolean schedulePreNativeDelayedTask(Runnable task, long delay) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void runPreNativeTask() {
        TraceEvent te = TraceEvent.scoped(this.mTraceEvent);
        try {
            synchronized (this.mPreNativeTaskLock) {
                if (this.mPreNativeTasks != null) {
                    Runnable task = this.mPreNativeTasks.poll();
                    switch (this.mTaskTraits) {
                        case 0:
                        case 1:
                            Process.setThreadPriority(10);
                            break;
                        case 2:
                        case 3:
                            Process.setThreadPriority(0);
                            break;
                        case 4:
                        case 5:
                            Process.setThreadPriority(-1);
                            break;
                    }
                    task.run();
                    if (te != null) {
                        te.close();
                        return;
                    }
                    return;
                }
                if (te != null) {
                    te.close();
                }
            }
        } catch (Throwable th) {
            if (te != null) {
                try {
                    te.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void initNativeTaskRunner() {
        long nativeTaskRunnerAndroid = TaskRunnerImplJni.get().init(this.mTaskRunnerType, this.mTaskTraits);
        synchronized (this.mPreNativeTaskLock) {
            if (this.mPreNativeTasks != null) {
                Iterator<Runnable> it = this.mPreNativeTasks.iterator();
                while (it.hasNext()) {
                    Runnable task = it.next();
                    TaskRunnerImplJni.get().postDelayedTask(nativeTaskRunnerAndroid, task, 0L, task.getClass().getName());
                }
                this.mPreNativeTasks = null;
            }
            if (this.mPreNativeDelayedTasks != null) {
                for (Pair<Runnable, Long> task2 : this.mPreNativeDelayedTasks) {
                    TaskRunnerImplJni.get().postDelayedTask(nativeTaskRunnerAndroid, (Runnable) task2.first, ((Long) task2.second).longValue(), task2.getClass().getName());
                }
                this.mPreNativeDelayedTasks = null;
            }
            this.mNativeTaskRunnerAndroid = nativeTaskRunnerAndroid;
        }
        synchronized (sCleaners) {
            sCleaners.add(new TaskRunnerCleaner(this));
        }
        destroyGarbageCollectedTaskRunners();
    }
}
