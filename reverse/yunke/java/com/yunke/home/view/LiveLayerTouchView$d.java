package com.yunke.home.view;
public class LiveLayerTouchView$d implements java.lang.Runnable {
    public final synthetic com.LanSongSDK.box.LSOCamLayer a;
    public final synthetic com.yunke.home.view.LiveLayerTouchView b;

    public LiveLayerTouchView$d(com.yunke.home.view.LiveLayerTouchView p1, com.LanSongSDK.box.LSOCamLayer p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void run()
    {
        com.yunke.home.view.LiveLayerTouchView.b(this.b).onLayerDeleted(this.a);
        return;
    }
}
