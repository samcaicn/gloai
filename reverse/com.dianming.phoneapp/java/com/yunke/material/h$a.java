package com.yunke.material;
 class h$a extends com.liulishuo.filedownloader.l {
    final synthetic com.yunke.material.h a;

    h$a(com.yunke.material.h p1)
    {
        this.a = p1;
        return;
    }

    protected void b(com.liulishuo.filedownloader.a p13)
    {
        if (android.text.TextUtils.equals(p13.getUrl(), com.yunke.material.h.d(this.a))) {
            org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.common.event.HideNewTaskWindowEvent());
            com.yunke.helper.task.m4.f2(0, com.yunke.material.h.b(this.a), p13.S(), p13.getUrl(), 1, com.yunke.material.h.a(this.a), com.yunke.material.h.c(this.a), 0, 0, 1, 0);
        }
        return;
    }

    protected void d(com.liulishuo.filedownloader.a p1, Throwable p2)
    {
        p2.getMessage();
        return;
    }

    protected void f(com.liulishuo.filedownloader.a p1, int p2, int p3)
    {
        return;
    }

    protected void g(com.liulishuo.filedownloader.a p1, int p2, int p3)
    {
        return;
    }

    protected void h(com.liulishuo.filedownloader.a p3, int p4, int p5)
    {
        if ((System.currentTimeMillis() - this.a.e) > 5000) {
            com.yunke.helper.a0.n().p().f("正在下载，请稍等...");
            this.a.e = System.currentTimeMillis();
        }
        return;
    }

    protected void k(com.liulishuo.filedownloader.a p1)
    {
        return;
    }
}
