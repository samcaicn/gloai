package com.yunke.login;
 class WechatBindPhoneActivity$d extends com.yunke.net.a {
    final synthetic com.yunke.login.WechatBindPhoneActivity a;

    WechatBindPhoneActivity$d(com.yunke.login.WechatBindPhoneActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        p2.getMessage();
        if (android.text.TextUtils.isEmpty(p2.getMessage())) {
            com.yunke.common.util.a.b(this.a, "登陆异常!");
            return;
        } else {
            com.yunke.login.WechatBindPhoneActivity.J(this.a).tvErrorMessage.setText(p2.getMessage());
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
        com.yunke.common.util.a.b(this.a, "网络异常!");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        com.yunke.util.GsonUtils.a.d(p2);
        com.yunke.login.WechatBindPhoneActivity.K(this.a, ((com.yunke.common.net.entity.AuthBindEntity) p2.getData()));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
