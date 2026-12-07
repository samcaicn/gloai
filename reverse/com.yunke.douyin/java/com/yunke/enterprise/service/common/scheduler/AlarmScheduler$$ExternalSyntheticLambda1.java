package com.yunke.enterprise.service.common.scheduler;
public final synthetic class AlarmScheduler$$ExternalSyntheticLambda1 implements java.lang.Runnable {
    public final synthetic android.content.Context f$0;
    public final synthetic String f$1;
    public final synthetic long f$2;
    public final synthetic com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback f$3;

    public synthetic AlarmScheduler$$ExternalSyntheticLambda1(android.content.Context p1, String p2, long p3, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p5)
    {
        this.f$0 = p1;
        this.f$1 = p2;
        this.f$2 = p3;
        this.f$3 = p5;
        return;
    }

    public final void run()
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.lambda$scheduleOneTime$2(this.f$0, this.f$1, this.f$2, this.f$3);
        return;
    }
}
