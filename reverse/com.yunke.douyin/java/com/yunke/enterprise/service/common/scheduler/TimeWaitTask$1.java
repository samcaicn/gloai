package com.yunke.enterprise.service.common.scheduler;
 class TimeWaitTask$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.scheduler.TimeWaitTask this$0;
    final synthetic java.util.concurrent.CountDownLatch val$latch;
    final synthetic java.util.concurrent.atomic.AtomicInteger val$res;

    TimeWaitTask$1(com.yunke.enterprise.service.common.scheduler.TimeWaitTask p1, java.util.concurrent.atomic.AtomicInteger p2, java.util.concurrent.CountDownLatch p3)
    {
        this.this$0 = p1;
        this.val$res = p2;
        this.val$latch = p3;
        return;
    }

    public void run()
    {
        try {
            com.yunke.enterprise.service.common.scheduler.TimeWaitTask.-$$Nest$fgetrunnable(this.this$0).run();
            Throwable v0_6 = this.val$res;
            v0_6.set(1);
        } catch (java.util.concurrent.CountDownLatch v1_5) {
            try {
                com.elvishew.xlog.XLog$Log.e("TimeWaitTask", new StringBuilder(v0_6).append(v1_5.getMessage()).toString());
                this.val$res.set(-1);
            } catch (Throwable v0_4) {
                this.val$res.set(-1);
                this.val$latch.countDown();
                throw v0_4;
            }
        }
        this.val$latch.countDown();
        return;
    }
}
