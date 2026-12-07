package com.yunke.login;
 class BindWechatActivity$a extends com.yunke.net.a {
    final synthetic com.yunke.common.net.entity.AuthLoginEntity a;
    final synthetic android.content.Context b;
    final synthetic com.yunke.login.BindWechatActivity c;

    BindWechatActivity$a(com.yunke.login.BindWechatActivity p1, com.yunke.common.net.entity.AuthLoginEntity p2, android.content.Context p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        p3.getMessage();
        String v0_2 = new StringBuilder();
        v0_2.append("--登陆异常--");
        v0_2.append(com.yunke.util.GsonUtils.a.d(p3.getData()));
        com.yunke.util.j.d(v0_2.toString());
        com.yunke.common.util.a.b(this.b, "登陆异常!");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p1, Throwable p2)
    {
        super.onFailure(p1, p2);
        com.yunke.common.util.a.b(this.b, "网络异常!");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("--绑定成功--");
        com.yunke.util.GsonUtils v1_1 = com.yunke.util.GsonUtils.a;
        v0_1.append(v1_1.d(p4.getData()));
        com.yunke.util.j.d(v0_1.toString());
        v1_1.d(p4);
        com.yunke.login.BindWechatActivity.K(this.c).slBtn.setVisibility(8);
        if (this.a.getDataExt() != null) {
            com.yunke.login.BindWechatActivity.K(this.c).slWechat.setVisibility(0);
            com.yunke.login.BindWechatActivity.K(this.c).tvWxid.setText(this.a.getDataExt().getNickname());
            com.yunke.common.utils.b0.s("key_wx_open_id", this.a.getDataExt().getOpenid());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
