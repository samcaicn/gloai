package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final synthetic class j implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine a;
    public final synthetic android.view.Surface b;
    public final synthetic com.yunke.api.studio.model.BaseComponent c;

    public synthetic j(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p1, android.view.Surface p2, com.yunke.api.studio.model.BaseComponent p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine$a.a(this.a, this.b, this.c);
        return;
    }
}
