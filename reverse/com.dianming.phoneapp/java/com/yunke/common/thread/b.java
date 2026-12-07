package com.yunke.common.thread;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic Runnable a;
    public final synthetic com.yunke.common.thread.c$d b;

    public synthetic b(Runnable p1, com.yunke.common.thread.c$d p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.common.thread.c.b(this.a, this.b);
        return;
    }
}
