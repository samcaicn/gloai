package com.yunke.helper.ui.home;
public final class HomeFunctionActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityHomeFunctionBinding a;

    static HomeFunctionActivity()
    {
        return;
    }

    public HomeFunctionActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.home.HomeFunctionActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.home.HomeFunctionActivity.K(p0, p1);
        return;
    }

    private static final void K(com.yunke.helper.ui.home.HomeFunctionActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    protected void initView()
    {
        androidx.fragment.app.FragmentTransaction v0_4;
        if (!com.yunke.helper.utils.FunctionConfigHelper.a.k()) {
            v0_4 = new com.yunke.helper.ui.home.frag.FunctionMenuFragment();
        } else {
            v0_4 = new com.yunke.helper.ui.home.frag.FunctionMenuNewFragment();
        }
        androidx.fragment.app.FragmentTransaction v1_0 = this.getSupportFragmentManager().beginTransaction();
        int v2_0 = this.a;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        v1_0.replace(v2_0.fragment.getId(), v0_4).commitAllowingStateLoss();
        return;
    }

    protected void onResume()
    {
        super.onResume();
        return;
    }

    protected void onStart()
    {
        super.onStart();
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.getSupportFragmentManager();
        com.yunke.helper.ui.home.f v1_4 = this.a;
        com.yunke.helper.ui.databinding.ActivityHomeFunctionBinding v3 = 0;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_2;
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = v0_3.findFragmentById(v1_4.fragment.getId());
        if (v0_0 == null) {
            v0_2 = 0;
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v0_1 = v0_0.getView();
            if (v0_1 == null) {
            } else {
                v0_2 = ((androidx.constraintlayout.widget.ConstraintLayout) v0_1.findViewById(2131362704));
            }
        }
        if (v0_2 != null) {
            v0_2.setVisibility(8);
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.getSupportFragmentManager();
        com.yunke.helper.ui.home.f v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_8;
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = v0_5.findFragmentById(v1_3.fragment.getId());
        if (v0_6 == null) {
            v0_8 = 0;
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v0_7 = v0_6.getView();
            if (v0_7 == null) {
            } else {
                v0_8 = ((androidx.constraintlayout.widget.ConstraintLayout) v0_7.findViewById(2131362255));
            }
        }
        if (v0_8 != null) {
            v0_8.setVisibility(0);
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_10 = this.getSupportFragmentManager();
        com.yunke.helper.ui.home.f v1_9 = this.a;
        if (v1_9 != null) {
            v3 = v1_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_11 = v0_10.findFragmentById(v3.fragment.getId());
        if (v0_11 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_12 = v0_11.getView();
            if (v0_12 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v0_14 = ((androidx.constraintlayout.widget.ConstraintLayout) v0_12.findViewById(2131364360));
                if (v0_14 != null) {
                    v0_14.setOnClickListener(new com.yunke.helper.ui.home.f(this));
                }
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
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityHomeFunctionBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…is@HomeFunctionActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
