package com.yunke.home.view;
public class YKLayerTouchView$d implements java.lang.Runnable {
    public final synthetic com.LanSongSDK.box.LSOCamLayer a;
    public final synthetic float b;
    public final synthetic com.yunke.home.view.YKLayerTouchView c;

    public YKLayerTouchView$d(com.yunke.home.view.YKLayerTouchView p1, com.LanSongSDK.box.LSOCamLayer p2, float p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void run()
    {
        com.yunke.home.view.YKLayerTouchView.d(this.c).a(this.a, this.b);
        return;
    }
}
