package com.yunke.helper.task;
public final synthetic class l implements java.lang.Runnable {
    public final synthetic java.util.concurrent.LinkedBlockingQueue a;
    public final synthetic java.util.Map b;
    public final synthetic String c;

    public synthetic l(java.util.concurrent.LinkedBlockingQueue p1, java.util.Map p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.task.m4.t1(this.a, this.b, this.c);
        return;
    }
}
