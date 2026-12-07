package com.yunke.helper.ui.materialHome.aiWork;
public final class AutoAnswerSchemeActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityuAutoAnswerSchemeBinding a;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.AutoAnswerSchemeAdapter b;
    private final kotlin.Lazy c;
    private com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity$onItemClickListener$1 d;

    static AutoAnswerSchemeActivity()
    {
        return;
    }

    public AutoAnswerSchemeActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoAnswerSchemeViewModel), new com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = new com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity$onItemClickListener$1(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity.O(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityuAutoAnswerSchemeBinding K(com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.adapter.AutoAnswerSchemeAdapter L(com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoAnswerSchemeViewModel M(com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity p0)
    {
        return p0.N();
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoAnswerSchemeViewModel N()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoAnswerSchemeViewModel) this.c.getValue());
    }

    private static final void O(com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.N().c(1);
        return;
    }

    private final void initLiveData()
    {
        this.N().c(1);
        this.N().a().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AutoAnswerSchemeActivity$initLiveData$1(this)));
        return;
    }

    private final void initRv()
    {
        this.b = new com.yunke.helper.ui.materialHome.aiWork.adapter.AutoAnswerSchemeAdapter();
        com.yunke.material.ui.PTRefresh v0_4 = this.a;
        com.yunke.helper.ui.databinding.ActivityuAutoAnswerSchemeBinding v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        com.yunke.material.ui.PTRefresh v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        int v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        int v3_5 = this.b;
        if (v3_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_5 = 0;
        }
        v3_5.setOnItemClickListener(this.d);
        int v3_6 = this.a;
        if (v3_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_6 = 0;
        }
        v3_6.rv.addItemDecoration(v0_3);
        com.yunke.material.ui.PTRefresh v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        com.yunke.material.ui.PTRefresh v0_6 = v0_5.rv;
        int v3_8 = this.b;
        if (v3_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_8 = 0;
        }
        v0_6.setAdapter(v3_8);
        com.yunke.material.ui.PTRefresh v0_7 = this.a;
        if (v0_7 != null) {
            v2 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.materialHome.aiWork.b5(this));
        return;
    }

    protected void initView()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "自动应答方案");
        this.initRv();
        this.initLiveData();
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.refresh();
        return;
    }

    protected void refresh()
    {
        this.N().c(1);
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityuAutoAnswerSchemeBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…utoAnswerSchemeActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
