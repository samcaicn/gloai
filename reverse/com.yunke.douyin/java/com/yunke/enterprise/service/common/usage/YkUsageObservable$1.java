package com.yunke.enterprise.service.common.usage;
 class YkUsageObservable$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.usage.YkUsageObservable this$0;
    final synthetic com.yunke.enterprise.service.common.usage.YkUsageObserver$PackageObserver val$m;

    YkUsageObservable$1(com.yunke.enterprise.service.common.usage.YkUsageObservable p1, com.yunke.enterprise.service.common.usage.YkUsageObserver$PackageObserver p2)
    {
        this.this$0 = p1;
        this.val$m = p2;
        return;
    }

    public void run()
    {
        com.yunke.enterprise.service.common.usage.YkUsageObservable v0_14 = com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmPkgItems(this.this$0).iterator();
        while (v0_14.hasNext()) {
            if (((com.yunke.enterprise.service.common.usage.YkUsageObserver$PackageObserver) v0_14.next()) == this.val$m) {
                return;
            }
        }
        if (!this.val$m.isHighPriority()) {
            com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmPkgItems(this.this$0).add(this.val$m);
        } else {
            com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmPkgItems(this.this$0).add(0, this.val$m);
        }
        if ((com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmPkgItems(this.this$0).size() == 1) && (com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmCompItems(this.this$0).isEmpty())) {
            com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$mcheckRunState(this.this$0, 1);
        }
        return;
    }
}
