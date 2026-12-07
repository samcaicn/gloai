package com.yunke.rpa.util;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic String b;
    public final synthetic StringBuilder c;

    public synthetic e(String p1, String p2, StringBuilder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.rpa.util.RootUtils.a(this.a, this.b, this.c);
        return;
    }
}
