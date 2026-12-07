package com.yunke.helper.ui;
public final synthetic class o5 implements java.lang.Runnable {
    public final synthetic android.app.Activity a;
    public final synthetic android.graphics.Bitmap b;

    public synthetic o5(android.app.Activity p1, android.graphics.Bitmap p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.PictureUtil.a(this.a, this.b);
        return;
    }
}
