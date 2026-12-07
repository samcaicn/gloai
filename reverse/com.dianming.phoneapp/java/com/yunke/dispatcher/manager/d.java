package com.yunke.dispatcher.manager;
public final synthetic class d implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic String b;

    public synthetic d(String p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.dispatcher.manager.AssistProviderManager.k(this.a, this.b);
        return;
    }
}
