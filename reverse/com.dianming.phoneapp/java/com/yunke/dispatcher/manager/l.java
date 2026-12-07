package com.yunke.dispatcher.manager;
public final synthetic class l implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic String b;

    public synthetic l(String p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.dispatcher.manager.AssistProviderManager.c(this.a, this.b);
        return;
    }
}
