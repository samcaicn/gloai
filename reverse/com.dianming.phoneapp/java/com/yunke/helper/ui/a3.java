package com.yunke.helper.ui;
public final synthetic class a3 implements java.lang.Runnable {
    public final synthetic com.yunke.helper.ui.FloatWindowUtil a;
    public final synthetic int b;

    public synthetic a3(com.yunke.helper.ui.FloatWindowUtil p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.FloatWindowUtil.d(this.a, this.b);
        return;
    }
}
