package android.net.connectivity.org.chromium.base.task;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface TaskExecutor {
    boolean canRunTaskImmediately(int i);

    SequencedTaskRunner createSequencedTaskRunner(int i);

    SingleThreadTaskRunner createSingleThreadTaskRunner(int i);

    TaskRunner createTaskRunner(int i);

    void postDelayedTask(int i, Runnable runnable, long j);
}
