package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final synthetic class u implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine a;
    public final synthetic int b;

    public synthetic u(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.v(this.a, this.b);
        return;
    }
}
