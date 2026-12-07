package com.yunke.helper.ui;
 class PayVipActivity$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.PayVipActivity a;

    PayVipActivity$2(com.yunke.helper.ui.PayVipActivity p1)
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
        com.yunke.helper.ui.PayVipActivity.L(this.a, p2.getData());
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
