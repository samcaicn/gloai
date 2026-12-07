package com.yunke.home.view;
public class YKLayerTouchView$b implements java.lang.Runnable {
    public final synthetic com.yunke.home.view.YKLayerTouchView a;

    public YKLayerTouchView$b(com.yunke.home.view.YKLayerTouchView p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        com.yunke.home.view.YKLayerTouchView.d(this.a).onLayerTouchUp();
        return;
    }
}
