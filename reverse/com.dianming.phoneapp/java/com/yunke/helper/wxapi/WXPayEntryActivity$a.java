package com.yunke.helper.wxapi;
 class WXPayEntryActivity$a extends com.yunke.net.a {
    final synthetic com.yunke.helper.wxapi.WXPayEntryActivity a;

    WXPayEntryActivity$a(com.yunke.helper.wxapi.WXPayEntryActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        if (p2.getData() != null) {
            com.yunke.common.utils.b0.s("key_vip_info", com.yunke.util.GsonUtils.a.d(p2.getData()));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
