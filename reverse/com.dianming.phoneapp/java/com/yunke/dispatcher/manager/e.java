package com.yunke.dispatcher.manager;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic String b;
    public final synthetic android.os.Bundle c;
    public final synthetic String d;

    public synthetic e(String p1, String p2, android.os.Bundle p3, String p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void run()
    {
        com.yunke.dispatcher.manager.AssistProviderManager.s(this.a, this.b, this.c, this.d);
        return;
    }
}
