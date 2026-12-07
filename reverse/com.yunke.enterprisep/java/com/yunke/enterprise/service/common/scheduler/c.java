package com.yunke.enterprise.service.common.scheduler;
public final synthetic class c implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic Object b;
    public final synthetic Object c;

    public synthetic c(android.content.Context p2, String p3)
    {
        this.a = 1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public synthetic c(Object p1, Object p2, int p3)
    {
        this.a = p3;
        this.c = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback v1_0 = this.b;
        String v2_1 = this.c;
        switch (this.a) {
            case 0:
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler$1.a(((android.content.Context) v1_0), ((android.content.Intent) v2_1));
                return;
            case 1:
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.c(((android.content.Context) v1_0), ((String) v2_1));
                return;
            default:
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.d(((String) v2_1), ((com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback) v1_0));
                return;
        }
    }
}
