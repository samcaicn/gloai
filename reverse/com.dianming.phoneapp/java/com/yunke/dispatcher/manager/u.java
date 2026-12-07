package com.yunke.dispatcher.manager;
public final synthetic class u implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic String b;

    public synthetic u(String p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.dispatcher.manager.AssistProviderManager.p(this.a, this.b);
        return;
    }
}
