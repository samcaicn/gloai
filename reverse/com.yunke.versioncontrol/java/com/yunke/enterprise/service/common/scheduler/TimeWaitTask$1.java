package com.yunke.enterprise.service.common.scheduler;
 class TimeWaitTask$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.scheduler.TimeWaitTask this$0;
    final synthetic java.util.concurrent.CountDownLatch val$latch;
    final synthetic java.util.concurrent.atomic.AtomicInteger val$res;

    public TimeWaitTask$1(com.yunke.enterprise.service.common.scheduler.TimeWaitTask p1, java.util.concurrent.atomic.AtomicInteger p2, java.util.concurrent.CountDownLatch p3)
    {
        this.this$0 = p1;
        this.val$res = p2;
        this.val$latch = p3;
        return;
    }

    public void run()
    {
        try {
            com.yunke.enterprise.service.common.scheduler.TimeWaitTask.a(this.this$0).run();
            this.val$res.set(1);
            Throwable v0_6 = this.val$latch;
            v0_6.countDown();
            return;
        } catch (java.util.concurrent.CountDownLatch v1_1) {
            try {
                StringBuilder v4_1 = new StringBuilder(v0_6);
                v4_1.append(v1_1.getMessage());
                com.elvishew.xlog.XLog$Log.e("TimeWaitTask", v4_1.toString());
                this.val$res.set(-1);
                this.val$latch.countDown();
                return;
            } catch (Throwable v0_4) {
                this.val$res.set(-1);
                this.val$latch.countDown();
                throw v0_4;
            }
        }
    }
}
