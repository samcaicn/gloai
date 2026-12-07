package com.yunke.helper.ui;
public final synthetic class j2 implements java.lang.Runnable {
    public final synthetic com.yunke.helper.ui.FloatWindowUtil a;
    public final synthetic boolean b;

    public synthetic j2(com.yunke.helper.ui.FloatWindowUtil p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.FloatWindowUtil.o(this.a, this.b);
        return;
    }
}
