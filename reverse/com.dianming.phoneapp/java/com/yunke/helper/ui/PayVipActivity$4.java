package com.yunke.helper.ui;
 class PayVipActivity$4 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.PayVipActivity a;

    PayVipActivity$4(com.yunke.helper.ui.PayVipActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        com.yunke.common.utils.b0.s("key_vip_info", new com.google.gson.Gson().toJson(p2.getData()));
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.helper.event.OnVipInfoChangeEvent());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
