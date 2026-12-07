package com.yunke.enterprise.service.common.scheduler;
 class TimeWaitTask$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.scheduler.TimeWaitTask this$0;
    final synthetic java.util.concurrent.atomic.AtomicInteger val$res;

    public TimeWaitTask$1(com.yunke.enterprise.service.common.scheduler.TimeWaitTask p1, java.util.concurrent.atomic.AtomicInteger p2)
    {
        this.this$0 = p1;
        this.val$res = p2;
        return;
    }

    public void run()
    {
        try {
            com.yunke.enterprise.service.common.scheduler.TimeWaitTask.a(this.this$0).run();
            Throwable v0_2 = this.this$0;
            com.yunke.enterprise.service.common.scheduler.TimeWaitTask v1_1 = this.val$res;
            int v2 = 1;
        } catch (com.yunke.enterprise.service.common.scheduler.TimeWaitTask v1_4) {
            v2 = -1;
            try {
                StringBuilder v4_1 = new StringBuilder(v0_2);
                v4_1.append(v1_4.getMessage());
                com.elvishew.xlog.XLog$Log.e("TimeWaitTask", v4_1.toString());
                v0_2 = this.this$0;
                v1_1 = this.val$res;
            } catch (Throwable v0_3) {
                com.yunke.enterprise.service.common.scheduler.TimeWaitTask.b(this.this$0, this.val$res, -1);
                throw v0_3;
            }
        }
        com.yunke.enterprise.service.common.scheduler.TimeWaitTask.b(v0_2, v1_1, v2);
        return;
    }
}
