package com.yunke.home.view;
public class LiveLayerTouchView$f implements java.lang.Runnable {
    public final synthetic com.LanSongSDK.box.LSOCamLayer a;
    public final synthetic com.yunke.home.view.LiveLayerTouchView b;

    public LiveLayerTouchView$f(com.yunke.home.view.LiveLayerTouchView p1, com.LanSongSDK.box.LSOCamLayer p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void run()
    {
        float v0_1 = this.b.j(this.a);
        com.yunke.home.view.LiveLayerTouchView.b(this.b).b(this.a, v0_1.width, v0_1.height);
        return;
    }
}
