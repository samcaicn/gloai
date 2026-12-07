package com.yunke.helper.ui;
 class WindowSelectCustomerLable$5 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.WindowSelectCustomerLable a;

    WindowSelectCustomerLable$5(com.yunke.helper.ui.WindowSelectCustomerLable p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.helper.event.RefreshCustomerGenjinInfoEvent());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
