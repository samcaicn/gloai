package com.yunke.enterprise.service.common.scheduler;
 class SerialExecutor$1 implements java.util.concurrent.ThreadFactory {
    private final java.util.concurrent.atomic.AtomicInteger mCount;

    SerialExecutor$1()
    {
        this.mCount = new java.util.concurrent.atomic.AtomicInteger(1);
        return;
    }

    public Thread newThread(Runnable p4)
    {
        return new Thread(p4, new StringBuilder("AsyncTask #").append(this.mCount.getAndIncrement()).toString());
    }
}
