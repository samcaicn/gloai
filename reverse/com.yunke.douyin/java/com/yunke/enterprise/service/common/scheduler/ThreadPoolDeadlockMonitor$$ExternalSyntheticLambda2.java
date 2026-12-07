package com.yunke.enterprise.service.common.scheduler;
public final synthetic class ThreadPoolDeadlockMonitor$$ExternalSyntheticLambda2 implements java.util.function.Predicate {
    public final synthetic com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor f$0;

    public synthetic ThreadPoolDeadlockMonitor$$ExternalSyntheticLambda2(com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor p1)
    {
        this.f$0 = p1;
        return;
    }

    public final boolean test(Object p2)
    {
        return this.f$0.lambda$checkForDeadlockInner$3$com-yunke-enterprise-service-common-scheduler-ThreadPoolDeadlockMonitor(((Thread) p2));
    }
}
