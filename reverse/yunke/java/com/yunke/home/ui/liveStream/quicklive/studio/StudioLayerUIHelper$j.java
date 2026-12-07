package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLayerUIHelper$j implements com.LanSongSDK.box.OnCreateListener {
    public final synthetic int a;
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper b;
    public final synthetic j4.a c;

    public StudioLayerUIHelper$j(int p1, com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p2, j4.a p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onCreate()
    {
        if (this.a == com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.o(this.b)) {
            Object[] v1_3 = new Object[0];
            timber.log.Timber.a.a("LSOLayerDisplayView onCreate", v1_3);
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.t(this.b);
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.u(this.b);
            this.c.invoke();
            return;
        } else {
            return;
        }
    }
}
