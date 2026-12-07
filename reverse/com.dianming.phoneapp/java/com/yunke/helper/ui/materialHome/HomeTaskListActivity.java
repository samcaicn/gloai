package com.yunke.helper.ui.materialHome;
public final class HomeTaskListActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding a;
    private com.yunke.helper.ui.materialHome.adapter.HomeTaskAdapter b;
    private final kotlin.Lazy c;
    private com.chad.library.adapter.base.listener.OnItemClickListener d;

    static HomeTaskListActivity()
    {
        return;
    }

    public HomeTaskListActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel), new com.yunke.helper.ui.materialHome.HomeTaskListActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.HomeTaskListActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.HomeTaskListActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = new com.yunke.helper.ui.materialHome.HomeTaskListActivity$onItemClickListener$1(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.HomeTaskListActivity p0)
    {
        com.yunke.helper.ui.materialHome.HomeTaskListActivity.P(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding K(com.yunke.helper.ui.materialHome.HomeTaskListActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.HomeTaskAdapter L(com.yunke.helper.ui.materialHome.HomeTaskListActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel M(com.yunke.helper.ui.materialHome.HomeTaskListActivity p0)
    {
        return p0.O();
    }

    private final com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel O()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel) this.c.getValue());
    }

    private static final void P(com.yunke.helper.ui.materialHome.HomeTaskListActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.O().d(1);
        return;
    }

    private final void Q()
    {
        com.hjq.bar.TitleBar v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.HomeTaskListActivity$initTitle$1(this));
        return;
    }

    private final void initLiveData()
    {
        this.O().b().observe(this, new com.yunke.helper.ui.materialHome.HomeTaskListActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeTaskListActivity$initLiveData$1(this)));
        return;
    }

    private final void initRv()
    {
        this.b = new com.yunke.helper.ui.materialHome.adapter.HomeTaskAdapter();
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_4 = this.a;
        com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        int v3_3 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        if (v3_3 != 0) {
            v0_3.setDrawable(v3_3);
        }
        int v3_4 = this.b;
        if (v3_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_4 = 0;
        }
        v3_4.setOnItemClickListener(this.d);
        int v3_5 = this.a;
        if (v3_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.rv.addItemDecoration(v0_3);
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_6 = v0_5.rv;
        int v3_7 = this.b;
        if (v3_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_7 = 0;
        }
        v0_6.setAdapter(v3_7);
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_7 = this.a;
        if (v0_7 != null) {
            v2 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.rvSrl.setOnRefreshListener(new com.yunke.helper.ui.materialHome.u(this));
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener N()
    {
        return this.d;
    }

    public final void R(int p10)
    {
        com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel v0_0 = this.a;
        com.yunke.helper.ui.materialHome.adapter.HomeTaskAdapter v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel v0_10 = v0_0.tvAll;
        String v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        String v3_1 = v3_0.tvUnexecuted;
        int v4_0 = this.a;
        if (v4_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        int v4_1 = v4_0.tvNotStarted;
        int v5_0 = this.a;
        if (v5_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        int v5_1 = v5_0.tvSuccess;
        int v6_0 = this.a;
        if (v6_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel v0_2 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v0_10, v3_1, v4_1, v5_1, v6_0.tvBreak}));
        String v3_2 = v0_2.size();
        int v5_2 = 0;
        while(true) {
            int v6_2 = 1;
            if (v5_2 >= v3_2) {
                break;
            }
            int v8;
            android.widget.TextView v7_0 = v0_2.get(v5_2);
            if (v5_2 != p10) {
                v8 = 0;
            } else {
                v8 = 1;
            }
            ((android.widget.TextView) v7_0).setSelected(v8);
            android.widget.TextView v7_2 = v0_2.get(v5_2);
            if (v5_2 != p10) {
                v6_2 = 0;
            }
            ((android.widget.TextView) v7_2).setTypeface(0, v6_2);
            v5_2++;
        }
        if (this.O().c() != p10) {
            com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel v0_5 = this.b;
            if (v0_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_5 = 0;
            }
            v0_5.setNewInstance(0);
            com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel v0_6 = this.a;
            if (v0_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_6 = 0;
            }
            v0_6.rvSrl.setRefreshing(1);
            com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel v0_8 = this.b;
            if (v0_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_8 = 0;
            }
            v0_8.getLoadMoreModule().setOnLoadMoreListener(0);
            com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel v0_11 = this.b;
            if (v0_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_11 = 0;
            }
            v0_11.getLoadMoreModule().setAutoLoadMore(0);
            com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel v0_13 = this.b;
            if (v0_13 != null) {
                v2 = v0_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v2.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(0);
            this.O().f(p10);
            this.O().d(1);
        }
        return;
    }

    protected void initView()
    {
        this.Q();
        this.initRv();
        this.initLiveData();
        com.yunke.util.LogUtils v0_7 = this.a;
        int v1_0 = 0;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvAll.setOnClickListener(this);
        com.yunke.util.LogUtils v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvBreak.setOnClickListener(this);
        com.yunke.util.LogUtils v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvSuccess.setOnClickListener(this);
        com.yunke.util.LogUtils v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvNotStarted.setOnClickListener(this);
        com.yunke.util.LogUtils v0_6 = this.a;
        if (v0_6 != null) {
            v1_0 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvUnexecuted.setOnClickListener(this);
        com.yunke.util.LogUtils v0_9 = this.getIntent();
        int v1_1 = 1;
        if (v0_9 != null) {
            v1_1 = v0_9.getIntExtra("type", 1);
        }
        String v2_2 = new StringBuilder();
        v2_2.append("--ss--");
        v2_2.append(v1_1);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        this.R(v1_1);
        return;
    }

    public void onClick(android.view.View p5)
    {
        int v5_2;
        int v0_0 = 0;
        if (p5 == 0) {
            v5_2 = 0;
        } else {
            v5_2 = Integer.valueOf(p5.getId());
        }
        com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding v1_2 = v1_0.tvAll.getId();
        if ((v5_2 == 0) || (v5_2.intValue() != v1_2)) {
            com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding v1_3 = this.a;
            if (v1_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding v1_5 = v1_3.tvUnexecuted.getId();
            if ((v5_2 == 0) || (v5_2.intValue() != v1_5)) {
                com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding v1_6 = this.a;
                if (v1_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_6 = 0;
                }
                com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding v1_8 = v1_6.tvNotStarted.getId();
                if ((v5_2 == 0) || (v5_2.intValue() != v1_8)) {
                    com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding v1_9 = this.a;
                    if (v1_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_9 = 0;
                    }
                    com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding v1_11 = v1_9.tvSuccess.getId();
                    if ((v5_2 == 0) || (v5_2.intValue() != v1_11)) {
                        com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding v1_12 = this.a;
                        if (v1_12 != null) {
                            v0_0 = v1_12;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        int v0_2 = v0_0.tvBreak.getId();
                        if ((v5_2 != 0) && (v5_2.intValue() == v0_2)) {
                            this.R(4);
                        }
                        return;
                    } else {
                        this.R(3);
                        return;
                    }
                } else {
                    this.R(2);
                    return;
                }
            } else {
                this.R(1);
                return;
            }
        } else {
            this.R(0);
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityHomeTaskListBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…is@HomeTaskListActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }
}
