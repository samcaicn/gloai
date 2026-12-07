package com.yunke.helper.ui;
 class PayVipActivity$3 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.PayVipActivity a;

    PayVipActivity$3(com.yunke.helper.ui.PayVipActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p1)
    {
        super.onError(p1);
        com.yunke.common.utils.f.a();
        return;
    }

    public void b(com.yunke.common.net.entity.DataStringEntity p2)
    {
        com.yunke.helper.vip.c.d(this.a).f(p2.getData());
        com.yunke.common.utils.f.a();
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.common.utils.f.a();
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
