package com.yunke.module_base.view.activity;
public abstract class BaseListActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private final kotlin.Lazy mAdapter$delegate;
    private java.util.List mList;

    public BaseListActivity()
    {
        this.mAdapter$delegate = kotlin.LazyKt.lazy(new f(this, 8));
        this.mList = new java.util.ArrayList();
        return;
    }

    public static synthetic kotlin.Unit l(com.yunke.module_base.view.activity.BaseListActivity p0, Boolean p1)
    {
        return com.yunke.module_base.view.activity.BaseListActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.module_base.view.activity.BaseListActivity p0, Boolean p1)
    {
        return com.yunke.module_base.view.activity.BaseListActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    private static final com.yunke.module_base.view.adapter.BaseAdapter mAdapter_delegate$lambda$0(com.yunke.module_base.view.activity.BaseListActivity p0)
    {
        return p0.getBaseAdapter();
    }

    public static synthetic com.yunke.module_base.view.adapter.BaseAdapter n(com.yunke.module_base.view.activity.BaseListActivity p0)
    {
        return com.yunke.module_base.view.activity.BaseListActivity.mAdapter_delegate$lambda$0(p0);
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.module_base.view.activity.BaseListActivity p0, Boolean p1)
    {
        kotlin.Unit v0_1 = p0.getRefreshLayout();
        if (v0_1 != null) {
            v0_1.finishRefresh(1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.module_base.view.activity.BaseListActivity p0, Boolean p1)
    {
        kotlin.Unit v0_1 = p0.getRefreshLayout();
        if (v0_1 != null) {
            v0_1.finishLoadMore(1);
        }
        return kotlin.Unit.INSTANCE;
    }

    public abstract com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter();

    public androidx.recyclerview.widget.RecyclerView$LayoutManager getLayoutManager()
    {
        return new androidx.recyclerview.widget.LinearLayoutManager(this);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getMAdapter()
    {
        return ((com.yunke.module_base.view.adapter.BaseAdapter) this.mAdapter$delegate.getValue());
    }

    public abstract androidx.recyclerview.widget.RecyclerView getRecyclerView();

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        return 0;
    }

    public void initData()
    {
        int v0_0 = this.getRecyclerView();
        if (v0_0 != 0) {
            v0_0.setLayoutManager(this.getLayoutManager());
        }
        this.getMAdapter().setList(this.mList);
        int v0_1 = this.getRecyclerView();
        if (v0_1 != 0) {
            v0_1.setAdapter(this.getMAdapter());
        }
        androidx.recyclerview.widget.RecyclerView v2_1 = this.getRecyclerView();
        if (v2_1 != null) {
            v2_1.setItemAnimator(0);
        }
        return;
    }

    public void setEnableLoadMore(boolean p1)
    {
        com.scwang.smart.refresh.layout.SmartRefreshLayout v0_1 = this.getRefreshLayout();
        if (v0_1 != null) {
            v0_1.setEnableLoadMore(p1);
        }
        return;
    }

    public void setEnableRefresh(boolean p1)
    {
        com.scwang.smart.refresh.layout.SmartRefreshLayout v0_1 = this.getRefreshLayout();
        if (v0_1 != null) {
            v0_1.setEnableRefresh(p1);
        }
        return;
    }

    public void setListener()
    {
        com.scwang.smart.refresh.layout.SmartRefreshLayout v0 = this.getRefreshLayout();
        if (v0 != null) {
            v0.setOnRefreshLoadMoreListener(new com.yunke.module_base.view.activity.BaseListActivity$setListener$1(this));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_2 = this.viewModel();
        if (v0_2 != null) {
            androidx.lifecycle.MutableLiveData v0_3 = v0_2.getRefreshLiveData();
            if (v0_3 != null) {
                v0_3.observe(this, new com.yunke.module_base.view.activity.BaseListActivity$sam$androidx_lifecycle_Observer$0(new vn(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_0 = this.viewModel();
        if (v0_0 != null) {
            androidx.lifecycle.MutableLiveData v0_1 = v0_0.getLoadMoreLiveData();
            if (v0_1 != null) {
                v0_1.observe(this, new com.yunke.module_base.view.activity.BaseListActivity$sam$androidx_lifecycle_Observer$0(new vn(this, 1)));
            }
        }
        return;
    }
}
