package com.yunke.helper.ui.materialHome.aiWork;
public final class AiCustomerProfileAnalysisActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityAiCustomerProfileAnalysisBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileAdapter c;
    private com.chad.library.adapter.base.listener.OnItemClickListener d;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener e;

    static AiCustomerProfileAnalysisActivity()
    {
        return;
    }

    public AiCustomerProfileAnalysisActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel), new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$onItemClickListener$1(this);
        this.e = new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$onItemChildClickListener$1(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity.Q(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiCustomerProfileAnalysisBinding K(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileAdapter L(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel M(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity p0)
    {
        return p0.P();
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel P()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel) this.b.getValue());
    }

    private static final void Q(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.P().getHistoryList(1);
        return;
    }

    private final void initLiveData()
    {
        this.P().e();
        this.P().f().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$initLiveData$1(this)));
        this.P().getHistoryLiveData().observeStatus(this, new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$initLiveData$2(this));
        this.P().getHistoryLiveData().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$initLiveData$3(this)));
        return;
    }

    private final void initRv()
    {
        androidx.recyclerview.widget.RecyclerView v0_0 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileAdapter v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.materialHome.aiWork.i(this));
        androidx.recyclerview.widget.RecyclerView v0_2 = new com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileAdapter();
        this.c = v0_2;
        v0_2.setOnItemClickListener(this.d);
        androidx.recyclerview.widget.RecyclerView v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.addChildClickViewIds(new int[] {2131364611, 2131364581}));
        androidx.recyclerview.widget.RecyclerView v0_4 = this.c;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.setOnItemChildClickListener(this.e);
        androidx.recyclerview.widget.RecyclerView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.RecyclerView v0_8 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        androidx.recyclerview.widget.RecyclerView v4_7 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_7);
        v0_8.setDrawable(v4_7);
        androidx.recyclerview.widget.RecyclerView v4_8 = this.a;
        if (v4_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_8 = 0;
        }
        v4_8.rv.addItemDecoration(v0_8);
        androidx.recyclerview.widget.RecyclerView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_10 = v0_9.rv;
        com.yunke.helper.ui.materialHome.aiWork.adapter.AiCustomerProfileAdapter v1_1 = this.c;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_10.setAdapter(v2);
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener N()
    {
        return this.e;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener O()
    {
        return this.d;
    }

    public final void R(android.app.Activity p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "activity");
        new com.lxj.xpopup.XPopup$Builder(p4).r(new com.yunke.helper.dialog.AiPointReminderDialog(p4, p5).a0(new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$showAiDialog$1(p5, p4, this))).P();
        return;
    }

    public final void S(android.app.Activity p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "activity");
        boolean v0_5 = com.yunke.common.utils.b0.h("key_ai_customer_profile_setting", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            int v5_0;
            boolean v0_1;
            java.util.ArrayList v4_1 = new java.util.ArrayList();
            android.app.Activity v3_0 = 1;
            if (android.text.TextUtils.isEmpty(v0_5)) {
                v0_1 = 50;
                v5_0 = 1;
            } else {
                boolean v0_4 = ((com.yunke.helper.ui.materialHome.entity.AiCustomerProfileSettingEntity) new com.google.gson.Gson().fromJson(v0_5, new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$startTask$settingEntity$1().getType()));
                if (!android.text.TextUtils.isEmpty(v0_4.a())) {
                    v4_1.addAll(kotlin.text.StringsKt.split$default(v0_4.a(), new String[] {","}), 0, 0, 6, 0));
                }
                String v1_8 = v0_4.b();
                v0_1 = v0_4.b();
                v5_0 = v1_8;
            }
            int v7_1 = v0_1;
            if (!v4_1.isEmpty()) {
                v3_0 = 2;
            }
            int v6_1 = v3_0;
            boolean v0_7 = com.yunke.util.LogUtils.a;
            String v1_10 = new StringBuilder();
            v1_10.append("labels.toString()");
            v1_10.append(v4_1);
            v0_7.c(v1_10.toString());
            String v1_13 = new StringBuilder();
            v1_13.append("startType");
            v1_13.append(v6_1);
            v0_7.c(v1_13.toString());
            if (!v4_1.isEmpty()) {
                if (com.yunke.helper.task.m4.s2(p12, v4_1, v5_0, v6_1, v7_1, 0)) {
                    p12.finish();
                }
                return;
            } else {
                com.yunke.common.util.a.b(this, "请设置分析对象");
                return;
            }
        } else {
            com.yunke.common.util.a.b(this, "请设置分析对象");
            return;
        }
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiCustomerProfileAnalysisBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$initView$1(this));
        this.initRv();
        this.initLiveData();
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivStart.setOnClickListener(this);
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clLeft.setOnClickListener(this);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.clRight.setOnClickListener(this);
        android.widget.TextView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.ivL.setSelected(1);
        android.widget.TextView v0_9 = this.a;
        if (v0_9 != null) {
            v1 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvL.setSelected(1);
        return;
    }

    public void onClick(android.view.View p8)
    {
        androidx.constraintlayout.widget.ConstraintLayout v8_4;
        com.yunke.helper.ui.databinding.ActivityAiCustomerProfileAnalysisBinding v0_0 = 0;
        if (p8 == null) {
            v8_4 = 0;
        } else {
            v8_4 = Integer.valueOf(p8.getId());
        }
        com.yunke.helper.utils.AiQuotaGateHelper v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        com.yunke.helper.utils.AiQuotaGateHelper v1_4 = v1_1.clLeft.getId();
        if ((v8_4 == null) || (v8_4.intValue() != v1_4)) {
            com.yunke.helper.utils.AiQuotaGateHelper v1_5 = this.a;
            if (v1_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_5 = 0;
            }
            com.yunke.helper.utils.AiQuotaGateHelper v1_7 = v1_5.clRight.getId();
            if ((v8_4 == null) || (v8_4.intValue() != v1_7)) {
                com.yunke.helper.utils.AiQuotaGateHelper v1_0 = this.a;
                if (v1_0 != null) {
                    v0_0 = v1_0;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                com.yunke.helper.ui.databinding.ActivityAiCustomerProfileAnalysisBinding v0_2 = v0_0.ivStart.getId();
                if ((v8_4 != null) && (v8_4.intValue() == v0_2)) {
                    com.yunke.helper.utils.AiQuotaGateHelper.h(com.yunke.helper.utils.AiQuotaGateHelper.a, this, new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity$onClick$1(this), 0, 4, 0);
                }
                return;
            } else {
                androidx.constraintlayout.widget.ConstraintLayout v8_18 = this.a;
                if (v8_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_18 = 0;
                }
                v8_18.ivL.setSelected(0);
                androidx.constraintlayout.widget.ConstraintLayout v8_20 = this.a;
                if (v8_20 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_20 = 0;
                }
                v8_20.tvL.setSelected(0);
                androidx.constraintlayout.widget.ConstraintLayout v8_22 = this.a;
                if (v8_22 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_22 = 0;
                }
                v8_22.ivR.setSelected(1);
                androidx.constraintlayout.widget.ConstraintLayout v8_24 = this.a;
                if (v8_24 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_24 = 0;
                }
                v8_24.tvR.setSelected(1);
                androidx.constraintlayout.widget.ConstraintLayout v8_26 = this.a;
                if (v8_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_26 = 0;
                }
                v8_26.clData.setVisibility(8);
                androidx.constraintlayout.widget.ConstraintLayout v8_1 = this.a;
                if (v8_1 != null) {
                    v0_0 = v8_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.clTutorial.setVisibility(0);
                return;
            }
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v8_5 = this.a;
            if (v8_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_5 = 0;
            }
            v8_5.ivL.setSelected(1);
            androidx.constraintlayout.widget.ConstraintLayout v8_7 = this.a;
            if (v8_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_7 = 0;
            }
            v8_7.tvL.setSelected(1);
            androidx.constraintlayout.widget.ConstraintLayout v8_9 = this.a;
            if (v8_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_9 = 0;
            }
            v8_9.ivR.setSelected(0);
            androidx.constraintlayout.widget.ConstraintLayout v8_12 = this.a;
            if (v8_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_12 = 0;
            }
            v8_12.tvR.setSelected(0);
            androidx.constraintlayout.widget.ConstraintLayout v8_14 = this.a;
            if (v8_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_14 = 0;
            }
            v8_14.clData.setVisibility(0);
            androidx.constraintlayout.widget.ConstraintLayout v8_16 = this.a;
            if (v8_16 != null) {
                v0_0 = v8_16;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.clTutorial.setVisibility(8);
            return;
        }
    }

    protected void onResume()
    {
        super.onResume();
        this.P().b();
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiCustomerProfileAnalysisBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…ProfileAnalysisActivity))");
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

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }
}
