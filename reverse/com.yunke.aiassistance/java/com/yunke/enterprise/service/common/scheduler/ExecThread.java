package com.yunke.enterprise.service.common.scheduler;
public class ExecThread {
    private static final java.util.concurrent.atomic.AtomicInteger SEQUENCE;
    private static final java.util.concurrent.ThreadFactory THREAD_FACTORY;
    private int counter;
    private java.util.concurrent.ScheduledExecutorService service;

    static bridge synthetic int -$$Nest$fgetcounter(com.yunke.enterprise.service.common.scheduler.ExecThread p0)
    {
        return p0.counter;
    }

    static bridge synthetic java.util.concurrent.ScheduledExecutorService -$$Nest$fgetservice(com.yunke.enterprise.service.common.scheduler.ExecThread p0)
    {
        return p0.service;
    }

    static bridge synthetic void -$$Nest$fputcounter(com.yunke.enterprise.service.common.scheduler.ExecThread p0, int p1)
    {
        p0.counter = p1;
        return;
    }

    static bridge synthetic void -$$Nest$fputservice(com.yunke.enterprise.service.common.scheduler.ExecThread p0, java.util.concurrent.ScheduledExecutorService p1)
    {
        p0.service = p1;
        return;
    }

    static bridge synthetic java.util.concurrent.atomic.AtomicInteger -$$Nest$sfgetSEQUENCE()
    {
        return com.yunke.enterprise.service.common.scheduler.ExecThread.SEQUENCE;
    }

    static ExecThread()
    {
        com.yunke.enterprise.service.common.scheduler.ExecThread.SEQUENCE = new java.util.concurrent.atomic.AtomicInteger();
        com.yunke.enterprise.service.common.scheduler.ExecThread.THREAD_FACTORY = new com.yunke.enterprise.service.common.scheduler.ExecThread$1();
        return;
    }

    public ExecThread()
    {
        this.counter = 0;
        return;
    }

    public void join(long p3)
    {
        java.util.concurrent.ScheduledExecutorService v1 = this.service;
        if (v1 != null) {
            v1.shutdownNow();
            try {
                v1.awaitTermination(p3, java.util.concurrent.TimeUnit.MILLISECONDS);
                return;
            } catch (InterruptedException v3_2) {
                Thread.currentThread().interrupt();
                v3_2.printStackTrace();
            }
        }
        return;
    }

    public java.util.concurrent.ScheduledFuture scheduleTask(Runnable p4, long p5)
    {
        this.counter = (this.counter + 1);
        if (this.service == null) {
            this.service = java.util.concurrent.Executors.newScheduledThreadPool(1, com.yunke.enterprise.service.common.scheduler.ExecThread.THREAD_FACTORY);
        }
        return this.service.schedule(new com.yunke.enterprise.service.common.scheduler.ExecThread$2(this, p4), p5, java.util.concurrent.TimeUnit.MILLISECONDS);
    }
}
