package com.ttnet.org.chromium.base.task;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class SerialExecutor implements Executor {
    Runnable mActive;
    final ArrayDeque<Runnable> mTasks = new ArrayDeque<>();

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.mTasks.offer(new Runnable(this, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite")) { // from class: com.ttnet.org.chromium.base.task.SerialExecutor.1
            final /* synthetic */ SerialExecutor this$0;
            final /* synthetic */ Runnable val$r;

            {
                Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(r4, Runnable.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$r = runnable2;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.val$r.run();
                } finally {
                    this.this$0.scheduleNext();
                }
            }
        });
        if (this.mActive == null) {
            scheduleNext();
        }
    }

    public synchronized void scheduleNext() {
        Runnable runnable = (Runnable) ZeusTransformUtils.preCheckCast(this.mTasks.poll(), Runnable.class, "com.byted.broadcast.lite");
        this.mActive = runnable;
        if (runnable != null) {
            AsyncTask.THREAD_POOL_EXECUTOR.execute(this.mActive);
        }
    }
}
