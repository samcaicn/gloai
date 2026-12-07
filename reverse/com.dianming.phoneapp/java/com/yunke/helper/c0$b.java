package com.yunke.helper;
 class c0$b extends com.yunke.net.a {
    final synthetic String a;
    final synthetic String b;
    final synthetic com.yunke.helper.c0 c;

    c0$b(com.yunke.helper.c0 p1, String p2, String p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p3)
    {
        super.onError(p3);
        com.yunke.helper.ui.FloatWindowUtil.Q().N(this.a, this.b);
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p3)
    {
        if ((p3 != 0) && ((p3.getData1() != null) && (p3.getData1().getMoney() > -1))) {
            com.yunke.helper.task.data.p0.d(p3.getData1().getMoney());
        }
        com.yunke.helper.ui.FloatWindowUtil.Q().N(this.a, this.b);
        com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
        com.yunke.helper.c0.A0(this.c);
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        super.netFail(p2, p3);
        com.yunke.helper.ui.FloatWindowUtil.Q().N(this.a, this.b);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
