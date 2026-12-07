package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final synthetic class w implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine a;
    public final synthetic float b;

    public synthetic w(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p1, float p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.t(this.a, this.b);
        return;
    }
}
