package com.ttnet.org.chromium.base.task;

import android.view.Choreographer;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ChoreographerTaskRunner implements SingleThreadTaskRunner {
    private final Choreographer mChoreographer;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ChoreographerTaskRunner(Choreographer choreographer) {
        this.mChoreographer = choreographer;
    }

    @Override // com.ttnet.org.chromium.base.task.SingleThreadTaskRunner
    public boolean belongsToCurrentThread() {
        try {
            return this.mChoreographer == Choreographer.getInstance();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    @Override // com.ttnet.org.chromium.base.task.TaskRunner
    public void destroy() {
    }

    @Override // com.ttnet.org.chromium.base.task.TaskRunner
    public void disableLifetimeCheck() {
    }

    @Override // com.ttnet.org.chromium.base.task.TaskRunner
    public void initNativeTaskRunner() {
    }

    @Override // com.ttnet.org.chromium.base.task.TaskRunner
    public void postDelayedTask(Runnable runnable, long j) {
        this.mChoreographer.postFrameCallbackDelayed(new Choreographer.FrameCallback(this, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite")) { // from class: com.ttnet.org.chromium.base.task.ChoreographerTaskRunner.2
            final /* synthetic */ ChoreographerTaskRunner this$0;
            final /* synthetic */ Runnable val$task;

            {
                Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(r4, Runnable.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$task = runnable2;
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j2) {
                this.val$task.run();
            }
        }, j);
    }

    @Override // com.ttnet.org.chromium.base.task.TaskRunner
    public void postTask(Runnable runnable) {
        this.mChoreographer.postFrameCallback(new Choreographer.FrameCallback(this, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite")) { // from class: com.ttnet.org.chromium.base.task.ChoreographerTaskRunner.1
            final /* synthetic */ ChoreographerTaskRunner this$0;
            final /* synthetic */ Runnable val$task;

            {
                Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(r4, Runnable.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$task = runnable2;
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                this.val$task.run();
            }
        });
    }
}
