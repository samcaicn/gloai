package com.yunke.common.thread;
public final synthetic class g implements java.lang.Runnable {
    public final synthetic com.yunke.common.thread.c$d a;
    public final synthetic com.yunke.common.thread.c$b b;

    public synthetic g(com.yunke.common.thread.c$d p1, com.yunke.common.thread.c$b p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.common.thread.c$d.f(this.a, this.b);
        return;
    }
}
