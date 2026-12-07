package com.yunke.login;
 class EnterpriseRegisterActivity$a extends com.yunke.net.a {
    final synthetic com.yunke.login.EnterpriseRegisterActivity a;

    EnterpriseRegisterActivity$a(com.yunke.login.EnterpriseRegisterActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        if (!p3.getMessage().equals("请重新获取验证码")) {
            com.yunke.common.utils.t.e(p3.getMessage());
            return;
        } else {
            this.a.W();
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        com.yunke.login.m1.d(((com.yunke.common.net.entity.APPUser) p2.getData()));
        this.a.Y(((com.yunke.common.net.entity.APPUser) p2.getData()));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
