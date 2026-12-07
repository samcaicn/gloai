package com.yunke.helper.stellar;
public final class StellarHomeActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.stellar.StellarHomeActivity$Companion b;
    public static final int c;
    private final kotlin.Lazy a;

    static StellarHomeActivity()
    {
        com.yunke.helper.stellar.StellarHomeActivity.b = new com.yunke.helper.stellar.StellarHomeActivity$Companion(0);
        com.yunke.helper.stellar.StellarHomeActivity.c = 8;
        return;
    }

    public StellarHomeActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.stellar.StellarViewModel), new com.yunke.helper.stellar.StellarHomeActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.stellar.StellarHomeActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.stellar.StellarHomeActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static final synthetic com.yunke.helper.stellar.StellarViewModel J(com.yunke.helper.stellar.StellarHomeActivity p0)
    {
        return p0.K();
    }

    private final com.yunke.helper.stellar.StellarViewModel K()
    {
        return ((com.yunke.helper.stellar.StellarViewModel) this.a.getValue());
    }

    protected void initView()
    {
        com.yunke.helper.stellar.StellarManager.a.g(this);
        com.yunke.helper.stellar.StellarBridgeInitializer.a.b(this);
        androidx.activity.compose.ComponentActivityKt.setContent$default(this, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1106940824, 1, new com.yunke.helper.stellar.StellarHomeActivity$a(this)), 1, 0);
        return;
    }

    protected void onDestroy()
    {
        com.yunke.helper.stellar.StellarManager.a.c();
        super.onDestroy();
        return;
    }

    protected void onResume()
    {
        super.onResume();
        com.yunke.helper.stellar.StellarManager.a.b(this);
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_2 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "window.decorView");
        v0_2.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        return -1;
    }
}
