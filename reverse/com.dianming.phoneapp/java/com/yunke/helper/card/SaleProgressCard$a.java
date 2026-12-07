package com.yunke.helper.card;
 class SaleProgressCard$a extends com.yunke.net.a {
    final synthetic com.yunke.common.net.entity.SaleProgressEntity a;
    final synthetic com.yunke.helper.card.SaleProgressCard b;

    SaleProgressCard$a(com.yunke.helper.card.SaleProgressCard p1, com.yunke.common.net.entity.SaleProgressEntity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        org.greenrobot.eventbus.EventBus.getDefault().post(this.a);
        com.yunke.helper.ui.FloatWindowUtil.Q().Z("window_select_sale_progress");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
