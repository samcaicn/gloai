package com.yunke.helper.ui.redenvelopes;
public final class RedEnvelopesListActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int h = 8;
    private com.yunke.helper.ui.databinding.ActivityRedenvelopesListBinding a;
    private com.yunke.helper.ui.redenvelopes.adapter.RedEnvelopesListAdapter b;
    private int c;
    private final int d;
    private com.chad.library.adapter.base.listener.OnLoadMoreListener e;
    private com.chad.library.adapter.base.listener.OnItemClickListener f;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener g;

    static RedEnvelopesListActivity()
    {
        return;
    }

    public RedEnvelopesListActivity()
    {
        this.c = 1;
        this.d = 10;
        this.e = new com.yunke.helper.ui.redenvelopes.j(this);
        this.f = new com.yunke.helper.ui.redenvelopes.k(this);
        this.g = new com.yunke.helper.ui.redenvelopes.l(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p0)
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.a0(p0);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.f0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.b0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p0)
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.d0(p0);
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.c0(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityRedenvelopesListBinding O(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.redenvelopes.adapter.RedEnvelopesListAdapter P(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p0)
    {
        return p0.b;
    }

    public static final synthetic String Q(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p0, double p1)
    {
        return p0.V(p1);
    }

    public static final synthetic int R(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p0)
    {
        return p0.c;
    }

    public static final synthetic int S(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p0)
    {
        return p0.d;
    }

    public static final synthetic void T(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    private final void U()
    {
        com.yunke.common.net.d.witchNewWxz().K1(new com.yunke.common.net.request.PagingBody().pageNum(this.c).pageSize(this.d)).enqueue(new com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity$getData$1(this));
        return;
    }

    private final String V(double p3)
    {
        java.text.DecimalFormat v0_1 = new java.text.DecimalFormat("0.00");
        v0_1.setRoundingMode(java.math.RoundingMode.FLOOR);
        return v0_1.format(p3);
    }

    private final void Y()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.redenvelopes.adapter.RedEnvelopesListAdapter();
        this.b = v0_1;
        v0_1.setAnimationEnable(1);
        androidx.recyclerview.widget.RecyclerView v0_2 = this.b;
        com.yunke.helper.ui.redenvelopes.adapter.RedEnvelopesListAdapter v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        androidx.recyclerview.widget.RecyclerView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.getLoadMoreModule().setOnLoadMoreListener(this.e);
        androidx.recyclerview.widget.RecyclerView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_5 = 0;
        }
        v0_5.setOnItemClickListener(this.f);
        androidx.recyclerview.widget.RecyclerView v0_6 = this.b;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        v0_6.setOnItemChildClickListener(this.g);
        androidx.recyclerview.widget.RecyclerView v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_7 = 0;
        }
        v0_7.addChildClickViewIds(new int[] {2131362623, 2131362624, 2131362626}));
        androidx.recyclerview.widget.RecyclerView v0_8 = this.b;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_8 = 0;
        }
        v0_8.getLoadMoreModule().setAutoLoadMore(1);
        androidx.recyclerview.widget.RecyclerView v0_10 = this.b;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_10 = 0;
        }
        v0_10.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(0);
        androidx.recyclerview.widget.RecyclerView v0_13 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        com.yunke.helper.ui.redenvelopes.adapter.RedEnvelopesListAdapter v1_2 = androidx.core.content.ContextCompat.getDrawable(this, 2131232642);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0_13.setDrawable(v1_2);
        com.yunke.helper.ui.redenvelopes.adapter.RedEnvelopesListAdapter v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.rvMsg.addItemDecoration(v0_13);
        androidx.recyclerview.widget.RecyclerView v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.rvMsg.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.RecyclerView v0_16 = this.a;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_17 = v0_16.rvMsg;
        com.yunke.helper.ui.redenvelopes.adapter.RedEnvelopesListAdapter v1_7 = this.b;
        if (v1_7 != null) {
            v3 = v1_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_17.setAdapter(v3);
        return;
    }

    private final void Z()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity$initTitleBar$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.a(this, "发红包");
        com.yunke.view.TitlebarUI v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titlebar.setTitleClickListener(new com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity$initTitleBar$1(this));
        return;
    }

    private static final void a0(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.refresh();
        return;
    }

    private static final void b0(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        String v2_1 = p1.b;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_1 = 0;
        }
        String v2_4 = ((com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity) v2_1.getData().get(p4));
        switch (p3.getId()) {
            case 2131362623:
                com.yunke.helper.dialog.RedEnvelopesPosterDialog v3_7 = new android.content.Intent(p1, com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity);
                v3_7.putExtra("data", v2_4);
                p1.startActivity(v3_7);
                return;
            case 2131362624:
                com.yunke.helper.dialog.RedEnvelopesPosterDialog v3_5 = new android.content.Intent(p1, com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity);
                v3_5.putExtra("data", v2_4);
                v3_5.putExtra("type", 1);
                p1.startActivity(v3_5);
                return;
            case 2131362625:
            default:
                return;
            case 2131362626:
                com.yunke.helper.dialog.RedEnvelopesPosterDialog v3_3 = new com.yunke.helper.dialog.RedEnvelopesPosterDialog();
                android.os.Bundle v4_3 = new android.os.Bundle();
                v4_3.putSerializable("data", v2_4);
                v3_3.setArguments(v4_3);
                v3_3.show(p1.getSupportFragmentManager(), "");
                return;
        }
    }

    private static final void c0(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (com.yunke.helper.j.c().h()) {
            android.content.Intent v1_4 = new android.content.Intent(p0, com.yunke.helper.ui.web.RedEnvelopesWebActivity);
            String v2_0 = p0.b;
            if (v2_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v2_0 = 0;
            }
            v1_4.putExtra("id", ((com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity) v2_0.getData().get(p3)).getId());
            p0.startActivity(v1_4);
        }
        return;
    }

    private static final void d0(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.U();
        return;
    }

    private final void e0()
    {
        android.widget.TextView v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvSendBtn.setOnClickListener(new com.yunke.helper.ui.redenvelopes.m(this));
        return;
    }

    private static final void f0(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.startActivityForResult(new android.content.Intent(p1, com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity), 256);
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener W()
    {
        return this.f;
    }

    public final com.chad.library.adapter.base.listener.OnLoadMoreListener X()
    {
        return this.e;
    }

    protected void initView()
    {
        com.yunke.view.PTRefresh v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.redenvelopes.i(this));
        this.Z();
        this.Y();
        this.e0();
        return;
    }

    protected void onActivityResult(int p1, int p2, android.content.Intent p3)
    {
        super.onActivityResult(p1, p2, p3);
        if ((p1 == 256) && (p2 == -1)) {
            this.refresh();
        }
        return;
    }

    protected void refresh()
    {
        com.chad.library.adapter.base.module.BaseLoadMoreModule v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.srlRefresh.setRefreshing(1);
        this.c = 1;
        com.chad.library.adapter.base.module.BaseLoadMoreModule v0_1 = this.b;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v1_0.getLoadMoreModule().setEnableLoadMore(0);
        this.U();
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityRedenvelopesListBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…edEnvelopesListActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }

    public final void setOnLoadMoreListener(com.chad.library.adapter.base.listener.OnLoadMoreListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }
}
