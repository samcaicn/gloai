package com.yunke.helper.service;
public final synthetic class g implements java.lang.Runnable {
    public final synthetic com.yunke.helper.service.ScriptLibrarySyncService a;
    public final synthetic com.yunke.common.net.entity.ScriptLibraryEntity b;

    public synthetic g(com.yunke.helper.service.ScriptLibrarySyncService p1, com.yunke.common.net.entity.ScriptLibraryEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.service.ScriptLibrarySyncService$updateScript$1.a(this.a, this.b);
        return;
    }
}
