package com.yunke.helper.ui;
public final synthetic class v2 implements java.lang.Runnable {
    public final synthetic com.yunke.helper.ui.FloatWindowUtil a;
    public final synthetic String b;

    public synthetic v2(com.yunke.helper.ui.FloatWindowUtil p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.FloatWindowUtil.v(this.a, this.b);
        return;
    }
}
