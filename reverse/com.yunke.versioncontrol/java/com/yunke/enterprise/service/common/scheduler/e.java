package com.yunke.enterprise.service.common.scheduler;
public final synthetic class e implements java.util.concurrent.ThreadFactory {

    public final Thread newThread(Runnable p1)
    {
        return com.yunke.enterprise.service.common.scheduler.ThreadPoolDeadlockMonitor.c(p1);
    }
}
