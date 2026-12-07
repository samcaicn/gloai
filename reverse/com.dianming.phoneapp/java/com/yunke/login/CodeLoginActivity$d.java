package com.yunke.login;
 class CodeLoginActivity$d extends com.yunke.net.a {
    final synthetic com.yunke.login.CodeLoginActivity a;

    CodeLoginActivity$d(com.yunke.login.CodeLoginActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        super.onError(p3);
        String v0_2 = new StringBuilder();
        v0_2.append("验证码获取异常: ");
        v0_2.append(com.yunke.util.GsonUtils.a.d(p3));
        com.yunke.util.j.d(v0_2.toString());
        com.yunke.common.util.a.b(this.a, "验证码获取异常");
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        this.a.Q(p2.getMessage());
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
