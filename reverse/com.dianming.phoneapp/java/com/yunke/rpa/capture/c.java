package com.yunke.rpa.capture;
public final synthetic class c implements java.lang.Runnable {
    public final synthetic com.yunke.rpa.capture.k a;
    public final synthetic java.util.concurrent.atomic.AtomicReference b;
    public final synthetic android.content.Context c;
    public final synthetic java.io.File d;
    public final synthetic java.util.concurrent.CountDownLatch e;

    public synthetic c(com.yunke.rpa.capture.k p1, java.util.concurrent.atomic.AtomicReference p2, android.content.Context p3, java.io.File p4, java.util.concurrent.CountDownLatch p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public final void run()
    {
        com.yunke.rpa.capture.k.b(this.a, this.b, this.c, this.d, this.e);
        return;
    }
}
