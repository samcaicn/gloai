package com.yunke.enterprise.service.common.usage;
 class YkUsageObservable$2 implements java.lang.Runnable {
    final synthetic com.yunke.enterprise.service.common.usage.YkUsageObservable this$0;
    final synthetic com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver val$n;

    YkUsageObservable$2(com.yunke.enterprise.service.common.usage.YkUsageObservable p1, com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver p2)
    {
        this.this$0 = p1;
        this.val$n = p2;
        return;
    }

    public void run()
    {
        com.yunke.enterprise.service.common.usage.YkUsageObservable v0_10 = com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmCompItems(this.this$0).iterator();
        while (v0_10.hasNext()) {
            if (((com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver) v0_10.next()) == this.val$n) {
                return;
            }
        }
        com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmCompItems(this.this$0).add(this.val$n);
        if ((com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmCompItems(this.this$0).size() == 1) && (com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmPkgItems(this.this$0).isEmpty())) {
            com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$mcheckRunState(this.this$0, 1);
        }
        return;
    }
}
