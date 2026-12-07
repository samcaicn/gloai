package com.yunke.helper.wxapi;
 class WXEntryActivity$d extends com.yunke.net.a {
    final synthetic String a;
    final synthetic com.yunke.helper.wxapi.WXEntryActivity b;

    WXEntryActivity$d(com.yunke.helper.wxapi.WXEntryActivity p1, String p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("---authLogin--onError--");
        v0_1.append(com.yunke.util.GsonUtils.a.d(p3.getData()));
        com.yunke.util.j.d(v0_1.toString());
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
        com.yunke.common.util.a.b(this.b, "网络异常！");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        if ((p4 != null) && (p4.getData() != null)) {
            if (!"wechat_wxz_bind".equals(this.a)) {
                if (!"wechat_wxz_tx".equals(this.a)) {
                    if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.AuthLoginEntity) p4.getData()).getUserId())) {
                        com.yunke.helper.wxapi.WXEntryActivity.b(this.b, ((com.yunke.common.net.entity.AuthLoginEntity) p4.getData()));
                    } else {
                        com.yunke.helper.wxapi.WXEntryActivity v0_8 = new android.content.Intent(this.b, com.yunke.login.WechatBindPhoneActivity);
                        v0_8.putExtra("body", com.yunke.util.GsonUtils.a.d(p4.getData()));
                        this.b.startActivity(v0_8);
                        return;
                    }
                } else {
                    com.yunke.helper.wxapi.WXEntryActivity v0_11 = new StringBuilder();
                    v0_11.append("---authLogin--");
                    v0_11.append(com.yunke.util.GsonUtils.a.d(p4.getData()));
                    com.yunke.util.j.d(v0_11.toString());
                    com.yunke.helper.wxapi.WXEntryActivity.d(this.b, ((com.yunke.common.net.entity.AuthLoginEntity) p4.getData()));
                    return;
                }
            } else {
                com.yunke.util.LogUtils.a.c("---未绑定手机号，去绑定手机号---111");
                org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.common.event.OnBindWechatUserInfoEvent().body(com.yunke.util.GsonUtils.a.d(p4.getData())));
                return;
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
