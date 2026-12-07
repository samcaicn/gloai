package com.yunke.helper.ui.poster;
public final class PosterSearchMyDesignActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.ActivityPosterMyDesignSearchBinding a;
    private com.yunke.helper.ui.poster.adapter.PosterMyDesignAdapter b;
    private String c;
    private int d;
    private int e;
    private com.chad.library.adapter.base.listener.OnItemClickListener f;
    private com.chad.library.adapter.base.listener.OnLoadMoreListener g;
    private android.text.TextWatcher h;

    static PosterSearchMyDesignActivity()
    {
        return;
    }

    public PosterSearchMyDesignActivity()
    {
        this.d = 1;
        this.e = 10;
        this.f = new com.yunke.helper.ui.poster.g(this);
        this.g = new com.yunke.helper.ui.poster.h(this);
        this.h = new com.yunke.helper.ui.poster.PosterSearchMyDesignActivity$textWatcher$1(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.W(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.V(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p0)
    {
        com.yunke.helper.ui.poster.PosterSearchMyDesignActivity.X(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.poster.adapter.PosterMyDesignAdapter M(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p0)
    {
        return p0.b;
    }

    public static final synthetic int N(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p0)
    {
        return p0.d;
    }

    public static final synthetic int O(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p0)
    {
        return p0.e;
    }

    public static final synthetic String P(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p0)
    {
        return p0.c;
    }

    public static final synthetic void Q(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p0)
    {
        p0.Y();
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p0, String p1)
    {
        p0.c = p1;
        return;
    }

    private final void U()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.poster.adapter.PosterMyDesignAdapter();
        this.b = v0_1;
        v0_1.setAnimationEnable(0);
        androidx.recyclerview.widget.RecyclerView v0_2 = this.b;
        com.yunke.helper.ui.poster.adapter.PosterMyDesignAdapter v3 = 0;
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
        v0_3.setOnItemClickListener(this.f);
        androidx.recyclerview.widget.RecyclerView v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.getLoadMoreModule().setOnLoadMoreListener(this.g);
        androidx.recyclerview.widget.RecyclerView v0_6 = this.b;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        v0_6.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(0);
        androidx.recyclerview.widget.RecyclerView v0_8 = this.b;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_8 = 0;
        }
        v0_8.setNewInstance(0);
        androidx.recyclerview.widget.RecyclerView v0_9 = this.b;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_9 = 0;
        }
        v0_9.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this, "请输入海报名称"));
        androidx.recyclerview.widget.RecyclerView v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.rvPosterSearch.setLayoutManager(new androidx.recyclerview.widget.StaggeredGridLayoutManager(2, 1));
        androidx.recyclerview.widget.RecyclerView v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.rvPosterSearch.addItemDecoration(new com.yunke.helper.ui.poster.PosterSearchMyDesignActivity$StaggeredGridSpaceItemDecoration(2, com.yunke.helper.ui.DpUtil.a(this, 5), com.yunke.helper.ui.DpUtil.a(this, 21)));
        androidx.recyclerview.widget.RecyclerView v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_15 = v0_14.rvPosterSearch;
        com.yunke.helper.ui.poster.adapter.PosterMyDesignAdapter v1_4 = this.b;
        if (v1_4 != null) {
            v3 = v1_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_15.setAdapter(v3);
        return;
    }

    private static final void V(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private static final void W(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        android.content.Intent v1_2 = new android.content.Intent(p0, com.yunke.helper.ui.poster.PosterDetailsActivity);
        int v2_6 = p0.b;
        if (v2_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_6 = 0;
        }
        v1_2.putExtra("id", ((com.yunke.common.net.entity.PosterEntity) v2_6.getData().get(p3)).getId());
        p0.startActivityForResult(v1_2, 257);
        return;
    }

    private static final void X(com.yunke.helper.ui.poster.PosterSearchMyDesignActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.Y();
        return;
    }

    private final void Y()
    {
        com.yunke.common.net.d.witchNewWxz().C1(new com.yunke.common.net.request.poster.MyDesignBody().pageNum(String.valueOf(this.d)).pageSize(String.valueOf(this.e)).name(this.c)).enqueue(new com.yunke.helper.ui.poster.PosterSearchMyDesignActivity$searchPoster$1(this));
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener T()
    {
        return this.f;
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.poster.i v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.etSearch.addTextChangedListener(this.h);
        this.U();
        android.widget.TextView v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvCancel.setOnClickListener(new com.yunke.helper.ui.poster.i(this));
        return;
    }

    protected void onActivityResult(int p1, int p2, android.content.Intent p3)
    {
        super.onActivityResult(p1, p2, p3);
        if ((p2 == -1) && (p1 == 17)) {
            this.d = 1;
            com.chad.library.adapter.base.module.BaseLoadMoreModule v1_1 = this.b;
            if (v1_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v1_1 = 0;
            }
            v1_1.getLoadMoreModule().setEnableLoadMore(0);
            this.Y();
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityPosterMyDesignSearchBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…rSearchMyDesignActivity))");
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
}
