package com.yunke.view;
 class RefreshAndLoadMoreRecyclerViewActivity$a extends com.yunke.net.a {
    final synthetic com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity a;

    RefreshAndLoadMoreRecyclerViewActivity$a(com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.K(this.a).i();
        com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.M(this.a, 1);
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.K(this.a).i();
        com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.M(this.a, 1);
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
            com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.J(this.a).a(((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList());
            com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.K(this.a).g(((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList().size());
            if (((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList().size() > 0) {
                com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity v4_5 = this.a;
                com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.N(v4_5, (com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.L(v4_5) + 1));
            }
        }
        com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.M(this.a, 1);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
