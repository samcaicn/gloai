package com.yunke.home.view.layer;
public class PasterLayerTouchView$b implements java.lang.Runnable {
    public final synthetic com.LanSongSDK.box.LSOCamLayer a;
    public final synthetic float b;
    public final synthetic com.yunke.home.view.layer.PasterLayerTouchView c;

    public PasterLayerTouchView$b(com.yunke.home.view.layer.PasterLayerTouchView p1, com.LanSongSDK.box.LSOCamLayer p2, float p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void run()
    {
        com.yunke.home.view.layer.PasterLayerTouchView.f(this.c).a(this.a, this.b);
        return;
    }
}
