package com.yunke.enterprise.service.common.scheduler;
public final synthetic class d implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic Object b;
    public final synthetic Object c;

    public synthetic d(android.content.Context p2, String p3)
    {
        this.a = 1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public synthetic d(Object p1, int p2, Object p3)
    {
        this.a = p2;
        this.c = p1;
        this.b = p3;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler$1.a(((android.content.Intent) this.c), ((android.content.Context) this.b));
                return;
            case 1:
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.e(((android.content.Context) this.b), ((String) this.c));
                return;
            default:
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.d(((String) this.c), ((com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback) this.b));
                return;
        }
    }
}
