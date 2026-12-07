package com.yunke.login;
 class WechatBindPhoneActivity$e extends com.yunke.net.a {
    final synthetic com.yunke.common.net.entity.APPUser a;
    final synthetic com.yunke.login.WechatBindPhoneActivity b;

    WechatBindPhoneActivity$e(com.yunke.login.WechatBindPhoneActivity p1, com.yunke.common.net.entity.APPUser p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p1)
    {
        super.onError(p1);
        com.yunke.common.utils.t.e(p1.getMessage());
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p4)
    {
        com.yunke.login.l0$b v4_1 = p4.getData();
        if (v4_1.size() <= 1) {
            com.yunke.login.l0.B().loginOk(this.b);
            return;
        } else {
            com.yunke.login.l0.B().startCheckEntityActivity(this.b, v4_1, this.a.getUserId());
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p1, Throwable p2)
    {
        super.onFailure(p1, p2);
        com.yunke.common.utils.t.e("网络异常，请检查网络");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
