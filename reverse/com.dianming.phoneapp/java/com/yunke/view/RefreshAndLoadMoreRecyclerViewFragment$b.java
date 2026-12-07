package com.yunke.view;
 class RefreshAndLoadMoreRecyclerViewFragment$b extends com.yunke.net.a {
    final synthetic com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment a;

    RefreshAndLoadMoreRecyclerViewFragment$b(com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment.q(this.a).i();
        com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment.t(this.a, 1);
        com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment.r(this.a).setRefreshing(0);
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment.q(this.a).i();
        com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment.t(this.a, 1);
        com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment.r(this.a).setRefreshing(0);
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
            ((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList().size();
            com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment.p(this.a).f(((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList());
            com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment.q(this.a).k();
            if (((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList().size() > 0) {
                com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment v4_5 = this.a;
                com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment.u(v4_5, (com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment.s(v4_5) + 1));
            }
        }
        com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment.t(this.a, 1);
        com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment.r(this.a).setRefreshing(0);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
