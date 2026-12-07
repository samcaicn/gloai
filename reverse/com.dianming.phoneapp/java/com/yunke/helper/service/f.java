package com.yunke.helper.service;
public final synthetic class f implements java.lang.Runnable {
    public final synthetic java.util.ArrayList a;
    public final synthetic com.yunke.helper.service.ScriptLibrarySyncService b;
    public final synthetic int c;

    public synthetic f(java.util.ArrayList p1, com.yunke.helper.service.ScriptLibrarySyncService p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.service.ScriptLibrarySyncService$getScriptList$1.a(this.a, this.b, this.c);
        return;
    }
}
