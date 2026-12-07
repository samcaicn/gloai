package com.yunke.dispatcher.manager;
public final synthetic class x implements java.lang.Runnable {
    public final synthetic com.yunke.dispatcher.manager.AssistProviderManager$1 a;
    public final synthetic String b;
    public final synthetic String c;
    public final synthetic android.os.Bundle d;

    public synthetic x(com.yunke.dispatcher.manager.AssistProviderManager$1 p1, String p2, String p3, android.os.Bundle p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void run()
    {
        com.yunke.dispatcher.manager.AssistProviderManager$1.a(this.a, this.b, this.c, this.d);
        return;
    }
}
