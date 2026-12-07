package com.yunke.helper.ui;
 class RefreshAddressBookRecyclerViewFragment$5 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment a;

    RefreshAddressBookRecyclerViewFragment$5(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p2)
    {
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.C(this.a, Integer.valueOf(p2.getData()).intValue());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
