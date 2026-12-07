package com.yunke.helper.task;
public final synthetic class m0 implements java.lang.Runnable {
    public final synthetic java.util.concurrent.LinkedBlockingQueue a;
    public final synthetic java.util.Map b;
    public final synthetic String c;
    public final synthetic String d;

    public synthetic m0(java.util.concurrent.LinkedBlockingQueue p1, java.util.Map p2, String p3, String p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void run()
    {
        com.yunke.helper.task.m4.s(this.a, this.b, this.c, this.d);
        return;
    }
}
