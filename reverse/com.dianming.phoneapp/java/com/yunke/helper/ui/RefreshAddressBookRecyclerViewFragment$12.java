package com.yunke.helper.ui;
 class RefreshAddressBookRecyclerViewFragment$12 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment a;

    RefreshAddressBookRecyclerViewFragment$12(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.helper.event.UpdateAddressBookEvent());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
