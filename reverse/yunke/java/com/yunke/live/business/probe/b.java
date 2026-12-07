package com.yunke.live.business.probe;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic com.yunke.api.live.model.FrameDataFormatType b;
    public final synthetic byte[] c;
    public final synthetic int d;
    public final synthetic int e;
    public final synthetic long f;
    public final synthetic long g;
    public final synthetic long h;
    public final synthetic long i;
    public final synthetic boolean j;

    public synthetic b(String p1, com.yunke.api.live.model.FrameDataFormatType p2, byte[] p3, int p4, int p5, long p6, long p8, long p10, long p12, boolean p14)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p8;
        this.h = p10;
        this.i = p12;
        this.j = p14;
        return;
    }

    public final void run()
    {
        com.yunke.live.business.probe.LiveProbeController.b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
        return;
    }
}
