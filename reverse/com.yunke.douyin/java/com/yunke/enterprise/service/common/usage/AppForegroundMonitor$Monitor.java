package com.yunke.enterprise.service.common.usage;
 class AppForegroundMonitor$Monitor extends com.yunke.enterprise.service.common.usage.YkUsageObserver$PackageObserver {
    final synthetic com.yunke.enterprise.service.common.usage.AppForegroundMonitor this$0;

    private AppForegroundMonitor$Monitor(com.yunke.enterprise.service.common.usage.AppForegroundMonitor p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic AppForegroundMonitor$Monitor(com.yunke.enterprise.service.common.usage.AppForegroundMonitor p1, com.yunke.enterprise.service.common.usage.AppForegroundMonitor$Monitor-IA p2)
    {
        this(p1);
        return;
    }

    synthetic void lambda$onChange$0$com-yunke-enterprise-service-common-usage-AppForegroundMonitor$Monitor()
    {
        com.yunke.enterprise.service.common.usage.AppForegroundMonitor v0_6 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopPkg(com.yunke.enterprise.service.common.AppEnv.getContext());
        com.elvishew.xlog.XLog$Log.i("AppForegroundMonitor", new StringBuilder("onChange current top: ").append(v0_6).toString());
        if (android.text.TextUtils.equals(v0_6, com.yunke.enterprise.service.common.usage.AppForegroundMonitor.-$$Nest$fgetmTarget(this.this$0))) {
            com.yunke.enterprise.service.common.usage.AppForegroundMonitor.-$$Nest$fgethandler(this.this$0).removeMessages(1);
            com.yunke.enterprise.service.common.usage.AppForegroundMonitor.-$$Nest$mstopMonitor(this.this$0);
            com.yunke.enterprise.service.common.usage.AppForegroundMonitor.-$$Nest$mhandleResult(this.this$0, 1);
        }
        return;
    }

    public void onChange(String p3, String p4)
    {
        super.onChange(p3, p4);
        if (android.text.TextUtils.equals(p4, com.yunke.enterprise.service.common.usage.AppForegroundMonitor.-$$Nest$fgetmTarget(this.this$0))) {
            com.yunke.enterprise.service.common.usage.AppForegroundMonitor.-$$Nest$fgethandler(this.this$0).postDelayed(new com.yunke.enterprise.service.common.usage.AppForegroundMonitor$Monitor$$ExternalSyntheticLambda0(this), 1000);
            return;
        } else {
            return;
        }
    }
}
