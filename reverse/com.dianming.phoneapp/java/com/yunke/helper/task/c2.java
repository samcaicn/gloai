package com.yunke.helper.task;
public final synthetic class c2 implements java.lang.Runnable {
    public final synthetic java.util.List a;
    public final synthetic boolean b;
    public final synthetic com.yunke.common.net.entity.TaskEntity c;

    public synthetic c2(java.util.List p1, boolean p2, com.yunke.common.net.entity.TaskEntity p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.task.m4.R(this.a, this.b, this.c);
        return;
    }
}
