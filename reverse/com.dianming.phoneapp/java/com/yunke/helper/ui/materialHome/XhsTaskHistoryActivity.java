package com.yunke.helper.ui.materialHome;
public final class XhsTaskHistoryActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityXhsTaskHistoryBinding a;
    private com.yunke.helper.ui.materialHome.adapter.XhsTaskHistoryAdapter b;
    private final kotlin.Lazy c;
    private String d;

    static XhsTaskHistoryActivity()
    {
        return;
    }

    public XhsTaskHistoryActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel), new com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = "";
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity p0)
    {
        com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity.P(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityXhsTaskHistoryBinding K(com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.XhsTaskHistoryAdapter L(com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity p0)
    {
        return p0.b;
    }

    public static final synthetic String M(com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel N(com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity p0)
    {
        return p0.O();
    }

    private final com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel O()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel) this.c.getValue());
    }

    private static final void P(com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel v0_1 = p4.O();
        String v4_1 = p4.d;
        if (v4_1 == null) {
            v4_1 = "";
        }
        com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel.b(v0_1, v4_1, 0, 2, 0);
        return;
    }

    private final void initRv()
    {
        this.b = new com.yunke.helper.ui.materialHome.adapter.XhsTaskHistoryAdapter();
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_5 = this.a;
        com.yunke.helper.ui.databinding.ActivityXhsTaskHistoryBinding v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        int v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        int v3_5 = this.a;
        if (v3_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.rv.addItemDecoration(v0_3);
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_6 = v0_4.rv;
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
        v2.rvSrl.setOnRefreshListener(new com.yunke.helper.ui.materialHome.c0(this));
        return;
    }

    public final void initLiveData()
    {
        this.O().c().observe(this, new com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity$initLiveData$1(this)));
        return;
    }

    protected void initView()
    {
        com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel v0_2;
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity$initView$1(this));
        com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel v0_1 = this.getIntent();
        String v2_0 = "";
        if (v0_1 == null) {
            v0_2 = "";
        } else {
            v0_2 = v0_1.getStringExtra("taskKey");
            if (v0_2 == null) {
            }
        }
        this.d = v0_2;
        this.initRv();
        com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel v0_3 = this.O();
        int v3_1 = this.d;
        if (v3_1 != 0) {
            v2_0 = v3_1;
        }
        com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel.b(v0_3, v2_0, 0, 2, 0);
        this.initLiveData();
        return;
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityXhsTaskHistoryBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…@XhsTaskHistoryActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
