package com.yunke.enterprise.service.common.scheduler;
 class ExecThread$2 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.scheduler.ExecThread this$0;
    final synthetic Runnable val$task;

    ExecThread$2(com.yunke.enterprise.service.common.scheduler.ExecThread p1, Runnable p2)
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
                com.yunke.enterprise.service.common.scheduler.ExecThread v2_0 = this.this$0;
                com.yunke.enterprise.service.common.scheduler.ExecThread.-$$Nest$fputcounter(v2_0, (com.yunke.enterprise.service.common.scheduler.ExecThread.-$$Nest$fgetcounter(v2_0) - 1));
            } catch (Throwable v0_2) {
                throw v0_2;
            }
            if (com.yunke.enterprise.service.common.scheduler.ExecThread.-$$Nest$fgetcounter(this.this$0) == 0) {
                com.yunke.enterprise.service.common.scheduler.ExecThread.-$$Nest$fgetservice(this.this$0).shutdown();
                com.yunke.enterprise.service.common.scheduler.ExecThread.-$$Nest$fputservice(this.this$0, 0);
            }
            return;
        } catch (Throwable v1_1) {
            com.yunke.enterprise.service.common.scheduler.ExecThread v3_7 = this.this$0;
            com.yunke.enterprise.service.common.scheduler.ExecThread.-$$Nest$fputcounter(v3_7, (com.yunke.enterprise.service.common.scheduler.ExecThread.-$$Nest$fgetcounter(v3_7) - 1));
            if (com.yunke.enterprise.service.common.scheduler.ExecThread.-$$Nest$fgetcounter(this.this$0) == 0) {
                com.yunke.enterprise.service.common.scheduler.ExecThread.-$$Nest$fgetservice(this.this$0).shutdown();
                com.yunke.enterprise.service.common.scheduler.ExecThread.-$$Nest$fputservice(this.this$0, 0);
            }
            throw v1_1;
        }
    }
}
