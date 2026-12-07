package com.yunke.helper.ui.newMain.material;
public final class MaterialLibraryActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$Companion c = None;
    public static final int d = 0;
    private static final String e = "extra_chat_direct_send";
    private final kotlin.Lazy a;
    private final androidx.activity.result.ActivityResultLauncher b;

    static MaterialLibraryActivity()
    {
        com.yunke.helper.ui.newMain.material.MaterialLibraryActivity.c = new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$Companion(0);
        com.yunke.helper.ui.newMain.material.MaterialLibraryActivity.d = 8;
        return;
    }

    public MaterialLibraryActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel), new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$special$$inlined$viewModels$default$3(0, this));
        androidx.activity.result.ActivityResultLauncher v0_3 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$editLauncher$1(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "registerForActivityResul…)\n            }\n        }");
        this.b = v0_3;
        return;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher J(com.yunke.helper.ui.newMain.material.MaterialLibraryActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel K(com.yunke.helper.ui.newMain.material.MaterialLibraryActivity p0)
    {
        return p0.L();
    }

    private final com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel L()
    {
        return ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel) this.a.getValue());
    }

    protected void initView()
    {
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
        v2_1.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(865871922, 1, new com.yunke.helper.ui.newMain.material.MaterialLibraryActivity$setContentId$view$1$1(this)));
        this.setRootView(v2_1);
        return 0;
    }
}
