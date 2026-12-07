package com.yunke.home.view;
public class LiveLayerTouchView$b implements java.lang.Runnable {
    public final synthetic com.LanSongSDK.box.LSOCamLayer a;
    public final synthetic float b;
    public final synthetic com.yunke.home.view.LiveLayerTouchView c;

    public LiveLayerTouchView$b(com.yunke.home.view.LiveLayerTouchView p1, com.LanSongSDK.box.LSOCamLayer p2, float p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void run()
    {
        com.yunke.home.view.LiveLayerTouchView.b(this.c).c(this.a, this.b);
        return;
    }
}
