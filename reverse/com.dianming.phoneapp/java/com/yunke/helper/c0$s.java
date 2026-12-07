package com.yunke.helper;
 class c0$s extends com.yunke.net.a {
    final synthetic com.yunke.helper.c0 a;

    c0$s(com.yunke.helper.c0 p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh").post(Boolean.TRUE);
        com.yunke.helper.c0.A0(this.a);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
