package com.yunke.home.ui.dialog;
public final synthetic class a1 implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.dialog.RecordBottomDialog a;
    public final synthetic java.io.File b;
    public final synthetic long c;

    public synthetic a1(com.yunke.home.ui.dialog.RecordBottomDialog p1, java.io.File p2, long p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.home.ui.dialog.RecordBottomDialog.P(this.a, this.b, this.c);
        return;
    }
}
