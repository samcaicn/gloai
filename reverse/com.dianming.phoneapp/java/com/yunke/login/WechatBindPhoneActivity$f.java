package com.yunke.login;
 class WechatBindPhoneActivity$f extends com.yunke.net.a {
    final synthetic com.yunke.login.WechatBindPhoneActivity a;

    WechatBindPhoneActivity$f(com.yunke.login.WechatBindPhoneActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p1)
    {
        super.onError(p1);
        com.yunke.util.j.d("---bindInvite--onError");
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p1)
    {
        com.yunke.util.j.d("---bindInvite--onSuccess");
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
        com.yunke.util.j.d("---bindInvite--onFailure");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
