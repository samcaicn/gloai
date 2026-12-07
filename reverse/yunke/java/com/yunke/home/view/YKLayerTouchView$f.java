package com.yunke.home.view;
public class YKLayerTouchView$f implements java.lang.Runnable {
    public final synthetic com.LanSongSDK.box.LSOCamLayer a;
    public final synthetic com.yunke.home.view.YKLayerTouchView b;

    public YKLayerTouchView$f(com.yunke.home.view.YKLayerTouchView p1, com.LanSongSDK.box.LSOCamLayer p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void run()
    {
        float v0_1 = this.b.j(this.a);
        com.yunke.home.view.YKLayerTouchView.d(this.b).onLayerMove(this.a, v0_1.x, v0_1.y);
        return;
    }
}
