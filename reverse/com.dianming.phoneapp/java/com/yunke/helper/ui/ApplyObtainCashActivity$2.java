package com.yunke.helper.ui;
 class ApplyObtainCashActivity$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.ApplyObtainCashActivity a;

    ApplyObtainCashActivity$2(com.yunke.helper.ui.ApplyObtainCashActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        super.onError(p3);
        com.yunke.common.utils.f.a();
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("提现失败 ");
        v0_1.append(p3.getMessage());
        com.yunke.helper.util.f.a(v0_1.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        com.yunke.common.utils.f.a();
        com.yunke.helper.util.f.a("提现成功");
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.helper.event.RequestNewVipInfoEvent());
        this.a.finish();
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
        com.yunke.common.utils.f.a();
        com.yunke.helper.util.f.a("网络异常");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
