package com.yunke.view;
 class RefreshAndLoadMoreRecyclerViewFragment$c extends com.yunke.view.BaseRecyclerAdapter {
    final synthetic com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment c;

    RefreshAndLoadMoreRecyclerViewFragment$c(com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment p1, android.content.Context p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    protected com.yunke.view.YunkeCard e(android.view.ViewGroup p3, int p4)
    {
        com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment v0 = this.c;
        return v0.w(p3, p4, v0.getActivity());
    }
}
