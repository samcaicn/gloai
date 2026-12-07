package com.yunke.enterprise.service.common.usage;
 class AppForegroundMonitor$Monitor extends com.yunke.enterprise.service.common.usage.YkUsageObserver$PackageObserver {
    final synthetic com.yunke.enterprise.service.common.usage.AppForegroundMonitor this$0;

    private AppForegroundMonitor$Monitor(com.yunke.enterprise.service.common.usage.AppForegroundMonitor p1)
    {
        this.this$0 = p1;
        return;
    }

    public synthetic AppForegroundMonitor$Monitor(com.yunke.enterprise.service.common.usage.AppForegroundMonitor p1, int p2)
    {
        this(p1);
        return;
    }

    public static synthetic void a(com.yunke.enterprise.service.common.usage.AppForegroundMonitor$Monitor p0)
    {
        p0.lambda$onChange$0();
        return;
    }

    private synthetic void lambda$onChange$0()
    {
        com.yunke.enterprise.service.common.usage.AppForegroundMonitor v0_6 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopPkg(com.yunke.enterprise.service.common.AppEnv.getContext());
        int v1_4 = new StringBuilder("onChange current top: ");
        v1_4.append(v0_6);
        com.elvishew.xlog.XLog$Log.i("AppForegroundMonitor", v1_4.toString());
        if (android.text.TextUtils.equals(v0_6, com.yunke.enterprise.service.common.usage.AppForegroundMonitor.c(this.this$0))) {
            com.yunke.enterprise.service.common.usage.AppForegroundMonitor.b(this.this$0).removeMessages(1);
            com.yunke.enterprise.service.common.usage.AppForegroundMonitor.e(this.this$0);
            com.yunke.enterprise.service.common.usage.AppForegroundMonitor.d(this.this$0);
        }
        return;
    }

    public void onChange(String p3, String p4)
    {
        super.onChange(p3, p4);
        if (android.text.TextUtils.equals(p4, com.yunke.enterprise.service.common.usage.AppForegroundMonitor.c(this.this$0))) {
            com.yunke.enterprise.service.common.usage.AppForegroundMonitor.b(this.this$0).postDelayed(new com.yunke.enterprise.service.common.usage.a(this, 0), 1000);
            return;
        } else {
            return;
        }
    }
}
