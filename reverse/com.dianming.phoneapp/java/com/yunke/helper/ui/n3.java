package com.yunke.helper.ui;
public final synthetic class n3 implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic int b;
    public final synthetic int c;

    public synthetic n3(String p1, int p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.FloatWindowUtils.h(this.a, this.b, this.c);
        return;
    }
}
