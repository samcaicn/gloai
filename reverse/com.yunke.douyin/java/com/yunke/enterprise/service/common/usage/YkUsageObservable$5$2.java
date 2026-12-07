package com.yunke.enterprise.service.common.usage;
 class YkUsageObservable$5$2 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.usage.YkUsageObservable$5 this$1;

    YkUsageObservable$5$2(com.yunke.enterprise.service.common.usage.YkUsageObservable$5 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void run()
    {
        com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$mnotifyOnScreenOff(this.this$1.this$0);
        com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmHandler(this.this$1.this$0).removeCallbacks(com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetcheckTask(this.this$1.this$0));
        com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$mreleaseCache(this.this$1.this$0);
        return;
    }
}
