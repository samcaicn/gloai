package com.yunke.rpa.capture;
public final synthetic class g implements java.lang.Runnable {
    public final synthetic com.yunke.rpa.capture.k a;
    public final synthetic java.util.concurrent.atomic.AtomicReference b;
    public final synthetic java.util.concurrent.CountDownLatch c;

    public synthetic g(com.yunke.rpa.capture.k p1, java.util.concurrent.atomic.AtomicReference p2, java.util.concurrent.CountDownLatch p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.rpa.capture.k.e(this.a, this.b, this.c);
        return;
    }
}
