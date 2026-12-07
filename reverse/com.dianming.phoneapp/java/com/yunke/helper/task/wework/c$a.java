package com.yunke.helper.task.wework;
 class c$a extends com.yunke.net.a {
    final synthetic com.yunke.common.net.request.WeworkMessageTaskBody a;

    c$a(com.yunke.common.net.request.WeworkMessageTaskBody p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p4)
    {
        super.onError(p4);
        String v0_2 = new StringBuilder();
        v0_2.append("---putTaskStatus---onError");
        com.yunke.util.GsonUtils v1_1 = com.yunke.util.GsonUtils.a;
        v0_2.append(v1_1.d(p4));
        com.yunke.util.j.d(v0_2.toString());
        v1_1.d(p4);
        com.yunke.helper.task.wework.c.a(this.a);
        com.yunke.helper.task.TaskId.stop();
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p4)
    {
        android.content.Context v0_1 = new StringBuilder();
        v0_1.append("---putTaskStatus---onSuccess");
        String v1_3 = com.yunke.util.GsonUtils.a;
        v0_1.append(v1_3.d(p4));
        com.yunke.util.j.d(v0_1.toString());
        v1_3.d(p4);
        com.yunke.helper.task.wework.WeWorkTaskDataHelper.a.g(com.yunke.helper.a0.n().p().a(), com.yunke.common.i.d().getUserId());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p1, Throwable p2)
    {
        super.onFailure(p1, p2);
        com.yunke.util.j.d("---putTaskStatus---onFailure");
        com.yunke.helper.task.wework.c.a(this.a);
        com.yunke.helper.task.TaskId.stop();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
