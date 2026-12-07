package com.yunke.helper.task;
public final synthetic class r3 implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic java.util.List b;
    public final synthetic Long c;

    public synthetic r3(String p1, java.util.List p2, Long p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.task.m4.H(this.a, this.b, this.c);
        return;
    }
}
