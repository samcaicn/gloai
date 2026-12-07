package com.yunke.helper.task;
public final synthetic class c0 implements java.lang.Runnable {
    public final synthetic java.util.LinkedList a;
    public final synthetic android.content.Context b;
    public final synthetic android.content.Intent c;

    public synthetic c0(java.util.LinkedList p1, android.content.Context p2, android.content.Intent p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.task.m4.q(this.a, this.b, this.c);
        return;
    }
}
