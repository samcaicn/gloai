package com.yunke.helper.ui;
 class YixiangLableContainer$1 extends com.yunke.net.a {
    final synthetic com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean a;
    final synthetic com.yunke.helper.ui.YixiangLableContainer b;

    YixiangLableContainer$1(com.yunke.helper.ui.YixiangLableContainer p1, com.yunke.common.net.entity.YixiangLableEntity$CallTipsBean p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        org.greenrobot.eventbus.EventBus.getDefault().post(this.a);
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_select_sale_label");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
