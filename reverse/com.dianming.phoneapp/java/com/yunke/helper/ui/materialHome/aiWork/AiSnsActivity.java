package com.yunke.helper.ui.materialHome.aiWork;
public final class AiSnsActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityAiSnsBinding a;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.AiSnsHistoryAdapter b;
    private final kotlin.Lazy c;

    static AiSnsActivity()
    {
        return;
    }

    public AiSnsActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel), new com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity.O(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiSnsBinding K(com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.adapter.AiSnsHistoryAdapter L(com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel M(com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity p0)
    {
        return p0.N();
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel N()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel) this.c.getValue());
    }

    private static final void O(com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.N().getHistoryList(1);
        return;
    }

    private final void initLiveData()
    {
        this.N().getHistoryLiveData().observeStatus(this, new com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity$initLiveData$1(this));
        this.N().getHistoryLiveData().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity$initLiveData$2(this)));
        this.N().g().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity$initLiveData$3(this)));
        return;
    }

    private final void initRv()
    {
        this.b = new com.yunke.helper.ui.materialHome.aiWork.adapter.AiSnsHistoryAdapter();
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel v0_5 = this.a;
        String v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel v0_3 = v0_2.rv;
        String v1_0 = this.b;
        if (v1_0 != null) {
            v2 = v1_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_3.setAdapter(v2);
        this.N().getHistoryList(1);
        return;
    }

    public final void P()
    {
        if (com.yunke.helper.task.m4.s3(this, this.N().f())) {
            this.finish();
        }
        return;
    }

    protected void initView()
    {
        com.yunke.view.PTRefresh v0_0 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.o v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clLeft.setOnClickListener(this);
        com.yunke.view.PTRefresh v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clRight.setOnClickListener(this);
        com.yunke.view.PTRefresh v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.ivStart.setOnClickListener(this);
        com.yunke.view.PTRefresh v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.ivL.setSelected(1);
        com.yunke.view.PTRefresh v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvL.setSelected(1);
        com.yunke.view.PTRefresh v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity$initView$1(this));
        com.yunke.view.PTRefresh v0_11 = this.a;
        if (v0_11 != null) {
            v1_0 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.materialHome.aiWork.o(this));
        this.initRv();
        this.initLiveData();
        return;
    }

    public void onClick(android.view.View p8)
    {
        androidx.constraintlayout.widget.ConstraintLayout v8_4;
        com.yunke.helper.ui.databinding.ActivityAiSnsBinding v0_0 = 0;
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
                com.yunke.helper.ui.databinding.ActivityAiSnsBinding v0_2 = v0_0.ivStart.getId();
                if ((v8_4 != null) && (v8_4.intValue() == v0_2)) {
                    com.yunke.helper.utils.AiQuotaGateHelper.h(com.yunke.helper.utils.AiQuotaGateHelper.a, this, new com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity$onClick$1(this), 0, 4, 0);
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
        this.N().a();
        this.N().c();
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiSnsBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(this@AiSnsActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
