package com.yunke.home.view.layer;
public class PasterLayerTouchView$e implements java.lang.Runnable {
    public final synthetic com.LanSongSDK.box.LSOCamLayer a;
    public final synthetic com.yunke.home.view.layer.PasterLayerTouchView b;

    public PasterLayerTouchView$e(com.yunke.home.view.layer.PasterLayerTouchView p1, com.LanSongSDK.box.LSOCamLayer p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void run()
    {
        float v0_1 = this.b.m(this.a);
        com.LanSongSDK.box.LSOCamLayer v4_1 = this.a;
        com.yunke.home.view.layer.PasterLayerTouchView.f(this.b).onLayerScaleRotate(v4_1, v0_1.width, v0_1.height, v4_1.getRotation());
        return;
    }
}
