package com.yunke.login;
 class ChangeCompanyActivity$e extends com.yunke.net.a {
    final synthetic com.yunke.login.ChangeCompanyActivity a;

    ChangeCompanyActivity$e(com.yunke.login.ChangeCompanyActivity p1)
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
