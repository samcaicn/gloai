package com.yunke.helper.ui;
public abstract class RefreshAddressBookRecyclerViewFragment extends com.yunke.helper.ui.base.BaseOldFragment implements androidx.swiperefreshlayout.widget.SwipeRefreshLayout$OnRefreshListener {
    public static final int z;
    protected androidx.recyclerview.widget.RecyclerView e;
    private com.yunke.wrapper.LoadMoreWrapper f;
    private com.yunke.helper.ui.AddressBookBaseRecyclerAdapter g;
    private androidx.recyclerview.widget.LinearLayoutManager h;
    private androidx.swiperefreshlayout.widget.SwipeRefreshLayout i;
    protected android.widget.LinearLayout j;
    private android.widget.LinearLayout k;
    private android.widget.RadioGroup l;
    private android.widget.RadioButton m;
    private java.util.ArrayList n;
    protected android.widget.LinearLayout o;
    private android.widget.LinearLayout p;
    private android.widget.Button q;
    private int r;
    private final int s;
    private boolean t;
    protected int u;
    private android.widget.RelativeLayout v;
    private boolean w;
    private String x;
    private int y;

    public RefreshAddressBookRecyclerViewFragment()
    {
        this.r = 1;
        this.s = 10;
        this.t = 1;
        this.w = 0;
        this.x = "";
        return;
    }

    static bridge synthetic void A(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0, java.util.ArrayList p1)
    {
        p0.n = p1;
        return;
    }

    static bridge synthetic void B(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0, boolean p1)
    {
        p0.t = p1;
        return;
    }

    static bridge synthetic void C(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0, int p1)
    {
        p0.y = p1;
        return;
    }

    static bridge synthetic void D(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0, String p1)
    {
        p0.x = p1;
        return;
    }

    static bridge synthetic void E(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0, int p1)
    {
        p0.r = p1;
        return;
    }

    static bridge synthetic void F(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0, java.util.List p1)
    {
        p0.J(p1);
        return;
    }

    static bridge synthetic void G(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0)
    {
        p0.L();
        return;
    }

    static bridge synthetic void H(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0, java.util.List p1)
    {
        p0.U(p1);
        return;
    }

    private void J(java.util.List p3)
    {
        com.yunke.common.net.d.with().J0(new com.yunke.common.net.request.DeletePhoneBody().setIds(p3)).enqueue(new com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$12(this));
        return;
    }

    private void L()
    {
        if (!this.O()) {
            this.f.g(0);
            return;
        } else {
            this.K();
            return;
        }
    }

    private void U(java.util.List p3)
    {
        new android.app.AlertDialog$Builder(this.b).setTitle("提示").setMessage("删除数据后无法恢复，请确定是否删除").setPositiveButton("确定", new com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$11(this, p3)).setNegativeButton("取消", new com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$10(this)).create().show();
        return;
    }

    static bridge synthetic boolean p(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0)
    {
        return p0.w;
    }

    static bridge synthetic java.util.ArrayList q(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0)
    {
        return p0.n;
    }

    static bridge synthetic com.yunke.helper.ui.AddressBookBaseRecyclerAdapter r(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0)
    {
        return p0.g;
    }

    static bridge synthetic com.yunke.wrapper.LoadMoreWrapper s(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0)
    {
        return p0.f;
    }

    static bridge synthetic int t(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0)
    {
        return p0.y;
    }

    static bridge synthetic String u(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0)
    {
        return p0.x;
    }

    static bridge synthetic android.widget.RadioGroup v(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0)
    {
        return p0.l;
    }

    static bridge synthetic android.widget.RadioButton w(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0)
    {
        return p0.m;
    }

    static bridge synthetic androidx.swiperefreshlayout.widget.SwipeRefreshLayout x(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0)
    {
        return p0.i;
    }

    static bridge synthetic int y(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0)
    {
        return p0.r;
    }

    static bridge synthetic void z(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p0, boolean p1)
    {
        p0.w = p1;
        return;
    }

    protected abstract com.yunke.helper.card.AddressBookCard I(android.view.ViewGroup p0, int p1, android.app.Activity p2);

    protected void K()
    {
        if (this.t) {
            this.t = 0;
            this.S(this.r, 10, new com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$1(this));
            return;
        } else {
            return;
        }
    }

    protected boolean M()
    {
        return 1;
    }

    protected boolean N()
    {
        return 1;
    }

    public boolean O()
    {
        return 1;
    }

    protected android.view.View P()
    {
        return 0;
    }

    public android.view.View Q()
    {
        return 0;
    }

    protected void R()
    {
        if (this.t) {
            this.r = this.u;
            this.t = 0;
            this.i.setRefreshing(1);
            this.S(this.r, 10, new com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$2(this));
            return;
        } else {
            return;
        }
    }

    protected abstract void S(int p0, int p1, com.yunke.net.a p2);

    protected void T()
    {
        return;
    }

    protected void V(boolean p4)
    {
        if (p4 == null) {
            this.p.setVisibility(0);
            this.m.setChecked(0);
            this.l.clearCheck();
            this.o.setVisibility(8);
            if (this.v.getChildCount() > 0) {
                this.v.removeAllViews();
            }
            return;
        } else {
            if ((this.P() != null) && (this.v.getChildCount() == 0)) {
                this.v.addView(this.P());
            }
            this.p.setVisibility(8);
            this.o.setVisibility(0);
            return;
        }
    }

    public void n()
    {
        this.R();
        return;
    }

    public android.view.View o()
    {
        android.view.ViewGroup v0_3 = ((android.view.ViewGroup) android.view.LayoutInflater.from(this.getContext()).inflate(2131559165, 0));
        this.j = ((android.widget.LinearLayout) v0_3.findViewById(2131363927));
        this.k = ((android.widget.LinearLayout) v0_3.findViewById(2131363958));
        this.e = ((androidx.recyclerview.widget.RecyclerView) v0_3.findViewById(2131364389));
        this.i = ((androidx.swiperefreshlayout.widget.SwipeRefreshLayout) v0_3.findViewById(2131364694));
        this.l = ((android.widget.RadioGroup) v0_3.findViewById(2131364268));
        this.m = ((android.widget.RadioButton) v0_3.findViewById(2131364291));
        this.v = ((android.widget.RelativeLayout) v0_3.findViewById(2131364359));
        this.p = ((android.widget.LinearLayout) v0_3.findViewById(2131363925));
        this.o = ((android.widget.LinearLayout) v0_3.findViewById(2131364179));
        this.q = ((android.widget.Button) v0_3.findViewById(2131361952));
        android.widget.LinearLayout v1_40 = new androidx.recyclerview.widget.LinearLayoutManager(this.getContext(), 1, 0);
        this.h = v1_40;
        this.e.setLayoutManager(v1_40);
        android.widget.LinearLayout v1_42 = new com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$3(this, this.getContext());
        this.g = v1_42;
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$9 v2_21 = new com.yunke.wrapper.HeaderAndFooterWrapper(v1_42);
        if (this.Q() != null) {
            v2_21.d(this.Q());
        }
        android.widget.LinearLayout v1_46 = new com.yunke.wrapper.LoadMoreWrapper(v2_21, this.getContext());
        this.f = v1_46;
        v1_46.m(new com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$4(this));
        this.f.l(this.N());
        this.e.setAdapter(this.f);
        if (this.M()) {
            android.widget.LinearLayout v1_0 = new com.yunke.view.DividerLine(1);
            v1_0.b(1);
            v1_0.a(-2236963);
        }
        this.i.setOnRefreshListener(this);
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(72).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date())).setQuery("1")).enqueue(new com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$5(this));
        }
        this.q.setOnClickListener(new com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$6(this));
        this.m.setOnClickListener(new com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$7(this));
        this.j.setOnClickListener(new com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$8(this));
        this.k.setOnClickListener(new com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$9(this));
        this.u = 1;
        this.T();
        return v0_3;
    }

    public void onRefresh()
    {
        this.R();
        return;
    }
}
