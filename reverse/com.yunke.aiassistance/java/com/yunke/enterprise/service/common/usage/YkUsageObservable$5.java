package com.yunke.enterprise.service.common.usage;
 class YkUsageObservable$5 extends android.content.BroadcastReceiver {
    final synthetic com.yunke.enterprise.service.common.usage.YkUsageObservable this$0;

    YkUsageObservable$5(com.yunke.enterprise.service.common.usage.YkUsageObservable p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onReceive(android.content.Context p1, android.content.Intent p2)
    {
        com.yunke.enterprise.service.common.scheduler.YkHandlerThread v1_0 = p2.getAction();
        v1_0.hashCode();
        if (v1_0.equals("android.intent.action.SCREEN_OFF")) {
            com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmHandler(this.this$0).post(new com.yunke.enterprise.service.common.usage.YkUsageObservable$5$2(this));
            return;
        } else {
            if (v1_0.equals("android.intent.action.SCREEN_ON")) {
                com.yunke.enterprise.service.common.usage.YkUsageObservable.-$$Nest$fgetmHandler(this.this$0).post(new com.yunke.enterprise.service.common.usage.YkUsageObservable$5$1(this));
                return;
            } else {
                return;
            }
        }
    }
}
