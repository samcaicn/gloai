package com.yunke.dispatcher.manager;
public final synthetic class t implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic String b;
    public final synthetic android.os.Bundle c;

    public synthetic t(String p1, String p2, android.os.Bundle p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.dispatcher.manager.AssistProviderManager.e(this.a, this.b, this.c);
        return;
    }
}
