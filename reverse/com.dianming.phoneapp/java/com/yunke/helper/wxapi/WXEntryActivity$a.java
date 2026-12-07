package com.yunke.helper.wxapi;
 class WXEntryActivity$a implements retrofit2.Callback {
    final synthetic com.yunke.helper.wxapi.WXEntryActivity a;

    WXEntryActivity$a(com.yunke.helper.wxapi.WXEntryActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onFailure(retrofit2.Call p1, Throwable p2)
    {
        return;
    }

    public void onResponse(retrofit2.Call p2, retrofit2.Response p3)
    {
        if ((p3 != null) && (p3.body() != null)) {
            org.greenrobot.eventbus.EventBus v2_3 = ((com.yunke.common.net.entity.WxUserInfoEntity) p3.body());
            com.yunke.common.utils.b0.s("key_wechat_auth_user_info", new com.google.gson.Gson().toJson(v2_3));
            v2_3.toString();
            org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.helper.event.OnObtainWechatUserSuccessEvent());
        }
        return;
    }
}
