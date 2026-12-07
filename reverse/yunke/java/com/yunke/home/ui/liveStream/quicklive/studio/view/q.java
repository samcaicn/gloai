package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final synthetic class q implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine a;
    public final synthetic boolean b;

    public synthetic q(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.s(this.a, this.b);
        return;
    }
}
