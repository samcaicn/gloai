package com.yunke.enterprise.service.common.scheduler;
final class YkHandlerThread$BlockingRunnable implements java.lang.Runnable {
    private boolean mDone;
    private final Runnable mTask;
    final synthetic com.yunke.enterprise.service.common.scheduler.YkHandlerThread this$0;

    public YkHandlerThread$BlockingRunnable(com.yunke.enterprise.service.common.scheduler.YkHandlerThread p1, Runnable p2)
    {
        this.this$0 = p1;
        this.mTask = p2;
        return;
    }

    public boolean postAndWait(com.yunke.enterprise.service.common.scheduler.YkHandlerThread p6, long p7)
    {
        p6.post(this);
        com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetlock(this.this$0);
        try {
            if (p7 <= 0) {
                while ((!com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetclosed(this.this$0)) && (!this.mDone)) {
                    com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetlock(this.this$0).wait();
                }
            } else {
                long v2_1 = (android.os.SystemClock.uptimeMillis() + p7);
                while ((!com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetclosed(this.this$0)) && (!this.mDone)) {
                    long v7_8 = (v2_1 - android.os.SystemClock.uptimeMillis());
                    if (v7_8 > 0) {
                        com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetlock(this.this$0).wait(v7_8);
                    } else {
                        return 0;
                    }
                }
            }
        } catch (long v7_9) {
            throw v7_9;
        }
        return 1;
    }

    public void run()
    {
        try {
            this.mTask.run();
            com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetlock(this.this$0);
            try {
                this.mDone = 1;
                com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetlock(this.this$0).notifyAll();
                return;
            } catch (Throwable v0_6) {
                throw v0_6;
            }
        } catch (Throwable v1_2) {
            com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetlock(this.this$0);
            this.mDone = 1;
            com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetlock(this.this$0).notifyAll();
            throw v1_2;
        }
        this.mDone = 1;
        com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetlock(this.this$0).notifyAll();
        return;
    }
}
