package com.yunke.helper.ui;
 class RefreshAddressBookRecyclerViewFragment$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment a;

    RefreshAddressBookRecyclerViewFragment$1(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.s(this.a).i();
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.B(this.a, 1);
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.s(this.a).i();
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.B(this.a, 1);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        if (((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList() != null) {
            com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.r(this.a).a(((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList());
            com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.s(this.a).g(((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList().size());
            if (((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList().size() > 0) {
                com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment v4_5 = this.a;
                com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.E(v4_5, (com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.y(v4_5) + 1));
            }
        }
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.B(this.a, 1);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
