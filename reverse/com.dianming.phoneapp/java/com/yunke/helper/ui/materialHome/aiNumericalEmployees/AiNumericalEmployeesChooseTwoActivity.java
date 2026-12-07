package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesChooseTwoActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesChooseBinding a;
    private final kotlin.Lazy b;
    private boolean c;
    private java.util.List d;
    private com.yunke.repository.model.GetChooseEnterpriseBodyModel e;

    static AiNumericalEmployeesChooseTwoActivity()
    {
        return;
    }

    public AiNumericalEmployeesChooseTwoActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = new java.util.ArrayList();
        return;
    }

    public static final synthetic void J(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity p0)
    {
        p0.P();
        return;
    }

    public static final synthetic void K(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity p0)
    {
        p0.Q();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesChooseBinding L(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.repository.model.GetChooseEnterpriseBodyModel M(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity p0)
    {
        return p0.e;
    }

    public static final synthetic boolean N(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity p0)
    {
        return p0.c;
    }

    public static final synthetic void O(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity p0, com.yunke.repository.model.GetChooseEnterpriseBodyModel p1)
    {
        p0.e = p1;
        return;
    }

    private final void P()
    {
        this.finish();
        return;
    }

    private final void Q()
    {
        this.T();
        return;
    }

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel S()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel) this.b.getValue());
    }

    private final void T()
    {
        androidx.viewpager2.widget.ViewPager2 v0_0 = this.a;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity$initViewPager$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clMy.setVisibility(8);
        androidx.viewpager2.widget.ViewPager2 v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clMyTitle.setVisibility(8);
        androidx.viewpager2.widget.ViewPager2 v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clTable.setVisibility(8);
        androidx.viewpager2.widget.ViewPager2 v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.vp.setAdapter(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity$initViewPager$1(this));
        return;
    }

    public final java.util.List R()
    {
        return this.d;
    }

    public final void U(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }

    protected void initView()
    {
        this.d.add("数智员工");
        androidx.lifecycle.MutableLiveData v0_8 = this.getIntent();
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity$initView$2 v1_1 = 0;
        if ((v0_8 != null) && (v0_8.getBooleanExtra("isFromGetDetails", 0) == 1)) {
            v1_1 = 1;
        }
        this.c = v1_1;
        androidx.lifecycle.MutableLiveData v0_1 = this.a;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity$initView$2 v1_2 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titleBar.D(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity$initView$1(this));
        androidx.lifecycle.MutableLiveData v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvEnterprise.setOnClickListener(this);
        androidx.lifecycle.MutableLiveData v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvMy.setOnClickListener(this);
        androidx.lifecycle.MutableLiveData v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvMyTitle.setOnClickListener(this);
        androidx.lifecycle.MutableLiveData v0_10 = this.a;
        if (v0_10 != null) {
            v1_2 = v0_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_2.ivCreate.setOnClickListener(this);
        this.S().o();
        this.S().X().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseTwoActivity$initView$2(this)));
        return;
    }

    public void onClick(android.view.View p1)
    {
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesChooseBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…loyeesChooseTwoActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
