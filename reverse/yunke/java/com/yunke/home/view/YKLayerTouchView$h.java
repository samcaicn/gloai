package com.yunke.home.view;
public class YKLayerTouchView$h implements java.lang.Runnable {
    public final synthetic com.LanSongSDK.box.LSOCamLayer a;
    public final synthetic com.yunke.home.view.YKLayerTouchView b;

    public YKLayerTouchView$h(com.yunke.home.view.YKLayerTouchView p1, com.LanSongSDK.box.LSOCamLayer p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void run()
    {
        com.yunke.home.view.YKLayerTouchView.d(this.b).onLayerMirror(this.a);
        return;
    }
}
