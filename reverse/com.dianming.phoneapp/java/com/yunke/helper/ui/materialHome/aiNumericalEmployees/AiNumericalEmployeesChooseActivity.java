package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumericalEmployeesChooseActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int j = 8;
    private com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesChooseBinding a;
    private final kotlin.Lazy b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private java.util.List h;
    private com.yunke.repository.model.GetChooseEnterpriseBodyModel i;

    static AiNumericalEmployeesChooseActivity()
    {
        return;
    }

    public AiNumericalEmployeesChooseActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$special$$inlined$viewModels$default$3(0, this));
        this.e = 1;
        this.h = new java.util.ArrayList();
        return;
    }

    public static final synthetic void J(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p0)
    {
        p0.V();
        return;
    }

    public static final synthetic void K(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p0)
    {
        p0.W();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesChooseBinding L(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p0)
    {
        return p0.a;
    }

    public static final synthetic boolean M(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p0)
    {
        return p0.e;
    }

    public static final synthetic boolean N(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p0)
    {
        return p0.c;
    }

    public static final synthetic boolean O(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p0)
    {
        return p0.d;
    }

    public static final synthetic boolean P(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p0)
    {
        return p0.a0();
    }

    public static final synthetic void Q(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p0, boolean p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p0, boolean p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p0, boolean p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p0, com.yunke.repository.model.GetChooseEnterpriseBodyModel p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void U(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity p0, int p1)
    {
        p0.c0(p1);
        return;
    }

    private final void V()
    {
        if (this.c) {
            android.content.Intent v0_2 = new android.content.Intent();
            this.getIntent().setFlags(268468224);
            v0_2.putExtra("isFromGetDetails", 1);
            v0_2.setClass(this, com.yunke.helper.ui.newMain.NewMainActivity);
            this.startActivity(v0_2);
        }
        this.finish();
        return;
    }

    private final void W()
    {
        if ((this.i != null) && ((this.f) && (this.g))) {
            com.yunke.util.j.a("chooseViewPager===", "进入chooseViewPager");
            this.Z(this.i);
            androidx.viewpager2.widget.ViewPager2 v0_1 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            androidx.viewpager2.widget.ViewPager2 v1_1 = 0;
            androidx.viewpager2.widget.ViewPager2 v3_0 = 1;
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_1.getRobotType(), "1")) || (!this.h.contains("自有员工"))) {
                androidx.viewpager2.widget.ViewPager2 v0_7 = this.i;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_7.getRobotType(), "3")) || (!this.h.contains("阿里百炼"))) {
                    this.c0(0);
                    androidx.viewpager2.widget.ViewPager2 v3_1 = this.a;
                    if (v3_1 != null) {
                        v1_1 = v3_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v1_1.vp.setCurrentItem(0);
                } else {
                    this.c0(2);
                    com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesChooseBinding v4_3 = this.a;
                    if (v4_3 != null) {
                        v1_1 = v4_3;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    if (this.h.size() != 2) {
                        v3_0 = 2;
                    }
                    v1_1.vp.setCurrentItem(v3_0);
                    return;
                }
            } else {
                this.c0(1);
                androidx.viewpager2.widget.ViewPager2 v0_16 = this.a;
                if (v0_16 != null) {
                    v1_1 = v0_16;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v1_1.vp.setCurrentItem(1);
                return;
            }
        }
        return;
    }

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel Y()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel) this.b.getValue());
    }

    private final void Z(com.yunke.repository.model.GetChooseEnterpriseBodyModel p8)
    {
        androidx.viewpager2.widget.ViewPager2 v0_0 = this.a;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$initViewPager$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v3_1;
        int v4_0 = 0;
        if (this.h.contains("自有员工")) {
            v3_1 = 0;
        } else {
            v3_1 = 8;
        }
        v0_0.clMy.setVisibility(v3_1);
        androidx.viewpager2.widget.ViewPager2 v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v3_4;
        if (this.h.contains("阿里百炼")) {
            v3_4 = 0;
        } else {
            v3_4 = 8;
        }
        v0_1.clMyTitle.setVisibility(v3_4);
        androidx.viewpager2.widget.ViewPager2 v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        if (this.h.size() == 1) {
            v4_0 = 8;
        }
        v0_3.clTable.setVisibility(v4_0);
        androidx.viewpager2.widget.ViewPager2 v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.vp.setAdapter(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$initViewPager$1(this, p8));
        return;
    }

    private final boolean a0()
    {
        return android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId());
    }

    private final void c0(int p9)
    {
        String v1_2 = new StringBuilder();
        v1_2.append("---left--");
        v1_2.append(p9);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        android.widget.ImageView v0_1 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesChooseBinding v2_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v5_0;
        int v3 = 0;
        if (p9 != 0) {
            v5_0 = 0;
        } else {
            v5_0 = 1;
        }
        v0_1.tvEnterprise.setSelected(v5_0);
        android.widget.ImageView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        int v5_1;
        if (p9 != 1) {
            v5_1 = 0;
        } else {
            v5_1 = 1;
        }
        v0_3.tvMy.setSelected(v5_1);
        android.widget.ImageView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        int v6_0;
        if (p9 != 2) {
            v6_0 = 0;
        } else {
            v6_0 = 1;
        }
        v0_5.tvMyTitle.setSelected(v6_0);
        android.widget.ImageView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        int v6_1;
        if (p9 != 0) {
            v6_1 = 0;
        } else {
            v6_1 = 1;
        }
        v0_7.tvEnterprise.setTypeface(0, v6_1);
        android.widget.ImageView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        int v6_2;
        if (p9 != 1) {
            v6_2 = 0;
        } else {
            v6_2 = 1;
        }
        v0_9.tvMy.setTypeface(0, v6_2);
        android.widget.ImageView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        int v6_3;
        if (p9 != 2) {
            v6_3 = 0;
        } else {
            v6_3 = 1;
        }
        v0_11.tvMyTitle.setTypeface(0, v6_3);
        android.widget.ImageView v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        int v7;
        if (p9 != 0) {
            v7 = 8;
        } else {
            v7 = 0;
        }
        v0_13.ivChooseEnterprise.setVisibility(v7);
        android.widget.ImageView v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        int v4_1;
        if (p9 != 1) {
            v4_1 = 8;
        } else {
            v4_1 = 0;
        }
        v0_15.ivChooseMy.setVisibility(v4_1);
        android.widget.ImageView v0_17 = this.a;
        if (v0_17 != null) {
            v2_0 = v0_17;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (p9 != 2) {
            v3 = 8;
        }
        v2_0.ivChooseMyTitle.setVisibility(v3);
        return;
    }

    public final java.util.List X()
    {
        return this.h;
    }

    public final void b0(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.h = p2;
        return;
    }

    protected void initView()
    {
        this.h.add("数智员工");
        this.h.add("自有员工");
        this.h.add("阿里百炼");
        com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesChooseBinding v1_1 = 0;
        if (com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesAdapter.Companion.a()) {
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_12 = this.a;
            if (v0_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_12 = 0;
            }
            v0_12.ivCreate.setVisibility(8);
        }
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_29;
        this.Y().H();
        this.Y().R();
        this.Y().g();
        this.Y().I().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$initView$1(this)));
        this.Y().S().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$initView$2(this)));
        this.Y().Y().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$initView$3(this)));
        this.Y().X().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$initView$4(this)));
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_27 = this.getIntent();
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$initView$6 v3_11 = 1;
        if ((v0_27 == null) || (v0_27.getBooleanExtra("isFromGetDetails", 0) != 1)) {
            v0_29 = 0;
        } else {
            v0_29 = 1;
        }
        this.c = v0_29;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_30 = this.getIntent();
        if ((v0_30 == null) || (v0_30.getBooleanExtra("onlyOne", 0) != 1)) {
            v3_11 = 0;
        }
        this.d = v3_11;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_32 = this.a;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.titleBar.D(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$initView$5(this));
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_35 = this.a;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.vp.registerOnPageChangeCallback(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity$initView$6(this));
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvEnterprise.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvMy.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvMyTitle.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_9 = this.a;
        if (v0_9 != null) {
            v1_1 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.ivCreate.setOnClickListener(this);
        this.Y().o();
        return;
    }

    public void onBackPressed()
    {
        if (!this.c) {
            super.onBackPressed();
            return;
        } else {
            this.V();
            return;
        }
    }

    public void onClick(android.view.View p6)
    {
        android.content.Intent v6_5;
        Class v0_0 = 0;
        if (p6 == null) {
            v6_5 = 0;
        } else {
            v6_5 = Integer.valueOf(p6.getId());
        }
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        String v1_3 = v1_1.tvEnterprise.getId();
        if ((v6_5 == null) || (v6_5.intValue() != v1_3)) {
            String v1_5 = this.a;
            if (v1_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_5 = 0;
            }
            String v1_7 = v1_5.tvMy.getId();
            int v3_1 = 1;
            if ((v6_5 == null) || (v6_5.intValue() != v1_7)) {
                String v1_8 = this.a;
                if (v1_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_8 = 0;
                }
                String v1_10 = v1_8.tvMyTitle.getId();
                if ((v6_5 == null) || (v6_5.intValue() != v1_10)) {
                    String v1_14 = this.a;
                    if (v1_14 != null) {
                        v0_0 = v1_14;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    Class v0_6 = v0_0.ivCreate.getId();
                    if ((v6_5 != null) && (v6_5.intValue() == v0_6)) {
                        if (this.e) {
                            android.content.Intent v6_13 = new android.content.Intent();
                            if (com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a()) {
                                v6_13.putExtra("robotType", "5");
                                v6_13.putExtra("isCreateTwo", 1);
                            }
                            v6_13.setClass(this, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesCreateActivity);
                            this.startActivity(v6_13);
                        } else {
                            new com.lxj.xpopup.XPopup$Builder(this).r(new com.yunke.helper.dialog.BackOneBtnToastDialog(this, "当前数智员工由企业管理员设置，不支持新增，详情请联系管理员。")).P();
                            return;
                        }
                    }
                    return;
                } else {
                    this.c0(2);
                    String v1_11 = this.a;
                    if (v1_11 != null) {
                        v0_0 = v1_11;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    if (this.h.size() != 2) {
                        v3_1 = 2;
                    }
                    v0_0.vp.setCurrentItem(v3_1);
                    return;
                }
            } else {
                this.c0(1);
                android.content.Intent v6_7 = this.a;
                if (v6_7 != null) {
                    v0_0 = v6_7;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.vp.setCurrentItem(1);
                return;
            }
        } else {
            this.c0(0);
            String v1_4 = this.a;
            if (v1_4 != null) {
                v0_0 = v1_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.vp.setCurrentItem(0);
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiNumericalEmployeesChooseBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…EmployeesChooseActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
