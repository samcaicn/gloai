package com.yunke.home.view.layer;
public class PasterLayerTouchView$h implements java.lang.Runnable {
    public final synthetic com.yunke.home.view.layer.PasterLayerTouchView a;

    public PasterLayerTouchView$h(com.yunke.home.view.layer.PasterLayerTouchView p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        com.yunke.home.view.layer.PasterLayerTouchView.f(this.a).onTouchOutSide();
        return;
    }
}
