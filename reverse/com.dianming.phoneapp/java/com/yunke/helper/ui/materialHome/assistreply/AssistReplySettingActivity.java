package com.yunke.helper.ui.materialHome.assistreply;
public final class AssistReplySettingActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity$Companion c;
    public static final int d;
    private final kotlin.Lazy a;
    private final androidx.activity.result.ActivityResultLauncher b;

    static AssistReplySettingActivity()
    {
        com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity.c = new com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity$Companion(0);
        com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity.d = 8;
        return;
    }

    public AssistReplySettingActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel), new com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity$special$$inlined$viewModels$default$3(0, this));
        androidx.activity.result.ActivityResultLauncher v0_3 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity$employeeLauncher$1(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "registerForActivityResul…,\n            )\n        }");
        this.b = v0_3;
        return;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher J(com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel K(com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity p0)
    {
        return p0.L();
    }

    private final com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel L()
    {
        return ((com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel) this.a.getValue());
    }

    protected void initView()
    {
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.L().p();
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
        androidx.compose.ui.platform.ComposeView v2_1 = new androidx.compose.ui.platform.ComposeView(this, 0, 0, 6, 0);
        v2_1.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1331183059, 1, new com.yunke.helper.ui.materialHome.assistreply.AssistReplySettingActivity$setContentId$view$1$1(this)));
        this.setRootView(v2_1);
        return 0;
    }
}
