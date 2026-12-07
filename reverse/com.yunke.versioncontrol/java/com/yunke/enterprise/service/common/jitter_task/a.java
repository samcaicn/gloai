package com.yunke.enterprise.service.common.jitter_task;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic boolean b;
    public final synthetic Object c;

    public synthetic a(Object p1, boolean p2, int p3)
    {
        this.a = p3;
        this.c = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.enterprise.service.common.jitter_task.JitterTask.b(((com.yunke.enterprise.service.common.jitter_task.JitterTask) this.c), this.b);
                return;
            case 1:
                com.yunke.enterprise.service.common.usage.AppForegroundMonitor.a(((com.yunke.enterprise.service.common.usage.AppForegroundMonitor) this.c), this.b);
                return;
            default:
                com.yunke.versioncontrol.activity.SystemCheckUpdateActivity.h(((com.yunke.versioncontrol.activity.SystemCheckUpdateActivity) this.c), this.b);
                return;
        }
    }
}
