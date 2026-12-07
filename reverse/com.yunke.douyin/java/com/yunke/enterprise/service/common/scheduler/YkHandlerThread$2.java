package com.yunke.enterprise.service.common.scheduler;
 class YkHandlerThread$2 extends android.os.Handler {
    final synthetic com.yunke.enterprise.service.common.scheduler.YkHandlerThread this$0;

    YkHandlerThread$2(com.yunke.enterprise.service.common.scheduler.YkHandlerThread p1, android.os.Looper p2, android.os.Handler$Callback p3)
    {
        this.this$0 = p1;
        super(p2, p3);
        return;
    }

    public void dispatchMessage(android.os.Message p4)
    {
        try {
            if (p4.getCallback() != com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetquitTask(this.this$0)) {
                com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetlock(this.this$0);
                com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fputisDispatching(this.this$0, 1);
                com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$monDispatchMessage(this.this$0, p4);
                super.dispatchMessage(p4);
                com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetlock(this.this$0);
                com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fputisDispatching(this.this$0, 0);
                com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$mcheckLooper(this.this$0);
            } else {
                super.dispatchMessage(p4);
            }
        } catch (com.yunke.enterprise.service.common.scheduler.YkHandlerThread v0_3) {
            throw v0_3;
        }
        return;
    }
}
