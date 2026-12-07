package com.yunke.enterprise.service.common.scheduler;
 class ExecThread$2 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.scheduler.ExecThread this$0;
    final synthetic Runnable val$task;

    public ExecThread$2(com.yunke.enterprise.service.common.scheduler.ExecThread p1, Runnable p2)
    {
        this.this$0 = p1;
        this.val$task = p2;
        return;
    }

    public void run()
    {
        try {
            this.val$task.run();
            try {
                com.yunke.enterprise.service.common.scheduler.ExecThread v1_0 = this.this$0;
                com.yunke.enterprise.service.common.scheduler.ExecThread.c(v1_0, (com.yunke.enterprise.service.common.scheduler.ExecThread.a(v1_0) - 1));
            } catch (com.yunke.enterprise.service.common.scheduler.ExecThread v1_6) {
                throw v1_6;
            }
            if (com.yunke.enterprise.service.common.scheduler.ExecThread.a(this.this$0) == 0) {
                com.yunke.enterprise.service.common.scheduler.ExecThread.b(this.this$0).shutdown();
                com.yunke.enterprise.service.common.scheduler.ExecThread.d(this.this$0);
            }
            return;
        } catch (Throwable v0_2) {
            com.yunke.enterprise.service.common.scheduler.ExecThread v2_7 = this.this$0;
            com.yunke.enterprise.service.common.scheduler.ExecThread.c(v2_7, (com.yunke.enterprise.service.common.scheduler.ExecThread.a(v2_7) - 1));
            if (com.yunke.enterprise.service.common.scheduler.ExecThread.a(this.this$0) == 0) {
                com.yunke.enterprise.service.common.scheduler.ExecThread.b(this.this$0).shutdown();
                com.yunke.enterprise.service.common.scheduler.ExecThread.d(this.this$0);
            }
            throw v0_2;
        }
    }
}
