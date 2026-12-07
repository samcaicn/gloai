package com.yunke.helper.task;
public final synthetic class s2 implements java.lang.Runnable {
    public final synthetic java.util.LinkedList a;
    public final synthetic android.app.Activity b;
    public final synthetic android.content.Intent c;

    public synthetic s2(java.util.LinkedList p1, android.app.Activity p2, android.content.Intent p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.task.m4.o(this.a, this.b, this.c);
        return;
    }
}
