package com.yunke.helper.ui;
 class RefreshAddressBookRecyclerViewFragment$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment a;

    RefreshAddressBookRecyclerViewFragment$2(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.s(this.a).i();
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.B(this.a, 1);
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.x(this.a).setRefreshing(0);
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.s(this.a).i();
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.B(this.a, 1);
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.x(this.a).setRefreshing(0);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        if (((com.yunke.entity.YunkeListEntity) p5.getData()).getDataDataList() != null) {
            ((com.yunke.entity.YunkeListEntity) p5.getData()).getDataDataList().size();
            com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.r(this.a).f(((com.yunke.entity.YunkeListEntity) p5.getData()).getDataDataList());
            com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.s(this.a).k();
            if (((com.yunke.entity.YunkeListEntity) p5.getData()).getDataDataList().size() > 0) {
                com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment v0_12 = this.a;
                com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.E(v0_12, (com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.y(v0_12) + 1));
            }
            int v5_5;
            if (((com.yunke.entity.YunkeListEntity) p5.getData()).getDataDataList().size() != 0) {
                v5_5 = 0;
            } else {
                v5_5 = 1;
            }
            this.a.V(v5_5);
        }
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.B(this.a, 1);
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.x(this.a).setRefreshing(0);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
