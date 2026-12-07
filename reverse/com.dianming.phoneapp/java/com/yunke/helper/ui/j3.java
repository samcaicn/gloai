package com.yunke.helper.ui;
public final synthetic class j3 implements java.lang.Runnable {
    public final synthetic com.yunke.helper.ui.FloatWindowUtils a;
    public final synthetic String b;
    public final synthetic android.content.Context c;

    public synthetic j3(com.yunke.helper.ui.FloatWindowUtils p1, String p2, android.content.Context p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.FloatWindowUtils.f(this.a, this.b, this.c);
        return;
    }
}
