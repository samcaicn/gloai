package com.yunke.helper.ui;
public final synthetic class c3 implements java.lang.Runnable {
    public final synthetic com.yunke.helper.ui.FloatWindowUtil a;
    public final synthetic String b;

    public synthetic c3(com.yunke.helper.ui.FloatWindowUtil p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.FloatWindowUtil.w(this.a, this.b);
        return;
    }
}
