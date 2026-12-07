package com.yunke.base.utils;
public final synthetic class p implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic String b;
    public final synthetic StringBuilder c;

    public synthetic p(String p1, String p2, StringBuilder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.base.utils.RootUtils.a(this.a, this.b, this.c);
        return;
    }
}
