package com.yunke.enterprise.service.common.usage;
 class YkCompChangedMonitor$Monitor extends com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver {
    final synthetic com.yunke.enterprise.service.common.usage.YkCompChangedMonitor this$0;

    private YkCompChangedMonitor$Monitor(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic YkCompChangedMonitor$Monitor(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p1, com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$Monitor-IA p2)
    {
        this(p1);
        return;
    }

    synthetic void lambda$onChange$0$com-yunke-enterprise-service-common-usage-YkCompChangedMonitor$Monitor()
    {
        com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$CompOnTopListener v0_7 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopComp(com.yunke.enterprise.service.common.AppEnv.getContext());
        com.elvishew.xlog.XLog$Log.i("WeChatCompMonitor", new StringBuilder("onChange current top: ").append(v0_7).toString());
        if (com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.-$$Nest$fgetmComps(this.this$0).contains(v0_7)) {
            com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.-$$Nest$fgetmComps(this.this$0).clear();
            com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.-$$Nest$mstopMonitor(this.this$0);
            com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.-$$Nest$fputexecuting(this.this$0, 0);
            com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.-$$Nest$fgethandler(this.this$0).removeMessages(1);
            com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.-$$Nest$fgetlistener(this.this$0).onSuccess();
        }
        return;
    }

    public void onChange(android.content.ComponentName p1, android.content.ComponentName p2)
    {
        super.onChange(p1, p2);
        if (com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.-$$Nest$fgetmComps(this.this$0).contains(p2)) {
            com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.-$$Nest$fgethandler(this.this$0).post(new com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$Monitor$$ExternalSyntheticLambda0(this));
            return;
        } else {
            return;
        }
    }
}
