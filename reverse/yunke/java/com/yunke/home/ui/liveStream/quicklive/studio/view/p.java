package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final synthetic class p implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine a;
    public final synthetic java.util.List b;

    public synthetic p(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.q(this.a, this.b);
        return;
    }
}
