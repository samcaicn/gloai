package com.yunke.enterprise.service.common.scheduler;
 class SerialExecutor$3 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.scheduler.SerialExecutor this$0;
    final synthetic Runnable val$r;

    public SerialExecutor$3(com.yunke.enterprise.service.common.scheduler.SerialExecutor p1, Runnable p2)
    {
        this.this$0 = p1;
        this.val$r = p2;
        return;
    }

    public void run()
    {
        try {
            this.val$r.run();
            this.this$0.scheduleNext();
            return;
        } catch (Throwable v0_2) {
            this.this$0.scheduleNext();
            throw v0_2;
        }
    }
}
