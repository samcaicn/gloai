package com.yunke.helper.ui.wxWindows;
public final synthetic class h implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic String b;
    public final synthetic int c;

    public synthetic h(String p1, String p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.wxWindows.FloatWindowViewUpdate.a(this.a, this.b, this.c);
        return;
    }
}
