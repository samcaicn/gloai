package com.yunke.view;
public abstract class RefreshAndLoadMoreRecyclerViewFragment extends com.yunke.view.YunkeBaseFragment implements androidx.swiperefreshlayout.widget.SwipeRefreshLayout$OnRefreshListener {
    protected androidx.recyclerview.widget.RecyclerView e;
    private com.yunke.wrapper.LoadMoreWrapper f;
    private com.yunke.view.BaseRecyclerAdapter g;
    private androidx.recyclerview.widget.LinearLayoutManager h;
    private androidx.swiperefreshlayout.widget.SwipeRefreshLayout i;
    private int j;
    private int k;
    private boolean l;
    protected int m;

    public RefreshAndLoadMoreRecyclerViewFragment()
    {
        this.j = 1;
        this.k = 10;
        this.l = 1;
        return;
    }

    private void B()
    {
        if (this.l) {
            this.j = this.m;
            this.l = 0;
            this.i.setRefreshing(1);
            this.C(this.j, this.k, new com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment$b(this));
            return;
        } else {
            return;
        }
    }

    static bridge synthetic com.yunke.view.BaseRecyclerAdapter p(com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment p0)
    {
        return p0.g;
    }

    static bridge synthetic com.yunke.wrapper.LoadMoreWrapper q(com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment p0)
    {
        return p0.f;
    }

    static bridge synthetic androidx.swiperefreshlayout.widget.SwipeRefreshLayout r(com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment p0)
    {
        return p0.i;
    }

    static bridge synthetic int s(com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment p0)
    {
        return p0.j;
    }

    static bridge synthetic void t(com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment p0, boolean p1)
    {
        p0.l = p1;
        return;
    }

    static bridge synthetic void u(com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment p0, int p1)
    {
        p0.j = p1;
        return;
    }

    static bridge synthetic void v(com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment p0)
    {
        p0.y();
        return;
    }

    private void y()
    {
        if (!this.z()) {
            this.f.g(0);
            return;
        } else {
            this.x();
            return;
        }
    }

    public android.view.View A()
    {
        return 0;
    }

    protected abstract void C(int p0, int p1, com.yunke.net.a p2);

    protected void D()
    {
        return;
    }

    public void n()
    {
        this.B();
        return;
    }

    public android.view.View o()
    {
        android.view.ViewGroup v0_3 = ((android.view.ViewGroup) android.view.LayoutInflater.from(this.getContext()).inflate(com.yunke.enterprise.R$layout.fragment_refresh_loadmore, 0));
        this.e = ((androidx.recyclerview.widget.RecyclerView) v0_3.findViewById(com.yunke.enterprise.R$id.rv));
        this.i = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) v0_3.findViewById(com.yunke.enterprise.R$id.srl));
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v1_6 = new androidx.recyclerview.widget.LinearLayoutManager(this.getContext(), 1, 0);
        this.h = v1_6;
        this.e.setLayoutManager(v1_6);
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v1_8 = new com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment$c(this, this.getContext());
        this.g = v1_8;
        androidx.recyclerview.widget.RecyclerView v2_4 = new com.yunke.wrapper.HeaderAndFooterWrapper(v1_8);
        if (this.A() != null) {
            v2_4.d(this.A());
        }
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v1_13 = new com.yunke.wrapper.LoadMoreWrapper(v2_4, this.getContext());
        this.f = v1_13;
        v1_13.m(new com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment$d(this));
        this.e.setAdapter(this.f);
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v1_16 = new com.yunke.view.DividerLine(1);
        v1_16.b(1);
        v1_16.a(-2236963);
        this.e.addItemDecoration(v1_16);
        this.i.setOnRefreshListener(this);
        this.m = 1;
        this.D();
        return v0_3;
    }

    public void onRefresh()
    {
        this.B();
        return;
    }

    protected abstract com.yunke.view.YunkeCard w(android.view.ViewGroup p0, int p1, android.app.Activity p2);

    protected void x()
    {
        if (this.l) {
            this.l = 0;
            this.C(this.j, this.k, new com.yunke.view.RefreshAndLoadMoreRecyclerViewFragment$a(this));
            return;
        } else {
            return;
        }
    }

    public boolean z()
    {
        return 1;
    }
}
