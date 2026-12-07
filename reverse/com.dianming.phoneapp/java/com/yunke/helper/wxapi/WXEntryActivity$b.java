package com.yunke.helper.wxapi;
 class WXEntryActivity$b extends com.yunke.net.a {
    final synthetic String a;
    final synthetic com.yunke.helper.wxapi.WXEntryActivity b;

    WXEntryActivity$b(com.yunke.helper.wxapi.WXEntryActivity p1, String p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p3)
    {
        if (!android.text.TextUtils.isEmpty(p3.getData())) {
            com.yunke.common.utils.b0.s("key_appid", p3.getData());
            com.yunke.helper.wxapi.WXEntryActivity.c(this.b, p3.getData(), this.a);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
