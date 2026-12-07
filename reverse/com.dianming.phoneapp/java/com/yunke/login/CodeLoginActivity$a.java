package com.yunke.login;
 class CodeLoginActivity$a extends com.yunke.net.a {
    final synthetic String a;
    final synthetic com.yunke.login.CodeLoginActivity b;

    CodeLoginActivity$a(com.yunke.login.CodeLoginActivity p1, String p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        super.onError(p2);
        com.yunke.common.util.a.b(this.b, p2.getMsg());
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p8)
    {
        if ((p8.getData() == null) || (p8.getData().isEmpty())) {
            com.yunke.common.util.a.b(this.b, "登录异常");
            return;
        } else {
            com.yunke.login.l0.B().startChooseIdentityActivity(this.b, p8.getData(), com.yunke.common.utils.b0.j(), this.a, 0);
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
        com.yunke.common.util.a.b(this.b, "网络异常，请检查网络");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
