package com.yunke.helper.task;
public final synthetic class t4 implements java.lang.Runnable {
    public final synthetic com.yunke.common.net.entity.TaskEntity a;
    public final synthetic String b;
    public final synthetic java.util.ArrayList c;

    public synthetic t4(com.yunke.common.net.entity.TaskEntity p1, String p2, java.util.ArrayList p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.task.TaskTryAgainUtil.a(this.a, this.b, this.c);
        return;
    }
}
