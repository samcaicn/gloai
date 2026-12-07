package com.yunke.live.business.director.studio.engine;
public final synthetic class m implements java.lang.Runnable {
    public final synthetic com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine a;
    public final synthetic android.view.Surface b;

    public synthetic m(com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine p1, android.view.Surface p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.live.business.director.studio.engine.DigitalPersonRenderEngine$a.c(this.a, this.b);
        return;
    }
}
