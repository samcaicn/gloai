package com.yunke.login;
 class PassLoginActivity$c extends com.yunke.net.a {
    final synthetic com.yunke.login.PassLoginActivity a;

    PassLoginActivity$c(com.yunke.login.PassLoginActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        if ((!p3.getMessage().equals("账号未注册")) && (!p3.getMessage().equals("用户不存在"))) {
            if (!p3.getMessage().equals("密码输入")) {
                if (!p3.getMessage().equals("手机号格式错误")) {
                    com.yunke.common.utils.t.e(p3.getMessage());
                    com.yunke.common.utils.t.e("网络异常，请检查网络");
                    return;
                } else {
                    this.a.W("手机号格式错误，请重新输入", 1);
                    return;
                }
            } else {
                this.a.W("密码输入错误，请重新输入", 2);
                return;
            }
        } else {
            this.a.W("该手机号尚未注册", 3);
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p1, Throwable p2)
    {
        super.onFailure(p1, p2);
        com.yunke.common.utils.t.e("网络异常，请检查网络");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        com.yunke.login.m1.d(((com.yunke.common.net.entity.APPUser) p2.getData()));
        this.a.X(((com.yunke.common.net.entity.APPUser) p2.getData()));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
