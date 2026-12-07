package com.yunke.helper;
 class c0$w extends com.yunke.net.a {
    final synthetic String a;
    final synthetic String b;
    final synthetic com.yunke.helper.c0 c;

    c0$w(com.yunke.helper.c0 p1, String p2, String p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p4)
    {
        super.onError(p4);
        String v0_0 = com.yunke.util.GsonUtils.a;
        v0_0.d(p4);
        String v1_2 = new StringBuilder();
        v1_2.append("---------stop任务 onTaskCompleteCheckTaskKey 请求失败=");
        v1_2.append(v0_0.d(p4));
        com.yunke.util.j.c("wxz", v1_2.toString());
        com.yunke.helper.ui.FloatWindowUtil.Q().N(this.a, this.b);
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p4)
    {
        int v0_0 = com.yunke.util.GsonUtils.a;
        v0_0.d(p4);
        int v1_3 = new StringBuilder();
        v1_3.append("---------stop任务 onTaskCompleteCheckTaskKey 请求成功=");
        v1_3.append(v0_0.d(p4));
        com.yunke.util.j.c("wxz", v1_3.toString());
        if ((p4 != 0) && ((p4.getData1() != null) && (p4.getData1().getMoney() > -1))) {
            com.yunke.helper.task.data.p0.d(p4.getData1().getMoney());
        }
        com.yunke.helper.ui.FloatWindowUtil.Q().N(this.a, this.b);
        com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
        com.yunke.helper.c0.A0(this.c);
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        super.netFail(p2, p3);
        com.yunke.helper.ui.FloatWindowUtil v2_3 = new StringBuilder();
        v2_3.append("---------stop任务 onTaskCompleteCheckTaskKey 请求异常=");
        v2_3.append(p3);
        com.yunke.util.j.c("wxz", v2_3.toString());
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
