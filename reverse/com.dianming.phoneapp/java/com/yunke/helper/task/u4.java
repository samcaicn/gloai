package com.yunke.helper.task;
public final synthetic class u4 implements java.lang.Runnable {
    public final synthetic com.yunke.common.net.entity.TaskEntity a;

    public synthetic u4(com.yunke.common.net.entity.TaskEntity p1)
    {
        this.a = p1;
        return;
    }

    public final void run()
    {
        com.yunke.helper.task.TaskTryAgainUtil.f(this.a);
        return;
    }
}
