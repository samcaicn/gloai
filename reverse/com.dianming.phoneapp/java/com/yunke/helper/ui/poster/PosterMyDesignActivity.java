package com.yunke.helper.ui.poster;
public final class PosterMyDesignActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.ActivityPosterMyDesignBinding a;
    private com.yunke.helper.ui.poster.adapter.PosterMyDesignAdapter b;
    private int c;
    private int d;
    private com.chad.library.adapter.base.listener.OnItemClickListener e;
    private com.chad.library.adapter.base.listener.OnLoadMoreListener f;

    static PosterMyDesignActivity()
    {
        return;
    }

    public PosterMyDesignActivity()
    {
        this.c = 1;
        this.d = 10;
        this.e = new com.yunke.helper.ui.poster.e(this);
        this.f = new com.yunke.helper.ui.poster.f(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.poster.PosterMyDesignActivity p0)
    {
        com.yunke.helper.ui.poster.PosterMyDesignActivity.X(p0);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.poster.PosterMyDesignActivity p0)
    {
        com.yunke.helper.ui.poster.PosterMyDesignActivity.U(p0);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.poster.PosterMyDesignActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.poster.PosterMyDesignActivity.W(p0, p1, p2, p3);
        return;
    }

    private final void M()
    {
        com.yunke.common.net.d.witchNewWxz().C1(new com.yunke.common.net.request.poster.MyDesignBody().pageNum(String.valueOf(this.c)).pageSize(String.valueOf(this.d))).enqueue(new com.yunke.helper.ui.poster.PosterMyDesignActivity$PosterMyDesign$1(this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityPosterMyDesignBinding N(com.yunke.helper.ui.poster.PosterMyDesignActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.poster.adapter.PosterMyDesignAdapter O(com.yunke.helper.ui.poster.PosterMyDesignActivity p0)
    {
        return p0.b;
    }

    public static final synthetic int P(com.yunke.helper.ui.poster.PosterMyDesignActivity p0)
    {
        return p0.c;
    }

    public static final synthetic int Q(com.yunke.helper.ui.poster.PosterMyDesignActivity p0)
    {
        return p0.d;
    }

    public static final synthetic void R(com.yunke.helper.ui.poster.PosterMyDesignActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    private final void T()
    {
        com.yunke.view.PTRefresh v0_1 = new com.yunke.helper.ui.poster.adapter.PosterMyDesignAdapter();
        this.b = v0_1;
        v0_1.setAnimationEnable(0);
        com.yunke.view.PTRefresh v0_2 = this.b;
        com.yunke.helper.ui.databinding.ActivityPosterMyDesignBinding v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        com.yunke.view.PTRefresh v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setOnItemClickListener(this.e);
        com.yunke.view.PTRefresh v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.getLoadMoreModule().setOnLoadMoreListener(this.f);
        com.yunke.view.PTRefresh v0_6 = this.b;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        v0_6.getLoadMoreModule().setAutoLoadMore(1);
        com.yunke.view.PTRefresh v0_8 = this.b;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_8 = 0;
        }
        v0_8.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(0);
        com.yunke.view.PTRefresh v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.rvPosterMyDesign.setLayoutManager(new androidx.recyclerview.widget.StaggeredGridLayoutManager(2, 1));
        com.yunke.view.PTRefresh v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.rvPosterMyDesign.addItemDecoration(new com.yunke.helper.ui.poster.PosterMyDesignActivity$StaggeredGridSpaceItemDecoration(2, com.yunke.helper.ui.DpUtil.a(this, 13), com.yunke.helper.ui.DpUtil.a(this, 13)));
        com.yunke.view.PTRefresh v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        com.yunke.view.PTRefresh v0_15 = v0_14.rvPosterMyDesign;
        int v4_6 = this.b;
        if (v4_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v4_6 = 0;
        }
        v0_15.setAdapter(v4_6);
        com.yunke.view.PTRefresh v0_16 = this.a;
        if (v0_16 != null) {
            v3 = v0_16;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.srlPosterMyDesign.setOnRefreshListener(new com.yunke.helper.ui.poster.d(this));
        return;
    }

    private static final void U(com.yunke.helper.ui.poster.PosterMyDesignActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.view.PTRefresh v0_1 = p2.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.srlPosterMyDesign.setRefreshing(0);
        p2.refresh();
        return;
    }

    private final void V()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.view.TitlebarUI v0_2 = v0_0.titleBar;
        v0_2.d();
        v0_2.a(this, "我的设计");
        return;
    }

    private static final void W(com.yunke.helper.ui.poster.PosterMyDesignActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        android.content.Intent v1_2 = new android.content.Intent(p0, com.yunke.helper.ui.poster.PosterDetailsActivity);
        int v2_6 = p0.b;
        if (v2_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_6 = 0;
        }
        v1_2.putExtra("id", ((com.yunke.common.net.entity.PosterEntity) v2_6.getData().get(p3)).getId());
        p0.startActivityForResult(v1_2, 16);
        return;
    }

    private static final void X(com.yunke.helper.ui.poster.PosterMyDesignActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.M();
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener S()
    {
        return this.e;
    }

    protected void initView()
    {
        this.V();
        this.T();
        return;
    }

    protected void onActivityResult(int p1, int p2, android.content.Intent p3)
    {
        super.onActivityResult(p1, p2, p3);
        if ((p2 == -1) && (p1 == 16)) {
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
        v0_0.srlPosterMyDesign.setRefreshing(1);
        this.c = 1;
        com.chad.library.adapter.base.module.BaseLoadMoreModule v0_1 = this.b;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v1_0.getLoadMoreModule().setEnableLoadMore(0);
        this.M();
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityPosterMyDesignBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…@PosterMyDesignActivity))");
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
        this.e = p2;
        return;
    }
}
