package com.yunke.helper.ui;
 class MyAddressBookFragemnt$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.MyAddressBookFragemnt a;

    MyAddressBookFragemnt$1(com.yunke.helper.ui.MyAddressBookFragemnt p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        org.greenrobot.eventbus.EventBus v3_1 = p3.getMessage();
        com.yunke.common.utils.f.a();
        com.yunke.helper.event.UpdateAddressBookEvent v0_0 = this.a;
        com.yunke.helper.ui.MyAddressBookFragemnt.a0(Integer.valueOf(v3_1.substring(6)).intValue(), v0_0.b, v0_0.o);
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.helper.event.UpdateAddressBookEvent());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
