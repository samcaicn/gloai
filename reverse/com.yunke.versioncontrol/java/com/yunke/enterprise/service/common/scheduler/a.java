package com.yunke.enterprise.service.common.scheduler;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic android.content.Context b;
    public final synthetic String c;
    public final synthetic long d;
    public final synthetic com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback e;

    public synthetic a(android.content.Context p1, String p2, long p3, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p5, int p6)
    {
        this.a = p6;
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p5;
        return;
    }

    public synthetic a(com.yunke.enterprise.service.common.scheduler.AlarmScheduler$2 p2, android.content.Context p3, String p4, long p5)
    {
        this.a = 2;
        this.e = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.c(this.b, this.c, this.d, this.e);
                return;
            case 1:
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.f(this.b, this.c, this.d, this.e);
                return;
            default:
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler$2.a(((com.yunke.enterprise.service.common.scheduler.AlarmScheduler$2) this.e), this.b, this.c, this.d);
                return;
        }
    }
}
