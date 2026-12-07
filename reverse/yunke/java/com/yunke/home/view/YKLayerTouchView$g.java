package com.yunke.home.view;
public class YKLayerTouchView$g implements java.lang.Runnable {
    public final synthetic com.LanSongSDK.box.LSOCamLayer a;
    public final synthetic com.yunke.home.view.YKLayerTouchView b;

    public YKLayerTouchView$g(com.yunke.home.view.YKLayerTouchView p1, com.LanSongSDK.box.LSOCamLayer p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void run()
    {
        float v0_1 = this.b.k(this.a);
        com.LanSongSDK.box.LSOCamLayer v4_1 = this.a;
        com.yunke.home.view.YKLayerTouchView.d(this.b).onLayerScaleRotate(v4_1, v0_1.width, v0_1.height, v4_1.getRotation());
        return;
    }
}
