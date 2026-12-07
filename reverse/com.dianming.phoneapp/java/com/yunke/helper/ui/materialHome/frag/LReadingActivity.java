package com.yunke.helper.ui.materialHome.frag;
public final class LReadingActivity extends com.yunke.helper.ui.base.BaseActivity implements android.view.View$OnClickListener {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityLangReadBinding a;

    static LReadingActivity()
    {
        return;
    }

    public LReadingActivity()
    {
        return;
    }

    private final void initView()
    {
        com.hjq.bar.TitleBar v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.frag.LReadingActivity$initView$1(this));
        return;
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
        androidx.constraintlayout.widget.ConstraintLayout v3_2 = com.yunke.helper.ui.databinding.ActivityLangReadBinding.inflate(android.view.LayoutInflater.from(this));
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
