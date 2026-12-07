package com.yunke.common.thread;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic com.yunke.common.thread.c$b a;
    public final synthetic Throwable b;

    public synthetic e(com.yunke.common.thread.c$b p1, Throwable p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.common.thread.c$d.g(this.a, this.b);
        return;
    }
}
