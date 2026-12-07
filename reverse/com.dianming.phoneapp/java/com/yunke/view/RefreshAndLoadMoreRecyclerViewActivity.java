package com.yunke.view;
public abstract class RefreshAndLoadMoreRecyclerViewActivity extends com.yunke.view.YunkeBaseActivity implements com.yunke.view.l, androidx.swiperefreshlayout.widget.SwipeRefreshLayout$OnRefreshListener, com.yunke.view.TitlebarUI$a {
    protected androidx.recyclerview.widget.RecyclerView a;
    protected com.yunke.view.k b;
    private com.yunke.wrapper.LoadMoreWrapper c;
    private com.yunke.view.BaseRecyclerAdapter d;
    private androidx.recyclerview.widget.LinearLayoutManager e;
    protected androidx.swiperefreshlayout.widget.SwipeRefreshLayout f;
    protected int g;
    private android.widget.RelativeLayout h;
    private int i;
    private int j;
    private boolean k;

    public RefreshAndLoadMoreRecyclerViewActivity()
    {
        this.i = 1;
        this.j = 10;
        this.k = 1;
        return;
    }

    static bridge synthetic com.yunke.view.BaseRecyclerAdapter J(com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic com.yunke.wrapper.LoadMoreWrapper K(com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity p0)
    {
        return p0.c;
    }

    static bridge synthetic int L(com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic void M(com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity p0, boolean p1)
    {
        p0.k = p1;
        return;
    }

    static bridge synthetic void N(com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity p0, int p1)
    {
        p0.i = p1;
        return;
    }

    static bridge synthetic void O(com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity p0)
    {
        p0.T();
        return;
    }

    static bridge synthetic void P(com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity p0, boolean p1)
    {
        p0.d0(p1);
        return;
    }

    private void R()
    {
        this.finish();
        return;
    }

    private void T()
    {
        if (!this.W()) {
            this.c.g(0);
            return;
        } else {
            this.loadData();
            return;
        }
    }

    private void d0(boolean p2)
    {
        if (p2 == null) {
            if (this.h.getChildCount() > 0) {
                this.h.removeAllViews();
            }
        } else {
            if ((this.Y() != null) && (this.h.getChildCount() == 0)) {
                this.h.addView(this.Y());
                return;
            }
        }
        return;
    }

    protected void Q()
    {
        return;
    }

    protected abstract com.yunke.view.YunkeCard S(android.view.ViewGroup p0, int p1, android.app.Activity p2);

    protected boolean U()
    {
        return 1;
    }

    protected boolean V()
    {
        return 1;
    }

    public boolean W()
    {
        return 1;
    }

    protected androidx.recyclerview.widget.RecyclerView$ItemDecoration X()
    {
        com.yunke.view.DividerLine v0_1 = new com.yunke.view.DividerLine(1);
        v0_1.b(1);
        v0_1.a(-2236963);
        return v0_1;
    }

    protected android.view.View Y()
    {
        return 0;
    }

    protected com.yunke.view.k Z()
    {
        return 0;
    }

    protected abstract String a0();

    protected abstract void b0(int p0, int p1, com.yunke.net.a p2);

    protected void c0()
    {
        return;
    }

    protected void initView()
    {
        this.a = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(com.yunke.enterprise.R$id.rv));
        this.f = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) this.findViewById(com.yunke.enterprise.R$id.srl));
        this.h = ((android.widget.RelativeLayout) this.findViewById(com.yunke.enterprise.R$id.rl_empty_container));
        this.f.setOnRefreshListener(this);
        androidx.recyclerview.widget.RecyclerView v0_5 = this.Z();
        if (v0_5 == null) {
            this.b = new com.yunke.view.TitlebarUI(this);
        } else {
            this.b = v0_5;
        }
        ((android.widget.FrameLayout) this.findViewById(com.yunke.enterprise.R$id.rl_title_container)).addView(this.b.b());
        this.b.a(this, this.a0());
        androidx.recyclerview.widget.RecyclerView v0_15 = new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0);
        this.e = v0_15;
        this.a.setLayoutManager(v0_15);
        androidx.recyclerview.widget.RecyclerView v0_17 = new com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity$b(this, this);
        this.d = v0_17;
        androidx.recyclerview.widget.RecyclerView$ItemDecoration v1_6 = new com.yunke.wrapper.LoadMoreWrapper(v0_17, this);
        this.c = v1_6;
        v1_6.l(this.V());
        this.c.m(new com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity$c(this));
        this.a.setAdapter(this.c);
        if (this.U()) {
            this.a.addItemDecoration(this.X());
        }
        this.g = 1;
        this.c0();
        this.Q();
        return;
    }

    protected void loadData()
    {
        if (this.k) {
            this.k = 0;
            this.b0(this.i, this.j, new com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity$a(this));
            return;
        } else {
            return;
        }
    }

    public void onRefresh()
    {
        this.refresh();
        return;
    }

    protected void refresh()
    {
        if (this.k) {
            this.i = this.g;
            this.k = 0;
            this.f.setRefreshing(1);
            this.b0(this.i, this.j, new com.yunke.view.RefreshAndLoadMoreRecyclerViewActivity$d(this));
            return;
        } else {
            return;
        }
    }

    protected int setContentId()
    {
        return com.yunke.enterprise.R$layout.activity_refresh_loadmore;
    }

    public void youbian(android.view.View p1)
    {
        return;
    }

    public void zhongjian(android.view.View p1)
    {
        return;
    }

    public void zuobian(android.view.View p1)
    {
        this.R();
        return;
    }
}
