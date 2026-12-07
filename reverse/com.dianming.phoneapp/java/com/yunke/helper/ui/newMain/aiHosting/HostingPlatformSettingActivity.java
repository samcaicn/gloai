package com.yunke.helper.ui.newMain.aiHosting;
public final class HostingPlatformSettingActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity$Companion b = None;
    public static final int c = 0;
    private static final String d = "platform";
    private static final String e = "msgReplyConfigs";
    private static final String f = "occlusionStatus";
    private final kotlin.Lazy a;

    static HostingPlatformSettingActivity()
    {
        com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity.b = new com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity.c = 8;
        return;
    }

    public HostingPlatformSettingActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel), new com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel J(com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity p0)
    {
        return p0.K();
    }

    private final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel K()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel) this.a.getValue());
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
        int v1_2;
        this.getWindow().getDecorView().setSystemUiVisibility(9472);
        this.getWindow().setStatusBarColor(androidx.core.content.ContextCompat.getColor(this, 2131100677));
        int v0_1 = this.K();
        int v1_1 = this.getIntent();
        int v2_0 = 0;
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.getStringExtra("platform");
        }
        String v3_1 = "";
        if (v1_2 == 0) {
            v1_2 = "";
        }
        int v4_1;
        int v4_0 = this.getIntent();
        if (v4_0 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = v4_0.getStringExtra("msgReplyConfigs");
        }
        androidx.compose.ui.platform.ComposeView v5_1 = this.getIntent();
        if (v5_1 != null) {
            v2_0 = v5_1.getStringExtra("occlusionStatus");
        }
        if (v2_0 != 0) {
            v3_1 = v2_0;
        }
        v0_1.j(v1_2, v4_1, v3_1);
        androidx.compose.ui.platform.ComposeView v5_3 = new androidx.compose.ui.platform.ComposeView(this, 0, 0, 6, 0);
        v5_3.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1139961507, 1, new com.yunke.helper.ui.newMain.aiHosting.HostingPlatformSettingActivity$setContentId$view$1$1(this)));
        this.setRootView(v5_3);
        return 0;
    }
}
