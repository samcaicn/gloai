package com.yunke.live.business.director.studio.engine;
public final synthetic class r implements java.lang.Runnable {
    public final synthetic com.yunke.live.business.director.studio.engine.ImageRenderEngine a;
    public final synthetic int b;
    public final synthetic j4.l c;

    public synthetic r(com.yunke.live.business.director.studio.engine.ImageRenderEngine p1, int p2, j4.l p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.live.business.director.studio.engine.ImageRenderEngine$a.a(this.a, this.b, this.c);
        return;
    }
}
