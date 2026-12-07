package com.yunke.module_base.view.activity;
public final class BaseListActivity$setListener$1 implements com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener {
    final synthetic com.yunke.module_base.view.activity.BaseListActivity this$0;

    public BaseListActivity$setListener$1(com.yunke.module_base.view.activity.BaseListActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onLoadMore(com.scwang.smart.refresh.layout.api.RefreshLayout p1)
    {
        p1.getClass();
        com.yunke.module_base.vm.BaseViewModel v0_2 = this.this$0.viewModel();
        if (v0_2 != null) {
            v0_2.loadMoreData();
        }
        return;
    }

    public void onRefresh(com.scwang.smart.refresh.layout.api.RefreshLayout p1)
    {
        p1.getClass();
        com.yunke.module_base.vm.BaseViewModel v1_2 = this.this$0.viewModel();
        if (v1_2 != null) {
            v1_2.loadData(this.this$0.getContext());
        }
        return;
    }
}
