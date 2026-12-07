package com.yunke.home.view.layer;
public class PasterLayerTouchView$a implements java.lang.Runnable {
    public final synthetic com.LanSongSDK.box.LSOCamLayer a;
    public final synthetic com.yunke.home.view.layer.PasterLayerTouchView b;

    public PasterLayerTouchView$a(com.yunke.home.view.layer.PasterLayerTouchView p1, com.LanSongSDK.box.LSOCamLayer p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void run()
    {
        com.yunke.home.view.layer.PasterLayerTouchView.f(this.b).onLayerSelected(this.a);
        return;
    }
}
