package com.yunke.login;
 class LoginPassActivity$g extends com.yunke.net.a {
    final synthetic String a;
    final synthetic String b;
    final synthetic com.yunke.login.LoginPassActivity c;

    LoginPassActivity$g(com.yunke.login.LoginPassActivity p1, String p2, String p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        super.onError(p2);
        com.yunke.common.util.a.b(this.c, p2.getMsg());
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p8)
    {
        if ((p8.getData() == null) || (p8.getData().isEmpty())) {
            com.yunke.common.util.a.b(this.c, "登录异常");
            return;
        } else {
            com.yunke.login.l0.B().startChooseIdentityActivity(this.c, p8.getData(), this.a, 0, this.b);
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
        com.yunke.common.util.a.b(this.c, "网络异常，请检查网络");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
