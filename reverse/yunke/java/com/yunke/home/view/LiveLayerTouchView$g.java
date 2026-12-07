package com.yunke.home.view;
public class LiveLayerTouchView$g implements java.lang.Runnable {
    public final synthetic com.yunke.home.view.LiveLayerTouchView a;

    public LiveLayerTouchView$g(com.yunke.home.view.LiveLayerTouchView p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        com.yunke.home.view.LiveLayerTouchView.b(this.a).onTouchOutSide();
        return;
    }
}
