package com.yunke.helper.ui.materialHome.aiWork;
public final class AiCustomerProfileHistoryActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityAiCustomerProfileHistoryBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileHistoryAdapter c;
    private String d;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener e;

    static AiCustomerProfileHistoryActivity()
    {
        return;
    }

    public AiCustomerProfileHistoryActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileHistoryViewModel), new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileHistoryActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileHistoryActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileHistoryActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = "";
        this.e = new com.yunke.helper.ui.materialHome.aiWork.k(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileHistoryActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileHistoryActivity.P(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileHistoryAdapter K(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileHistoryActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileHistoryViewModel L(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileHistoryActivity p0)
    {
        return p0.O();
    }

    public static final synthetic String M(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileHistoryActivity p0)
    {
        return p0.d;
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileHistoryViewModel O()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileHistoryViewModel) this.b.getValue());
    }

    private static final void P(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileHistoryActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        if (p3.getId() == 2131365655) {
            com.lxj.xpopup.XPopup$Builder v2_2 = new com.lxj.xpopup.XPopup$Builder(p1);
            String v0_1 = p1.c;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_1 = 0;
            }
            String v4_3 = ((com.yunke.common.net.entity.CustomerProfileHistoryEntity) v0_1.getData().get(p4)).getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "mAdapter.data[position].id");
            v2_2.r(new com.yunke.helper.dialog.AiCustomerProfileDialog(p1, v4_3)).P();
        }
        return;
    }

    private final void initLiveData()
    {
        this.O().a(this.d, 1);
        this.O().c().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileHistoryActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileHistoryActivity$initLiveData$1(this)));
        return;
    }

    private final void initRv()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileHistoryAdapter();
        this.c = v0_1;
        v0_1.addChildClickViewIds(new int[] {2131365655}));
        androidx.recyclerview.widget.RecyclerView v0_2 = this.c;
        com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileHistoryAdapter v2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setOnItemChildClickListener(this.e);
        androidx.recyclerview.widget.RecyclerView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = v0_5.rv;
        com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileHistoryAdapter v3_2 = this.c;
        if (v3_2 != null) {
            v2 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_6.setAdapter(v2);
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener N()
    {
        return this.e;
    }

    protected void initView()
    {
        com.hjq.bar.TitleBar v0_5 = this.getIntent().getStringExtra("wxid");
        if (v0_5 == null) {
            v0_5 = "";
        }
        this.d = v0_5;
        com.hjq.bar.TitleBar v0_1 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileHistoryActivity$initView$1 v1_1 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        com.hjq.bar.TitleBar v0_2 = v0_1.tvTitle;
        String v3_1 = this.getIntent().getIntExtra("count", 0);
        StringBuilder v4_2 = new StringBuilder();
        v4_2.append("画像历史分析(");
        v4_2.append(v3_1);
        v4_2.append(")");
        v0_2.setText(v4_2.toString());
        this.initRv();
        this.initLiveData();
        com.hjq.bar.TitleBar v0_3 = this.a;
        if (v0_3 != null) {
            v1_1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileHistoryActivity$initView$1(this));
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiCustomerProfileHistoryBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…rProfileHistoryActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }
}
