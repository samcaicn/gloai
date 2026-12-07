package com.yunke.helper.ui.materialHome;
public final class HomeADDialogSettingActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.ActivityAdDialogWindowBinding a;
    private String b;

    static HomeADDialogSettingActivity()
    {
        return;
    }

    public HomeADDialogSettingActivity()
    {
        this.b = "";
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.HomeADDialogSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.HomeADDialogSettingActivity.M(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.HomeADDialogSettingActivity p0, com.yunke.repository.model.AppADSettingItemModel p1, android.view.View p2)
    {
        com.yunke.helper.ui.materialHome.HomeADDialogSettingActivity.L(p0, p1, p2);
        return;
    }

    private static final void L(com.yunke.helper.ui.materialHome.HomeADDialogSettingActivity p0, com.yunke.repository.model.AppADSettingItemModel p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$adModel");
        com.yunke.common.module.web.WebActivity.O(p0, p1.getContent(), p1.getName());
        p0.finish();
        return;
    }

    private static final void M(com.yunke.helper.ui.materialHome.HomeADDialogSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private final void initRv()
    {
        return;
    }

    public final void initLiveData()
    {
        return;
    }

    protected void initView()
    {
        android.widget.ImageView v0_7 = String.valueOf(this.getIntent().getStringExtra("data"));
        this.b = v0_7;
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            android.widget.ImageView v0_3 = ((com.yunke.repository.model.AppADSettingItemModel) com.yunke.util.GsonUtils.a.a(this.b, com.yunke.repository.model.AppADSettingItemModel));
            if ((v0_3 != null) && (!android.text.TextUtils.isEmpty(v0_3.getImageUrl()))) {
                com.yunke.helper.ui.materialHome.b v1_4 = com.yunke.common.h.a();
                com.yunke.helper.ui.materialHome.a v2_1 = v0_3.getImageUrl();
                android.widget.ImageView v3_0 = this.a;
                com.yunke.helper.ui.databinding.ActivityAdDialogWindowBinding v4 = 0;
                if (v3_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_0 = 0;
                }
                v1_4.i(this, v2_1, v3_0.ivBg);
                this.initRv();
                this.initLiveData();
                com.yunke.helper.ui.materialHome.b v1_5 = this.a;
                if (v1_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_5 = 0;
                }
                com.blankj.utilcode.util.u.q(v1_5.ivBg, 3000, new com.yunke.helper.ui.materialHome.a(this, v0_3));
                android.widget.ImageView v0_5 = this.a;
                if (v0_5 != null) {
                    v4 = v0_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v4.ivClosed.setOnClickListener(new com.yunke.helper.ui.materialHome.b(this));
                return;
            } else {
                return;
            }
        } else {
            this.finish();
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAdDialogWindowBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…ADDialogSettingActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
