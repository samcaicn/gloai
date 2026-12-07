package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final synthetic class s implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine a;
    public final synthetic java.util.concurrent.CountDownLatch b;

    public synthetic s(com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine p1, java.util.concurrent.CountDownLatch p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.VideoComponentEngine.r(this.a, this.b);
        return;
    }
}
