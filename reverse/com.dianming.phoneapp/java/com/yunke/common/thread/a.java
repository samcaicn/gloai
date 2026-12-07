package com.yunke.common.thread;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic com.yunke.common.thread.c$d a;
    public final synthetic java.util.concurrent.Callable b;

    public synthetic a(com.yunke.common.thread.c$d p1, java.util.concurrent.Callable p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.common.thread.c.a(this.a, this.b);
        return;
    }
}
