package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final synthetic class i implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine a;
    public final synthetic com.yunke.api.studio.model.BaseComponent b;

    public synthetic i(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p1, com.yunke.api.studio.model.BaseComponent p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.q(this.a, this.b);
        return;
    }
}
