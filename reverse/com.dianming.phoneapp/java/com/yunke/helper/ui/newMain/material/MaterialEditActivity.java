package com.yunke.helper.ui.newMain.material;
public final class MaterialEditActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.newMain.material.MaterialEditActivity$Companion b = None;
    public static final int c = 0;
    private static final String d = "phraseryId";
    private final kotlin.Lazy a;

    static MaterialEditActivity()
    {
        com.yunke.helper.ui.newMain.material.MaterialEditActivity.b = new com.yunke.helper.ui.newMain.material.MaterialEditActivity$Companion(0);
        com.yunke.helper.ui.newMain.material.MaterialEditActivity.c = 8;
        return;
    }

    public MaterialEditActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel), new com.yunke.helper.ui.newMain.material.MaterialEditActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.newMain.material.MaterialEditActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.newMain.material.MaterialEditActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel J(com.yunke.helper.ui.newMain.material.MaterialEditActivity p0)
    {
        return p0.K();
    }

    private final com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel K()
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel) this.a.getValue());
    }

    protected void initView()
    {
        String v0_0 = this.getIntent();
        if (v0_0 != null) {
            String v0_1 = v0_0.getStringExtra("phraseryId");
            if (v0_1 != null) {
                this.K().y(v0_1);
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
        this.getWindow().getDecorView().setSystemUiVisibility(9472);
        this.getWindow().setStatusBarColor(androidx.core.content.ContextCompat.getColor(this, 2131100677));
        androidx.core.view.WindowCompat.setDecorFitsSystemWindows(this.getWindow(), 0);
        androidx.compose.ui.platform.ComposeView v2_1 = new androidx.compose.ui.platform.ComposeView(this, 0, 0, 6, 0);
        v2_1.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-881953622, 1, new com.yunke.helper.ui.newMain.material.MaterialEditActivity$setContentId$view$1$1(this)));
        this.setRootView(v2_1);
        return 0;
    }
}
