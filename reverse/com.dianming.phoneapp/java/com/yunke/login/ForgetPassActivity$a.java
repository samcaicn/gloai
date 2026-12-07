package com.yunke.login;
 class ForgetPassActivity$a extends com.yunke.net.a {
    final synthetic com.yunke.login.ForgetPassActivity a;

    ForgetPassActivity$a(com.yunke.login.ForgetPassActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        this.a.X(p2.getMessage());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
