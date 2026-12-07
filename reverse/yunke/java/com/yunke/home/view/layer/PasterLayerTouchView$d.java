package com.yunke.home.view.layer;
public class PasterLayerTouchView$d implements java.lang.Runnable {
    public final synthetic com.LanSongSDK.box.LSOCamLayer a;
    public final synthetic com.yunke.home.view.layer.PasterLayerTouchView b;

    public PasterLayerTouchView$d(com.yunke.home.view.layer.PasterLayerTouchView p1, com.LanSongSDK.box.LSOCamLayer p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void run()
    {
        float v0_1 = this.b.l(this.a);
        com.yunke.home.view.layer.PasterLayerTouchView.f(this.b).onLayerMove(this.a, v0_1.x, v0_1.y);
        return;
    }
}
