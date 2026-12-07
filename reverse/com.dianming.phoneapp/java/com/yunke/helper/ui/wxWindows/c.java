package com.yunke.helper.ui.wxWindows;
public final synthetic class c implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic String b;
    public final synthetic String c;
    public final synthetic String d;
    public final synthetic String e;
    public final synthetic int f;

    public synthetic c(String p1, String p2, String p3, String p4, String p5, int p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.wxWindows.CustomersInfoUtil.a(this.a, this.b, this.c, this.d, this.e, this.f);
        return;
    }
}
