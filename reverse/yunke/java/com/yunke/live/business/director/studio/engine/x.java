package com.yunke.live.business.director.studio.engine;
public final synthetic class x implements java.lang.Runnable {
    public final synthetic com.yunke.live.business.director.studio.engine.VideoRenderEngine a;
    public final synthetic j4.l b;

    public synthetic x(com.yunke.live.business.director.studio.engine.VideoRenderEngine p1, j4.l p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.live.business.director.studio.engine.VideoRenderEngine$a.b(this.a, this.b);
        return;
    }
}
