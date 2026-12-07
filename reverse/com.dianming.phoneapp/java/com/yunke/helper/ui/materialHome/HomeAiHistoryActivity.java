package com.yunke.helper.ui.materialHome;
public final class HomeAiHistoryActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityHomeAiHistoryBinding a;
    private com.yunke.helper.ui.materialHome.adapter.HomeAiHistoryAdapter b;
    private final kotlin.Lazy c;

    static HomeAiHistoryActivity()
    {
        return;
    }

    public HomeAiHistoryActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel), new com.yunke.helper.ui.materialHome.HomeAiHistoryActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.HomeAiHistoryActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.HomeAiHistoryActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.HomeAiHistoryActivity p0)
    {
        com.yunke.helper.ui.materialHome.HomeAiHistoryActivity.O(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityHomeAiHistoryBinding K(com.yunke.helper.ui.materialHome.HomeAiHistoryActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.HomeAiHistoryAdapter L(com.yunke.helper.ui.materialHome.HomeAiHistoryActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel M(com.yunke.helper.ui.materialHome.HomeAiHistoryActivity p0)
    {
        return p0.N();
    }

    private final com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel N()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel) this.c.getValue());
    }

    private static final void O(com.yunke.helper.ui.materialHome.HomeAiHistoryActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.N().g(1);
        return;
    }

    public final void initLiveData()
    {
        com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel.h(this.N(), 0, 1, 0);
        this.N().e();
        this.N().f().observe(this, new com.yunke.helper.ui.materialHome.HomeAiHistoryActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeAiHistoryActivity$initLiveData$1(this)));
        this.N().d().observe(this, new com.yunke.helper.ui.materialHome.HomeAiHistoryActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeAiHistoryActivity$initLiveData$2(this)));
        return;
    }

    public final void initRv()
    {
        this.b = new com.yunke.helper.ui.materialHome.adapter.HomeAiHistoryAdapter();
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_5 = this.a;
        com.yunke.helper.ui.databinding.ActivityHomeAiHistoryBinding v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        int v3_3 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        if (v3_3 != 0) {
            v0_3.setDrawable(v3_3);
        }
        int v3_4 = this.a;
        if (v3_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        v3_4.rv.addItemDecoration(v0_3);
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_6 = v0_4.rv;
        int v3_6 = this.b;
        if (v3_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_6 = 0;
        }
        v0_6.setAdapter(v3_6);
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_7 = this.a;
        if (v0_7 != null) {
            v2 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.rvSrl.setOnRefreshListener(new com.yunke.helper.ui.materialHome.c(this));
        return;
    }

    protected void initView()
    {
        com.yunke.helper.MyTitleBar v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "AI点数明细");
        this.initRv();
        this.initLiveData();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityHomeAiHistoryBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…s@HomeAiHistoryActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
