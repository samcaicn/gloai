package com.yunke.helper;
 class WxIdConfigService$b extends com.yunke.net.a {
    final synthetic com.yunke.helper.WxIdConfigService a;

    WxIdConfigService$b(com.yunke.helper.WxIdConfigService p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.UpdateAppEntity p2)
    {
        if ((!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.UpdateEntity) p2.getData()).getUrl())) && (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.UpdateEntity) p2.getData()).getDesc()))) {
            com.yunke.helper.WxIdConfigService.e(this.a, p2);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.UpdateAppEntity) p1));
        return;
    }
}
