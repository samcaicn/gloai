package com.yunke.home.view;
public class YKLayerTouchView$c implements java.lang.Runnable {
    public final synthetic com.LanSongSDK.box.LSOCamLayer a;
    public final synthetic com.yunke.home.view.YKLayerTouchView b;

    public YKLayerTouchView$c(com.yunke.home.view.YKLayerTouchView p1, com.LanSongSDK.box.LSOCamLayer p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void run()
    {
        com.yunke.home.view.YKLayerTouchView.d(this.b).onLayerSelected(this.a);
        return;
    }
}
