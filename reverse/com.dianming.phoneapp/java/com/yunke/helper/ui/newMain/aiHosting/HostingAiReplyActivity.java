package com.yunke.helper.ui.newMain.aiHosting;
public final class HostingAiReplyActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$Companion d = None;
    public static final int e = 0;
    private static final String f = "robotId";
    private static final String g = "robotName";
    private final kotlin.Lazy a;
    private final androidx.activity.result.ActivityResultLauncher b;
    private final androidx.activity.result.ActivityResultLauncher c;

    static HostingAiReplyActivity()
    {
        com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity.d = new com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity.e = 8;
        return;
    }

    public HostingAiReplyActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel), new com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$special$$inlined$viewModels$default$3(0, this));
        androidx.activity.result.ActivityResultLauncher v0_3 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$employeeLauncher$1(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "registerForActivityResul…,\n            )\n        }");
        this.b = v0_3;
        androidx.activity.result.ActivityResultLauncher v0_7 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$platformSettingLauncher$1(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "registerForActivityResul…,\n            )\n        }");
        this.c = v0_7;
        return;
    }

    public static final synthetic void J(com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity p0)
    {
        p0.N();
        return;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher K(com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher L(com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel M(com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity p0)
    {
        return p0.O();
    }

    private final void N()
    {
        kotlin.Pair[] v0_4 = this.O().y();
        if (v0_4 == null) {
            this.finish();
            return;
        } else {
            com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {kotlin.TuplesKt.to("robotId", v0_4.getFirst()), kotlin.TuplesKt.to("robotName", v0_4.getSecond())}));
            return;
        }
    }

    private final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel O()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel) this.a.getValue());
    }

    protected void initView()
    {
        return;
    }

    public void onBackPressed()
    {
        this.N();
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
        v2_1.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(29413785, 1, new com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity$setContentId$view$1$1(this)));
        this.setRootView(v2_1);
        return 0;
    }
}
