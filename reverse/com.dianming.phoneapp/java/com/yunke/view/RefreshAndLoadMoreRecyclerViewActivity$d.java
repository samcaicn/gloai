package com.yunke.view;
 class RefreshAndLoadMoreRecyclerViewActivity$d extends com.yunke.net.a {
    final synthetic com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity a;

    RefreshAndLoadMoreRecyclerViewActivity$d(com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.K(this.a).i();
        com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.M(this.a, 1);
        this.a.f.setRefreshing(0);
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.K(this.a).i();
        com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.M(this.a, 1);
        this.a.f.setRefreshing(0);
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
            com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.J(this.a).f(((com.yunke.entity.YunkeListEntity) p5.getData()).getDataDataList());
            com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.K(this.a).k();
            if (((com.yunke.entity.YunkeListEntity) p5.getData()).getDataDataList().size() > 0) {
                com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity v0_9 = this.a;
                com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.N(v0_9, (com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.L(v0_9) + 1));
            }
            int v5_5;
            if (((com.yunke.entity.YunkeListEntity) p5.getData()).getDataDataList().size() != 0) {
                v5_5 = 0;
            } else {
                v5_5 = 1;
            }
            com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.P(this.a, v5_5);
        }
        com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity.M(this.a, 1);
        this.a.f.setRefreshing(0);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
