package com.yunke.helper.ui.function;
public final class FunctionActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityFunctionBinding a;

    static FunctionActivity()
    {
        return;
    }

    public FunctionActivity()
    {
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityFunctionBinding J(com.yunke.helper.ui.function.FunctionActivity p0)
    {
        return p0.a;
    }

    private final void K()
    {
        com.yunke.common.net.d.with().m0().enqueue(new com.yunke.helper.ui.function.FunctionActivity$rechargedSuccessfully$1());
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.function.FunctionActivity p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        p0.M(p1, p2);
        return;
    }

    public final void L()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityFunctionBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.TextView v0_9 = v0_0.tvTopText.getPaint();
        int v3_0 = this.a;
        if (v3_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        android.graphics.LinearGradient v4_1 = new android.graphics.LinearGradient(0, 0, v0_9.measureText(v3_0.tvTopText.getText().toString()), 0, new int[] {android.graphics.Color.parseColor("#0055FF"), android.graphics.Color.parseColor("#00B3FF")}), 0, android.graphics.Shader$TileMode.CLAMP);
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvTopText.getPaint().setShader(v4_1);
        android.widget.TextView v0_6 = this.a;
        if (v0_6 != null) {
            v1 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvTopText.invalidate();
        return;
    }

    public final void M(String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "text");
        android.widget.TextView v0_1 = this.a;
        com.yunke.helper.ui.databinding.ActivityFunctionBinding v1 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        android.widget.TextView v0_2 = v0_1.tvTopText;
        StringBuilder v3_0 = new StringBuilder();
        v3_0.append("欢迎使用");
        v3_0.append(p6);
        v0_2.setText(v3_0.toString());
        android.widget.TextView v6_2 = this.a;
        if (v6_2 != null) {
            v1 = v6_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvTopHint.setText(p7);
        return;
    }

    protected void initView()
    {
        this.L();
        androidx.fragment.app.FragmentTransaction v0_0 = this.getIntent();
        com.yunke.helper.ui.function.FunctionActivity$initView$2 v1_0 = 0;
        if (v0_0 != null) {
            androidx.fragment.app.FragmentTransaction v0_7 = ((com.yunke.repository.model.HomeFunctionItem) v0_0.getParcelableExtra("functionItem"));
            if (v0_7 != null) {
                com.yunke.util.j.a("functionItem==传递的对象1111", String.valueOf(com.yunke.util.GsonUtils.a.d(v0_7)));
                androidx.fragment.app.Fragment v4_3 = this.getSupportFragmentManager();
                android.os.Bundle v5_1 = this.a;
                if (v5_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_1 = 0;
                }
                androidx.fragment.app.Fragment v4_4 = v4_3.findFragmentById(v5_1.fragment.getId());
                if (v4_4 != null) {
                    this.getSupportFragmentManager().beginTransaction().remove(v4_4).commitNowAllowingStateLoss();
                }
                androidx.fragment.app.Fragment v4_6 = this.a;
                if (v4_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_6 = 0;
                }
                v4_6.ivTop.setImageResource(v0_7.getTopIconId());
                androidx.fragment.app.Fragment v4_8 = v0_7.getClassName();
                if (v4_8 == null) {
                    v4_8 = "";
                }
                Class[] v6 = new Class[0];
                android.os.Bundle v5_8 = new Object[0];
                androidx.fragment.app.Fragment v4_11 = Class.forName(v4_8).getDeclaredConstructor(v6).newInstance(v5_8);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_11, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                androidx.fragment.app.Fragment v4_12 = ((androidx.fragment.app.Fragment) v4_11);
                android.os.Bundle v5_11 = new android.os.Bundle();
                v5_11.putParcelable("functionItem", v0_7);
                v4_12.setArguments(v5_11);
                androidx.fragment.app.FragmentTransaction v0_2 = this.getSupportFragmentManager().beginTransaction();
                int v3_1 = this.a;
                if (v3_1 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_1 = 0;
                }
                v0_2.replace(v3_1.fragment.getId(), v4_12).commitAllowingStateLoss();
            }
        }
        androidx.fragment.app.FragmentTransaction v0_4 = this.a;
        if (v0_4 != null) {
            v1_0 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titleBar.D(new com.yunke.helper.ui.function.FunctionActivity$initView$2(this));
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.K();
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
        this.getWindow().setSoftInputMode(32);
        int v0_3 = com.yunke.helper.ui.databinding.ActivityFunctionBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(LayoutInflater.f…m(this@FunctionActivity))");
        this.a = v0_3;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        this.setRootView(v0_3.getRoot());
        return 0;
    }
}
