package com.yunke.helper.autoTask;
public final synthetic class f implements java.lang.Runnable {
    public final synthetic com.yunke.helper.autoTask.AutoTaskForegroundService a;
    public final synthetic android.content.Intent b;

    public synthetic f(com.yunke.helper.autoTask.AutoTaskForegroundService p1, android.content.Intent p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.autoTask.AutoTaskForegroundService.a(this.a, this.b);
        return;
    }
}
