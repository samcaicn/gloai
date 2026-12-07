package com.yunke.helper.ui.materialHome.frag;
public final class LReadingDownDetailsActivity extends com.yunke.helper.ui.base.BaseActivity implements android.view.View$OnClickListener {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.ActivityLangReadDownDetailsBinding a;
    private final String b;

    static LReadingDownDetailsActivity()
    {
        return;
    }

    public LReadingDownDetailsActivity()
    {
        this.b = "https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-video/%E7%81%B5%E8%BE%85%E6%95%99%E7%A8%8B%E8%A7%86%E9%A2%91.mp4";
        return;
    }

    private final void initView()
    {
        com.yunke.helper.ui.materialHome.view.MaterialVideoGroupView v0_0 = this.a;
        android.widget.LinearLayout v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.frag.LReadingDownDetailsActivity$initView$1(this));
        com.yunke.helper.ui.materialHome.view.MaterialVideoGroupView v0_2 = new com.yunke.helper.ui.materialHome.view.MaterialVideoGroupView(this);
        v0_2.updateView(this.b);
        com.yunke.helper.ui.databinding.ActivityLangReadDownDetailsBinding v3_2 = new android.widget.LinearLayout$LayoutParams(-2, -2);
        v3_2.gravity = 17;
        v0_2.setLayoutParams(v3_2);
        com.yunke.helper.ui.databinding.ActivityLangReadDownDetailsBinding v3_3 = this.a;
        if (v3_3 != null) {
            v1_0 = v3_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.llGroup.addView(v0_2);
        return;
    }

    public final String J()
    {
        return this.b;
    }

    public void onClick(android.view.View p1)
    {
        return;
    }

    protected void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        androidx.constraintlayout.widget.ConstraintLayout v3_3 = this.getWindow();
        v3_3.clearFlags(67108864);
        v3_3.getDecorView().setSystemUiVisibility(9472);
        v3_3.addFlags(-2147483648);
        v3_3.setStatusBarColor(0);
        androidx.constraintlayout.widget.ConstraintLayout v3_2 = com.yunke.helper.ui.databinding.ActivityLangReadDownDetailsBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "inflate(LayoutInflater.from(this))");
        this.a = v3_2;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        this.setContentView(v3_2.getRoot());
        this.initView();
        return;
    }

    protected void onResume()
    {
        super.onResume();
        return;
    }
}
