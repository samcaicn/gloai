package com.yunke.live.business.director.studio.engine;
public final synthetic class u implements java.lang.Runnable {
    public final synthetic com.yunke.live.business.director.studio.engine.VideoRenderEngine a;
    public final synthetic int b;

    public synthetic u(com.yunke.live.business.director.studio.engine.VideoRenderEngine p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.live.business.director.studio.engine.VideoRenderEngine.q(this.a, this.b);
        return;
    }
}
