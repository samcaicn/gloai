package com.yunke.helper.task;
public final synthetic class g4 implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic boolean b;
    public final synthetic String c;
    public final synthetic int d;
    public final synthetic java.util.List e;
    public final synthetic com.yunke.common.net.entity.TaskEntity f;

    public synthetic g4(String p1, boolean p2, String p3, int p4, java.util.List p5, com.yunke.common.net.entity.TaskEntity p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        return;
    }

    public final void run()
    {
        com.yunke.helper.task.m4.t0(this.a, this.b, this.c, this.d, this.e, this.f);
        return;
    }
}
