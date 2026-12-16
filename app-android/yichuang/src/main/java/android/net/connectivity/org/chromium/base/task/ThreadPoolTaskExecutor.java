package android.net.connectivity.org.chromium.base.task;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class ThreadPoolTaskExecutor implements TaskExecutor {
    private static final int TRAITS_COUNT = 6;
    private final TaskRunner[] mTraitsToRunnerMap = new TaskRunner[6];

    public ThreadPoolTaskExecutor() {
        for (int i = 0; i < 6; i++) {
            this.mTraitsToRunnerMap[i] = createTaskRunner(i + 0);
        }
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskExecutor
    public TaskRunner createTaskRunner(int taskTraits) {
        return new TaskRunnerImpl(taskTraits);
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskExecutor
    public SequencedTaskRunner createSequencedTaskRunner(int taskTraits) {
        return new SequencedTaskRunnerImpl(taskTraits);
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskExecutor
    public SingleThreadTaskRunner createSingleThreadTaskRunner(int taskTraits) {
        return new SingleThreadTaskRunnerImpl(null, taskTraits);
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskExecutor
    public void postDelayedTask(int taskTraits, Runnable task, long delay) {
        int index = taskTraits + 0;
        this.mTraitsToRunnerMap[index].postDelayedTask(task, delay);
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskExecutor
    public boolean canRunTaskImmediately(int traits) {
        return false;
    }
}
