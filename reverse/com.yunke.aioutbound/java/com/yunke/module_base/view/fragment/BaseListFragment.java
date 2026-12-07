package com.yunke.module_base.view.fragment;
public abstract class BaseListFragment extends com.yunke.module_base.view.fragment.ViewModelFragment {
    private final kotlin.Lazy mAdapter$delegate;
    private java.util.List mList;

    public BaseListFragment()
    {
        this.mAdapter$delegate = kotlin.LazyKt.lazy(new f(this, 9));
        this.mList = new java.util.ArrayList();
        return;
    }

    public static final synthetic android.content.Context access$getMContext(com.yunke.module_base.view.fragment.BaseListFragment p0)
    {
        return p0.getMContext();
    }

    public static synthetic kotlin.Unit k(com.yunke.module_base.view.fragment.BaseListFragment p0, Boolean p1)
    {
        return com.yunke.module_base.view.fragment.BaseListFragment.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic com.yunke.module_base.view.adapter.BaseAdapter l(com.yunke.module_base.view.fragment.BaseListFragment p0)
    {
        return com.yunke.module_base.view.fragment.BaseListFragment.mAdapter_delegate$lambda$0(p0);
    }

    public static synthetic kotlin.Unit m(com.yunke.module_base.view.fragment.BaseListFragment p0, Boolean p1)
    {
        return com.yunke.module_base.view.fragment.BaseListFragment.setLiveDataListener$lambda$1(p0, p1);
    }

    private static final com.yunke.module_base.view.adapter.BaseAdapter mAdapter_delegate$lambda$0(com.yunke.module_base.view.fragment.BaseListFragment p0)
    {
        return p0.getBaseAdapter();
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.module_base.view.fragment.BaseListFragment p0, Boolean p1)
    {
        kotlin.Unit v0_1 = p0.getRefreshLayout();
        if (v0_1 != null) {
            v0_1.finishRefresh(1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.module_base.view.fragment.BaseListFragment p0, Boolean p1)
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
        return new androidx.recyclerview.widget.LinearLayoutManager(this.getContext());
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
        androidx.recyclerview.widget.RecyclerView v0_0 = this.getRecyclerView();
        if (v0_0 != null) {
            v0_0.setLayoutManager(this.getLayoutManager());
        }
        androidx.recyclerview.widget.RecyclerView v0_2 = this.getMAdapter();
        if (v0_2 != null) {
            v0_2.setList(this.mList);
        }
        androidx.recyclerview.widget.RecyclerView v0_1 = this.getRecyclerView();
        if (v0_1 != null) {
            v0_1.setAdapter(this.getMAdapter());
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
            v0.setOnRefreshLoadMoreListener(new com.yunke.module_base.view.fragment.BaseListFragment$setListener$1(this));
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
                v0_3.observe(this, new com.yunke.module_base.view.fragment.BaseListFragment$sam$androidx_lifecycle_Observer$0(new wn(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_0 = this.viewModel();
        if (v0_0 != null) {
            androidx.lifecycle.MutableLiveData v0_1 = v0_0.getLoadMoreLiveData();
            if (v0_1 != null) {
                v0_1.observe(this, new com.yunke.module_base.view.fragment.BaseListFragment$sam$androidx_lifecycle_Observer$0(new wn(this, 1)));
            }
        }
        return;
    }
}
