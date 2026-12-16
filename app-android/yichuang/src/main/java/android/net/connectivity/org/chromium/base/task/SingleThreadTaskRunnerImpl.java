package android.net.connectivity.org.chromium.base.task;

import android.net.connectivity.org.jni_zero.JNINamespace;
import android.os.Handler;

@JNINamespace("base")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class SingleThreadTaskRunnerImpl extends TaskRunnerImpl implements SingleThreadTaskRunner {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Handler mHandler;

    public SingleThreadTaskRunnerImpl(Handler handler, int traits) {
        super(traits, "SingleThreadTaskRunnerImpl", 2);
        this.mHandler = handler;
    }

    @Override // android.net.connectivity.org.chromium.base.task.SingleThreadTaskRunner
    public boolean belongsToCurrentThread() {
        Boolean belongs = belongsToCurrentThreadInternal();
        return belongs != null ? belongs.booleanValue() : this.mHandler.getLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.net.connectivity.org.chromium.base.task.TaskRunnerImpl
    public void schedulePreNativeTask() {
        if (this.mHandler == null) {
            return;
        }
        this.mHandler.post(this.mRunPreNativeTaskClosure);
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskRunnerImpl
    protected boolean schedulePreNativeDelayedTask(Runnable task, long delay) {
        if (this.mHandler == null) {
            return false;
        }
        this.mHandler.postDelayed(task, delay);
        return true;
    }
}
