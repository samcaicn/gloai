package com.yunke.enterprise.service.common.usage;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic com.yunke.enterprise.service.common.usage.YkCompChangedMonitor a;
    public final synthetic java.util.List b;
    public final synthetic long c;

    public synthetic b(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p1, java.util.List p2, long p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.enterprise.service.common.usage.YkCompChangedMonitor.a(this.a, this.b, this.c);
        return;
    }
}
