package com.yunke.common.thread;
public final synthetic class f implements java.lang.Runnable {
    public final synthetic com.yunke.common.thread.c$a a;
    public final synthetic Object b;

    public synthetic f(com.yunke.common.thread.c$a p1, Object p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.common.thread.c$d.e(this.a, this.b);
        return;
    }
}
