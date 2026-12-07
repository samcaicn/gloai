package com.yunke.enterprise.service.common.scheduler;
 class SerialExecutor$1 implements java.util.concurrent.ThreadFactory {
    private final java.util.concurrent.atomic.AtomicInteger mCount;

    public SerialExecutor$1()
    {
        this.mCount = new java.util.concurrent.atomic.AtomicInteger(1);
        return;
    }

    public Thread newThread(Runnable p4)
    {
        String v1_1 = new StringBuilder("AsyncTask #");
        v1_1.append(this.mCount.getAndIncrement());
        return new Thread(p4, v1_1.toString());
    }
}
