package com.yunke.login;
 class BIndCompanyActivity$e extends com.yunke.net.a {
    final synthetic com.yunke.login.BIndCompanyActivity a;

    BIndCompanyActivity$e(com.yunke.login.BIndCompanyActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p1)
    {
        super.onError(p1);
        this.a.e0();
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p1)
    {
        this.a.f0();
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
