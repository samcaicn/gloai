package com.yunke.enterprise.service.common.scheduler;
 class YkHandlerThread$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.scheduler.YkHandlerThread this$0;

    YkHandlerThread$1(com.yunke.enterprise.service.common.scheduler.YkHandlerThread p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetlock(this.this$0);
        try {
            if ((!com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetclosed(this.this$0)) && (com.yunke.enterprise.service.common.scheduler.YkHandlerThread.-$$Nest$fgetmessageQueue(this.this$0).isEmpty())) {
                this.this$0.mHandler.getLooper().quit();
                this.this$0.mHandler = 0;
            }
        } catch (com.yunke.enterprise.service.common.scheduler.YkHandlerThread v1_5) {
            throw v1_5;
        }
        return;
    }
}
