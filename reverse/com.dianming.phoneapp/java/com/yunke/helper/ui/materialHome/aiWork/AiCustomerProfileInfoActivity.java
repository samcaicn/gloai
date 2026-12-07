package com.yunke.helper.ui.materialHome.aiWork;
public final class AiCustomerProfileInfoActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int h = 8;
    private com.yunke.helper.ui.databinding.ActivityAiCustomerProfileInfoBinding a;
    private final kotlin.Lazy b;
    private com.zhy.view.flowlayout.b c;
    private int d;
    private String e;
    private String f;
    private int g;

    static AiCustomerProfileInfoActivity()
    {
        return;
    }

    public AiCustomerProfileInfoActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileInfoViewModel), new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity$special$$inlined$viewModels$default$3(0, this));
        this.e = "";
        this.f = "";
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiCustomerProfileInfoBinding J(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity p0)
    {
        return p0.a;
    }

    public static final synthetic int K(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity p0)
    {
        return p0.g;
    }

    public static final synthetic String L(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity p0)
    {
        return p0.f;
    }

    public static final synthetic void M(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity p0, java.util.List p1)
    {
        p0.S(p1);
        return;
    }

    public static final synthetic void N(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity p0, int p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void O(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity p0, String p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void P(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity p0, String p1)
    {
        p0.f = p1;
        return;
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileInfoViewModel R()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileInfoViewModel) this.b.getValue());
    }

    private final void S(java.util.List p3)
    {
        this.c = new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity$initLabelAdapter$1(p3, this);
        com.zhy.view.flowlayout.TagFlowLayout v3_1 = this.a;
        String v0_2 = 0;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        com.zhy.view.flowlayout.TagFlowLayout v3_3 = v3_1.tgLabel;
        String v1_0 = this.c;
        if (v1_0 != null) {
            v0_2 = v1_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
        }
        v3_3.setAdapter(v0_2);
        return;
    }

    private final void T(int p3)
    {
        this.R().a(p3);
        this.R().b().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity$initLiveData$1(this)));
        return;
    }

    public final String Q(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "json");
        String v8_3 = kotlin.text.StringsKt.indexOf$default(p8, 91, 0, 0, 6, 0);
        int v1_1 = kotlin.text.StringsKt.lastIndexOf$default(p8, 93, 0, 0, 6, 0);
        if ((v8_3 == -1) || ((v1_1 == -1) || (v8_3 >= v1_1))) {
            return "[]";
        } else {
            String v8_2 = p8.substring(v8_3, (v1_1 + 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "this as java.lang.String…ing(startIndex, endIndex)");
            return v8_2;
        }
    }

    public final void U(String p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "json");
        new java.util.ArrayList();
        android.widget.TextView v4 = 0;
        android.widget.TextView v0_0 = new com.google.gson.Gson().fromJson(this.Q(p18), new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity$setTextResult$1().getType());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "Gson().fromJson<ArrayLis…>() {}.type\n            )");
        android.widget.TextView v0_1 = ((java.util.ArrayList) v0_0);
        if (v0_1.isEmpty()) {
            android.widget.TextView v0_2 = this.a;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.tvResult.setText(p18);
            return;
        } else {
            android.widget.TextView v0_5 = v0_1.iterator();
            while(true) {
                String v6_3 = "";
                if (!v0_5.hasNext()) {
                    break;
                }
                android.widget.LinearLayout v5_5 = ((com.yunke.helper.entity.AiCustomerProfileResultData) v0_5.next());
                com.yunke.helper.ui.materialHome.aiWork.view.AiCustomerProfileResultView v7_1 = new com.yunke.helper.ui.materialHome.aiWork.view.AiCustomerProfileResultView(this);
                java.util.List v8_0 = v5_5.getTitle();
                if (v8_0 != null) {
                    v6_3 = v8_0;
                } else {
                }
                v7_1.b(v6_3, kotlin.collections.CollectionsKt.joinToString$default(v5_5.getContent(), "\n", 0, 0, 0, 0, 0, 62, 0));
                android.widget.LinearLayout v5_7 = this.a;
                if (v5_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_7 = 0;
                }
                v5_7.llParent.addView(v7_1);
            }
            android.widget.TextView v0_6 = this.a;
            if (v0_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_6 = 0;
            }
            v0_6.tvResult.setText("");
            return;
        }
    }

    protected void initView()
    {
        com.hjq.bar.TitleBar v0_0 = this.getIntent();
        com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity$initView$1 v1_1 = 0;
        if (v0_0 != null) {
            v1_1 = v0_0.getIntExtra("id", 0);
        }
        this.d = v1_1;
        this.T(v1_1);
        com.hjq.bar.TitleBar v0_1 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity$initView$1 v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.slBtn.setOnClickListener(this);
        com.hjq.bar.TitleBar v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity$initView$1(this));
        return;
    }

    public void onClick(android.view.View p3)
    {
        boolean v3_3;
        int v0_0 = 0;
        if (!p3) {
            v3_3 = 0;
        } else {
            v3_3 = Integer.valueOf(p3.getId());
        }
        String v1_1 = this.a;
        if (v1_1 != null) {
            v0_0 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v0_2 = v0_0.slBtn.getId();
        if ((v3_3) && ((v3_3.intValue() == v0_2) && (com.yunke.helper.task.m4.p4(this, this.e)))) {
            this.finish();
        }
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiCustomerProfileInfoBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…omerProfileInfoActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
