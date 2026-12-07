package com.yunke.home.view;
public class LiveLayerTouchView$e implements java.lang.Runnable {
    public final synthetic com.LanSongSDK.box.LSOCamLayer a;
    public final synthetic com.yunke.home.view.LiveLayerTouchView b;

    public LiveLayerTouchView$e(com.yunke.home.view.LiveLayerTouchView p1, com.LanSongSDK.box.LSOCamLayer p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void run()
    {
        float v0_1 = this.b.i(this.a);
        com.yunke.home.view.LiveLayerTouchView.b(this.b).onLayerMove(this.a, v0_1.x, v0_1.y);
        return;
    }
}
