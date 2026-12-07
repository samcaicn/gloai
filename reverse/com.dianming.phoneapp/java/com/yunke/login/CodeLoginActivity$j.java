package com.yunke.login;
 class CodeLoginActivity$j extends com.yunke.net.a {
    final synthetic com.yunke.login.CodeLoginActivity a;

    CodeLoginActivity$j(com.yunke.login.CodeLoginActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        com.yunke.common.util.a.b(this.a, p2.getMessage());
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        this.a.P(1);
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
        com.yunke.common.util.a.b(this.a, "网络异常，请检查网络");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
