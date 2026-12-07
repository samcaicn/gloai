package com.yunke.enterprise.service.common.scheduler;
 class ExecThread$1 implements java.util.concurrent.ThreadFactory {

    ExecThread$1()
    {
        return;
    }

    public Thread newThread(Runnable p3)
    {
        Thread v0_1 = new Thread(p3);
        v0_1.setName(new StringBuilder("ExecThread-").append(com.yunke.enterprise.service.common.scheduler.ExecThread.-$$Nest$sfgetSEQUENCE().getAndIncrement()).toString());
        return v0_1;
    }
}
