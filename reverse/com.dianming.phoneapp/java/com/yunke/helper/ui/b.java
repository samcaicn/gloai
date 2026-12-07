package com.yunke.helper.ui;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic com.yunke.helper.ui.ActionBridgeActivity a;
    public final synthetic String b;

    public synthetic b(com.yunke.helper.ui.ActionBridgeActivity p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.ActionBridgeActivity.U(this.a, this.b);
        return;
    }
}
