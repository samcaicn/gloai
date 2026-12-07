package com.yunke.dispatcher.api.manager;
public final synthetic class c implements java.lang.Runnable {
    public final synthetic com.yunke.dispatcher.api.manager.ProviderCallManager a;
    public final synthetic android.content.ContentResolver b;
    public final synthetic int c;
    public final synthetic com.yunke.dispatcher.api.manager.ProviderCallManager$ProviderCheckCallback d;

    public synthetic c(com.yunke.dispatcher.api.manager.ProviderCallManager p1, android.content.ContentResolver p2, int p3, com.yunke.dispatcher.api.manager.ProviderCallManager$ProviderCheckCallback p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void run()
    {
        com.yunke.dispatcher.api.manager.ProviderCallManager.b(this.a, this.b, this.c, this.d);
        return;
    }
}
