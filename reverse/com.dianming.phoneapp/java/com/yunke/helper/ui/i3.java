package com.yunke.helper.ui;
public final synthetic class i3 implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic boolean b;

    public synthetic i3(String p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.FloatWindowUtils.a(this.a, this.b);
        return;
    }
}
