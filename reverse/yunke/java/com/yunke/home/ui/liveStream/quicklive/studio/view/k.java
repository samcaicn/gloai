package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final synthetic class k implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine a;
    public final synthetic java.util.List b;
    public final synthetic com.yunke.api.studio.model.ImageComponent c;
    public final synthetic long d;

    public synthetic k(com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine p1, java.util.List p2, com.yunke.api.studio.model.ImageComponent p3, long p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void run()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine.p(this.a, this.b, this.c, this.d);
        return;
    }
}
