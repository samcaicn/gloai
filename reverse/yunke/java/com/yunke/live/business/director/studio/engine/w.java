package com.yunke.live.business.director.studio.engine;
public final synthetic class w implements java.lang.Runnable {
    public final synthetic com.yunke.live.business.director.studio.engine.VideoRenderEngine a;
    public final synthetic android.view.Surface b;

    public synthetic w(com.yunke.live.business.director.studio.engine.VideoRenderEngine p1, android.view.Surface p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.live.business.director.studio.engine.VideoRenderEngine$a.a(this.a, this.b);
        return;
    }
}
