package com.yunke.helper.task;
public final synthetic class y4 implements java.lang.Runnable {
    public final synthetic com.yunke.common.net.entity.OperationCacheEntity a;

    public synthetic y4(com.yunke.common.net.entity.OperationCacheEntity p1)
    {
        this.a = p1;
        return;
    }

    public final void run()
    {
        com.yunke.helper.task.TaskTryAgainUtil.c(this.a);
        return;
    }
}
