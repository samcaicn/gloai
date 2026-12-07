package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiModelChooseActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.ActivityAiModelChooseBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiEmployeesListItemAdapter c;
    private String d;
    private String e;
    private com.chad.library.adapter.base.listener.OnItemClickListener f;

    static AiModelChooseActivity()
    {
        return;
    }

    public AiModelChooseActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = "";
        this.e = "2";
        this.f = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.d(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity.R(p0, p1, p2, p3);
        return;
    }

    public static final synthetic String K(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiEmployeesListItemAdapter L(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity p0)
    {
        return p0.c;
    }

    public static final synthetic void M(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity p0, java.util.List p1, String p2)
    {
        p0.S(p1, p2);
        return;
    }

    private final com.yunke.repository.model.GetEnterpriseAiListModel N()
    {
        java.util.Iterator v0_0 = this.c;
        Object v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        if (v0_0.getData() != null) {
            java.util.Iterator v0_1 = this.c;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_1 = 0;
            }
            if (!v0_1.getData().isEmpty()) {
                java.util.Iterator v0_4 = this.c;
                if (v0_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_4 = 0;
                }
                java.util.Iterator v0_6 = v0_4.getData().iterator();
                while (v0_6.hasNext()) {
                    Object v1_2 = v0_6.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.O(((com.yunke.repository.model.GetEnterpriseAiListModel) v1_2)), this.d)) {
                        v2 = v1_2;
                        break;
                    }
                }
                v2 = ((com.yunke.repository.model.GetEnterpriseAiListModel) v2);
            }
        }
        return v2;
    }

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel Q()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel) this.b.getValue());
    }

    private static final void R(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity p3, com.chad.library.adapter.base.BaseQuickAdapter p4, android.view.View p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.repository.model.GetEnterpriseAiListModel v4_4 = p3.c;
        p5 = 0;
        if (v4_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v4_4 = 0;
        }
        if (v4_4.getData() != null) {
            com.yunke.repository.model.GetEnterpriseAiListModel v4_1 = p3.c;
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_1 = 0;
            }
            if (!v4_1.getData().isEmpty()) {
                com.yunke.repository.model.GetEnterpriseAiListModel v4_5 = p3.c;
                if (v4_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_5 = 0;
                }
                com.yunke.repository.model.GetEnterpriseAiListModel v4_8 = ((com.yunke.repository.model.GetEnterpriseAiListModel) v4_5.getData().get(p6));
                p3.d = p3.O(v4_8);
                java.util.Iterator v6_2 = p3.c;
                if (v6_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v6_2 = 0;
                }
                java.util.Iterator v6_4 = v6_2.getData().iterator();
                while (v6_4.hasNext()) {
                    com.yunke.repository.model.GetEnterpriseAiListModel v1_2 = ((com.yunke.repository.model.GetEnterpriseAiListModel) v6_4.next());
                    v1_2.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v1_2, v4_8));
                }
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiEmployeesListItemAdapter v3_1 = p3.c;
                if (v3_1 != null) {
                    p5 = v3_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                p5.notifyDataSetChanged();
            }
        }
        return;
    }

    private final void S(java.util.List p17, String p18)
    {
        if (!p17.isEmpty()) {
            java.util.List v1_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p17, 10));
            int v2_0 = p17.iterator();
            String v3_0 = "";
            while (v2_0.hasNext()) {
                com.yunke.repository.model.GetEnterpriseAiListModel v5_1 = ((com.yunke.repository.model.GetEnterpriseAiListModel) v2_0.next());
                boolean v13 = kotlin.jvm.internal.Intrinsics.areEqual(this.O(v5_1), p18);
                if (v13) {
                    v3_0 = this.O(v5_1);
                }
                v1_3.add(com.yunke.repository.model.GetEnterpriseAiListModel.copy$default(v5_1, 0, 0, 0, 0, 0, 0, 0, v13, 127, 0));
            }
            int v2_1 = this.c;
            if (v2_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v2_1 = 0;
            }
            v2_1.setNewInstance(kotlin.collections.CollectionsKt.toMutableList(v1_3));
            this.d = v3_0;
            return;
        } else {
            return;
        }
    }

    public final String O(com.yunke.repository.model.GetEnterpriseAiListModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        if (!android.text.TextUtils.isEmpty(p2.getName())) {
            return p2.getName();
        } else {
            return p2.getModel_name();
        }
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener P()
    {
        return this.f;
    }

    protected void initView()
    {
        this.e = String.valueOf(this.getIntent().getStringExtra("robotType"));
        com.lihang.ShadowLayout v0_2 = String.valueOf(this.getIntent().getStringExtra("id"));
        this.d = v0_2;
        String v1_1 = this.e;
        com.yunke.helper.ui.databinding.ActivityAiModelChooseBinding v2_1 = new StringBuilder();
        v2_1.append(v0_2);
        v2_1.append("===");
        v2_1.append(v1_1);
        com.yunke.util.j.a("LogInterceptor===", v2_1.toString());
        this.c = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiEmployeesListItemAdapter();
        com.lihang.ShadowLayout v0_7 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiModelChooseBinding v2_2 = 0;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.titleBar.D(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity$initView$1(this));
        com.lihang.ShadowLayout v0_11 = new androidx.recyclerview.widget.GridLayoutManager(this, 2);
        com.chad.library.adapter.base.listener.OnItemClickListener v3_3 = this.a;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        v3_3.rv.setLayoutManager(v0_11);
        com.lihang.ShadowLayout v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        com.lihang.ShadowLayout v0_13 = v0_12.rv;
        com.chad.library.adapter.base.listener.OnItemClickListener v3_5 = this.c;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_5 = 0;
        }
        v0_13.setAdapter(v3_5);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.e, "5")) {
            this.Q().E();
        } else {
            this.Q().F();
        }
        this.Q().J().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity$initView$2(this)));
        this.Q().K().observe(this, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelChooseActivity$initView$3(this)));
        com.lihang.ShadowLayout v0_23 = this.c;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_23 = 0;
        }
        v0_23.setOnItemClickListener(this.f);
        com.lihang.ShadowLayout v0_25 = this.a;
        if (v0_25 != null) {
            v2_2 = v0_25;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_2.tvBtn.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p4)
    {
        kotlin.Pair[] v4_2;
        kotlin.Pair v0_0 = 0;
        if (p4 == null) {
            v4_2 = 0;
        } else {
            v4_2 = Integer.valueOf(p4.getId());
        }
        kotlin.Pair v1_4 = this.a;
        if (v1_4 != null) {
            v0_0 = v1_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        kotlin.Pair v0_2 = v0_0.tvBtn.getId();
        if ((v4_2 != null) && (v4_2.intValue() == v0_2)) {
            kotlin.Pair[] v4_3 = this.N();
            if (v4_3 != null) {
                com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {kotlin.TuplesKt.to("id", v4_3.getId()), kotlin.TuplesKt.to("name", this.O(v4_3)), kotlin.TuplesKt.to("icon", v4_3.getLogo())}));
            }
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAiModelChooseBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…s@AiModelChooseActivity))");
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
