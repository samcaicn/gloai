package com.yunke.login;
 class BIndCompanyActivity$f extends com.yunke.net.a {
    final synthetic com.yunke.login.BIndCompanyActivity a;

    BIndCompanyActivity$f(com.yunke.login.BIndCompanyActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        this.a.c0(p2.getMessage());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        this.a.o0(p3.getMessage());
        com.yunke.common.net.entity.APPUser v0_1 = com.yunke.login.m1.b();
        if (v0_1 != null) {
            v0_1.bindState = ((com.yunke.common.net.entity.ApplyBindCompanyEntity) p3.getData()).getBindState();
            com.yunke.login.m1.d(v0_1);
        }
        this.a.refresh();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
