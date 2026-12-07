package com.yunke.login;
 class SaleRegisterActivity$a extends com.yunke.net.a {
    final synthetic com.yunke.login.SaleRegisterActivity a;

    SaleRegisterActivity$a(com.yunke.login.SaleRegisterActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        com.yunke.common.utils.t.e(p1.getMessage());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        com.yunke.login.m1.d(((com.yunke.common.net.entity.APPUser) p2.getData()));
        this.a.Z(((com.yunke.common.net.entity.APPUser) p2.getData()));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
