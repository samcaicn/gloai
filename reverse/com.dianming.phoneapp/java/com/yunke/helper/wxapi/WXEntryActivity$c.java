package com.yunke.helper.wxapi;
 class WXEntryActivity$c implements retrofit2.Callback {
    final synthetic com.yunke.helper.wxapi.WXEntryActivity a;

    WXEntryActivity$c(com.yunke.helper.wxapi.WXEntryActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onFailure(retrofit2.Call p1, Throwable p2)
    {
        com.yunke.common.util.a.b(this.a, "网络异常！");
        return;
    }

    public void onResponse(retrofit2.Call p1, retrofit2.Response p2)
    {
        if (p2 != null) {
            com.yunke.common.net.entity.WxAuthEntity v1_1 = ((com.yunke.common.net.entity.WxAuthEntity) p2.body());
            if ((v1_1 != null) && (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.WxAuthEntity) p2.body()).getOpenid()))) {
                com.yunke.helper.wxapi.WXEntryActivity.a(this.a, v1_1);
            }
        }
        return;
    }
}
