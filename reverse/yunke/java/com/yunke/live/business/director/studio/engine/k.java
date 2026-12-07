package com.yunke.live.business.director.studio.engine;
public final synthetic class k implements java.lang.Runnable {
    public final synthetic com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine a;
    public final synthetic int b;

    public synthetic k(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine.r(this.a, this.b);
        return;
    }
}
