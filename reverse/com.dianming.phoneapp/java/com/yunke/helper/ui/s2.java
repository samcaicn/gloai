package com.yunke.helper.ui;
public final synthetic class s2 implements java.lang.Runnable {
    public final synthetic com.yunke.helper.ui.FloatWindowUtil a;
    public final synthetic String b;
    public final synthetic String c;

    public synthetic s2(com.yunke.helper.ui.FloatWindowUtil p1, String p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.FloatWindowUtil.q(this.a, this.b, this.c);
        return;
    }
}
