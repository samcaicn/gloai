package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiModelTemplateSettingActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityAiModelTemplateSettingBinding a;
    private String b;
    private boolean c;

    static AiModelTemplateSettingActivity()
    {
        return;
    }

    public AiModelTemplateSettingActivity()
    {
        this.b = "";
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelTemplateSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelTemplateSettingActivity.M(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelTemplateSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelTemplateSettingActivity.N(p0, p1);
        return;
    }

    private final void L()
    {
        kotlin.Pair[] v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        kotlin.Pair[] v0_7 = String.valueOf(v0_0.etInit.getText());
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {kotlin.TuplesKt.to("text", v0_7)}));
            return;
        } else {
            com.yunke.common.util.a.b(this, "请输入设定描述");
            return;
        }
    }

    private static final void M(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelTemplateSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private static final void N(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelTemplateSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.L();
        return;
    }

    protected void initView()
    {
        this.b = String.valueOf(this.getIntent().getStringExtra("text"));
        this.c = this.getIntent().getBooleanExtra("isOnlyOne", 0);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.f v1_1 = 0;
        if (!android.text.TextUtils.isEmpty(this.b)) {
            com.lihang.ShadowLayout v0_4 = this.a;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v0_4.etInit.setText(this.b);
        }
        com.lihang.ShadowLayout v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.etInit.setClickable(this.c);
        com.lihang.ShadowLayout v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.etInit.setFocusable(this.c);
        com.lihang.ShadowLayout v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.clClose.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.e(this));
        com.lihang.ShadowLayout v0_13 = this.a;
        if (v0_13 != null) {
            v1_1 = v0_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.blankj.utilcode.util.u.q(v1_1.btn, 3000, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.f(this));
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiModelTemplateSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…TemplateSettingActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
