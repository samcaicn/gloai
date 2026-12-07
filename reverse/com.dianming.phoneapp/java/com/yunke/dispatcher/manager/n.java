package com.yunke.dispatcher.manager;
public final synthetic class n implements java.lang.Runnable {
    public final synthetic com.yunke.dispatcher.manager.AssistProviderManager a;
    public final synthetic String b;
    public final synthetic String c;
    public final synthetic android.os.Bundle d;

    public synthetic n(com.yunke.dispatcher.manager.AssistProviderManager p1, String p2, String p3, android.os.Bundle p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void run()
    {
        com.yunke.dispatcher.manager.AssistProviderManager.l(this.a, this.b, this.c, this.d);
        return;
    }
}
