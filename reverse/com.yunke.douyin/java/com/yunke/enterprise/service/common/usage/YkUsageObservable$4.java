package com.yunke.enterprise.service.common.usage;
 class YkUsageObservable$4 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.usage.YkUsageObservable this$0;
    final synthetic com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver val$m;

    YkUsageObservable$4(com.yunke.enterprise.service.common.usage.YkUsageObservable p1, com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver p2)
    {
        this.this$0 = p1;
        this.val$m = p2;
        return;
    }

    public void run()
    {
        if (com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmCompItems(this.this$0).remove(this.val$m)) {
            if (!com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$misStart(this.this$0)) {
                com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$mcheckRunState(this.this$0, 0);
            }
            return;
        } else {
            return;
        }
    }
}
