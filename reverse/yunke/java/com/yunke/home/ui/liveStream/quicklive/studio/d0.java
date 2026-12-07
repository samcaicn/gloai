package com.yunke.home.ui.liveStream.quicklive.studio;
public final synthetic class d0 implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;
    public final synthetic java.util.List b;

    public synthetic d0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$loadSavedConfig$1.a(this.a, this.b);
        return;
    }
}
