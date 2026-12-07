package com.yunke.helper.task;
public final synthetic class y0 implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic boolean b;
    public final synthetic String c;
    public final synthetic int d;
    public final synthetic java.util.List e;
    public final synthetic java.util.List f;
    public final synthetic com.yunke.common.net.entity.TaskEntity g;
    public final synthetic android.app.Activity h;

    public synthetic y0(String p1, boolean p2, String p3, int p4, java.util.List p5, java.util.List p6, com.yunke.common.net.entity.TaskEntity p7, android.app.Activity p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        return;
    }

    public final void run()
    {
        com.yunke.helper.task.m4.u1(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        return;
    }
}
