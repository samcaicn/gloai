package com.yunke.enterprise.service.common.usage;
 class YkUsageObservable$5$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.usage.YkUsageObservable$5 this$1;

    YkUsageObservable$5$1(com.yunke.enterprise.service.common.usage.YkUsageObservable$5 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void run()
    {
        if (com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmRunning(this.this$1.this$0)) {
            com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmHandler(this.this$1.this$0).post(com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetcheckTask(this.this$1.this$0));
        }
        return;
    }
}
