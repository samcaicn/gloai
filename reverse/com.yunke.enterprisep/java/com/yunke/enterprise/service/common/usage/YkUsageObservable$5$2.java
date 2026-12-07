package com.yunke.enterprise.service.common.usage;
 class YkUsageObservable$5$2 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.usage.YkUsageObservable$5 this$1;

    public YkUsageObservable$5$2(com.yunke.enterprise.service.common.usage.YkUsageObservable$5 p1)
    {
        this.this$1 = p1;
        return;
    }

    public void run()
    {
        com.yunke.enterprise.service.common.usage.YkUsageObservable.i(this.this$1.this$0);
        com.yunke.enterprise.service.common.usage.YkUsageObservable.c(this.this$1.this$0).removeCallbacks(com.yunke.enterprise.service.common.usage.YkUsageObservable.a(this.this$1.this$0));
        com.yunke.enterprise.service.common.usage.YkUsageObservable.j(this.this$1.this$0);
        return;
    }
}
