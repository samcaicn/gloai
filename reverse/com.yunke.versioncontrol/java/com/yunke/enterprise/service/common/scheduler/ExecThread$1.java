package com.yunke.enterprise.service.common.scheduler;
 class ExecThread$1 implements java.util.concurrent.ThreadFactory {

    public ExecThread$1()
    {
        return;
    }

    public Thread newThread(Runnable p3)
    {
        Thread v0_1 = new Thread(p3);
        String v3_3 = new StringBuilder("ExecThread-");
        v3_3.append(com.yunke.enterprise.service.common.scheduler.ExecThread.e().getAndIncrement());
        v0_1.setName(v3_3.toString());
        return v0_1;
    }
}
