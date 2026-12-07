package com.yunke.enterprise.service.common.scheduler;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic android.content.Context b;

    public synthetic b(android.content.Context p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        android.content.Context v1 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.a(v1);
                return;
            case 1:
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.g(v1);
                return;
            case 2:
                com.yunkelib.newitem.yingyong.agenda.service.AlarmManagerTool.c(v1);
                return;
            case 3:
                com.yunkelib.newitem.yingyong.agenda.service.AlarmManagerTool.a(v1);
                return;
            default:
                com.yunkelib.third.WakeNettyUpView.b(v1);
                return;
        }
    }
}
