package com.yunke.helper.appwidget.glance.gallery;
public final synthetic class d implements java.lang.Runnable {
    public final synthetic android.widget.TextView a;
    public final synthetic String b;

    public synthetic d(android.widget.TextView p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity.K(this.a, this.b);
        return;
    }
}
