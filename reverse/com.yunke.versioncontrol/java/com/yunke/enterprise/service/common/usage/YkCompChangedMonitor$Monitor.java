package com.yunke.enterprise.service.common.usage;
 class YkCompChangedMonitor$Monitor extends com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver {
    final synthetic com.yunke.enterprise.service.common.usage.YkCompChangedMonitor this$0;

    private YkCompChangedMonitor$Monitor(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p1)
    {
        this.this$0 = p1;
        return;
    }

    public synthetic YkCompChangedMonitor$Monitor(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p1, int p2)
    {
        this(p1);
        return;
    }

    public static synthetic void a(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$Monitor p0)
    {
        p0.lambda$onChange$0();
        return;
    }

    private synthetic void lambda$onChange$0()
    {
        com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$CompOnTopListener v0_8 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopComp(com.yunke.enterprise.service.common.AppEnv.getContext());
        int v1_4 = new StringBuilder("onChange current top: ");
        v1_4.append(v0_8);
        com.elvishew.xlog.XLog$Log.i("WeChatCompMonitor", v1_4.toString());
        if (com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.d(this.this$0).contains(v0_8)) {
            com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.d(this.this$0).clear();
            com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.f(this.this$0);
            com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.e(this.this$0);
            com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.b(this.this$0).removeMessages(1);
            com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.c(this.this$0).onSuccess();
        }
        return;
    }

    public void onChange(android.content.ComponentName p2, android.content.ComponentName p3)
    {
        super.onChange(p2, p3);
        if (com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.d(this.this$0).contains(p3)) {
            com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.b(this.this$0).post(new com.yunke.enterprise.service.common.usage.a(this, 1));
            return;
        } else {
            return;
        }
    }
}
