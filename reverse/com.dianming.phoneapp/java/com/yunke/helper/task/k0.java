package com.yunke.helper.task;
public final synthetic class k0 implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic int b;
    public final synthetic boolean c;
    public final synthetic String d;
    public final synthetic int e;
    public final synthetic java.util.List f;
    public final synthetic java.util.List g;
    public final synthetic com.yunke.common.net.entity.TaskEntity h;

    public synthetic k0(String p1, int p2, boolean p3, String p4, int p5, java.util.List p6, java.util.List p7, com.yunke.common.net.entity.TaskEntity p8)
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
        com.yunke.helper.task.m4.h0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        return;
    }
}
