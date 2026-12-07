package com.yunke.enterprise.service.common.usage;
 class YkUsageObservable$3 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.usage.YkUsageObservable this$0;
    final synthetic com.yunke.enterprise.service.common.usage.YkUsageObserver$PackageObserver val$m;

    YkUsageObservable$3(com.yunke.enterprise.service.common.usage.YkUsageObservable p1, com.yunke.enterprise.service.common.usage.YkUsageObserver$PackageObserver p2)
    {
        this.this$0 = p1;
        this.val$m = p2;
        return;
    }

    public void run()
    {
        if (com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmPkgItems(this.this$0).remove(this.val$m)) {
            if (!com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$misStart(this.this$0)) {
                com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$mcheckRunState(this.this$0, 0);
            }
            return;
        } else {
            return;
        }
    }
}
