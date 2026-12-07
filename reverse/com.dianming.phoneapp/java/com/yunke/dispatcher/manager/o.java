package com.yunke.dispatcher.manager;
public final synthetic class o implements java.lang.Runnable {
    public final synthetic com.yunke.dispatcher.manager.AssistProviderManager a;
    public final synthetic String b;

    public synthetic o(com.yunke.dispatcher.manager.AssistProviderManager p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.dispatcher.manager.AssistProviderManager.q(this.a, this.b);
        return;
    }
}
