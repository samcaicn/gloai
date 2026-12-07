package com.yunke.home.ui.liveStream.quicklive.studio;
public final synthetic class c implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper a;
    public final synthetic com.yunke.api.studio.model.BaseComponent b;
    public final synthetic com.LanSongSDK.box.LSOCamLayer c;

    public synthetic c(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p1, com.yunke.api.studio.model.BaseComponent p2, com.LanSongSDK.box.LSOCamLayer p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.j(this.a, this.b, this.c);
        return;
    }
}
