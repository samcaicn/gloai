package com.yunke.enterprise.service.common.usage;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic Object b;

    public synthetic a(Object p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$Monitor v1_0 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.enterprise.service.common.usage.AppForegroundMonitor$Monitor.a(((com.yunke.enterprise.service.common.usage.AppForegroundMonitor$Monitor) v1_0));
                return;
            default:
                com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$Monitor.a(((com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$Monitor) v1_0));
                return;
        }
    }
}
