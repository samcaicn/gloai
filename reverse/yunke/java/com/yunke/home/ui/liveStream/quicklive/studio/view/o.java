package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final synthetic class o implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine b;

    public synthetic o(int p1, com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.p(this.a, this.b);
        return;
    }
}
