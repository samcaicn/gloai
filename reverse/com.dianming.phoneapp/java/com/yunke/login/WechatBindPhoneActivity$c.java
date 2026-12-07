package com.yunke.login;
 class WechatBindPhoneActivity$c extends com.yunke.net.a {
    final synthetic com.yunke.login.WechatBindPhoneActivity a;

    WechatBindPhoneActivity$c(com.yunke.login.WechatBindPhoneActivity p1)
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
        com.yunke.common.util.a.b(this.a, "验证码发送成功");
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
