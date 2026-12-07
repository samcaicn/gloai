package com.yunke.login;
 class ForgetPassActivity$d extends com.yunke.net.a {
    final synthetic com.yunke.login.ForgetPassActivity a;

    ForgetPassActivity$d(com.yunke.login.ForgetPassActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p1)
    {
        super.onError(p1);
        this.a.c0();
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        this.a.W(1);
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
