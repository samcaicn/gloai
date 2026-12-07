package com.yunke.dispatcher.api.manager;
 class Scheduler$DispatchThreadFactory implements java.util.concurrent.ThreadFactory {
    private final java.util.concurrent.atomic.AtomicInteger mThreadIndex;

    private Scheduler$DispatchThreadFactory()
    {
        this.mThreadIndex = new java.util.concurrent.atomic.AtomicInteger(1);
        return;
    }

    synthetic Scheduler$DispatchThreadFactory(com.yunke.dispatcher.api.manager.d p1)
    {
        return;
    }

    public Thread newThread(Runnable p4)
    {
        String v1_2 = new StringBuilder();
        v1_2.append("h-dispatchAsync-pool-");
        v1_2.append(this.mThreadIndex.getAndIncrement());
        return new Thread(p4, v1_2.toString());
    }
}
