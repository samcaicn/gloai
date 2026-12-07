package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLayerUIHelper$i implements android.view.View$OnLayoutChangeListener {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper a;
    public final synthetic int b;
    public final synthetic j4.a c;

    public StudioLayerUIHelper$i(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper p1, int p2, j4.a p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void onLayoutChange(android.view.View p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9)
    {
        p1.removeOnLayoutChangeListener(this);
        if ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.p(this.a).isAdded()) && (this.b == com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.o(this.a))) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.r(this.a).displayView.onCreate(com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.p(this.a).U1(), com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.p(this.a).S1(), new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$j(this.b, this.a, this.c));
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper.k(this.a);
        }
        return;
    }
}
