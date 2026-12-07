package com.yunke.enterprise.service.common.scheduler;
public final synthetic class AlarmScheduler$$ExternalSyntheticLambda6 implements java.lang.Runnable {
    public final synthetic String f$0;
    public final synthetic com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback f$1;

    public synthetic AlarmScheduler$$ExternalSyntheticLambda6(String p1, com.yunke.enterprise.service.common.scheduler.AlarmScheduler$AlarmSchedulerCallback p2)
    {
        this.f$0 = p1;
        this.f$1 = p2;
        return;
    }

    public final void run()
    {
        com.yunke.enterprise.service.common.scheduler.AlarmScheduler.lambda$onDelayTaskTriggered$1(this.f$0, this.f$1);
        return;
    }
}
