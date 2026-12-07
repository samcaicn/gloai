package com.yunke.enterprise.service.common.usage;
 class YkUsageObservable$CheckTask implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.usage.YkUsageObservable this$0;

    private YkUsageObservable$CheckTask(com.yunke.enterprise.service.common.usage.YkUsageObservable p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic YkUsageObservable$CheckTask(com.yunke.enterprise.service.common.usage.YkUsageObservable p1, com.yunke.enterprise.service.common.usage.YkUsageObservable$CheckTask-IA p2)
    {
        this(p1);
        return;
    }

    public void run()
    {
        com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$mnotifyEvent(this.this$0);
        return;
    }

    public void setState(boolean p1)
    {
        return;
    }
}
