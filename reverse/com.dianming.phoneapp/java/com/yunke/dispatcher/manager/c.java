package com.yunke.dispatcher.manager;
public final synthetic class c implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic String b;
    public final synthetic String c;

    public synthetic c(String p1, String p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.dispatcher.manager.AssistProviderManager.w(this.a, this.b, this.c);
        return;
    }
}
