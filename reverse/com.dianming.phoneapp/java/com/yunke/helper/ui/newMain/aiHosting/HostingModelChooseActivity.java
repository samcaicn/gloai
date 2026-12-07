package com.yunke.helper.ui.newMain.aiHosting;
public final class HostingModelChooseActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.newMain.aiHosting.HostingModelChooseActivity$Companion b = None;
    public static final int c = 0;
    private static final String d = "robotType";
    private static final String e = "id";
    private static final String f = "name";
    private static final String g = "icon";
    private final kotlin.Lazy a;

    static HostingModelChooseActivity()
    {
        com.yunke.helper.ui.newMain.aiHosting.HostingModelChooseActivity.b = new com.yunke.helper.ui.newMain.aiHosting.HostingModelChooseActivity$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.HostingModelChooseActivity.c = 8;
        return;
    }

    public HostingModelChooseActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel), new com.yunke.helper.ui.newMain.aiHosting.HostingModelChooseActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.newMain.aiHosting.HostingModelChooseActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.newMain.aiHosting.HostingModelChooseActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel J(com.yunke.helper.ui.newMain.aiHosting.HostingModelChooseActivity p0)
    {
        return p0.K();
    }

    private final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel K()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel) this.a.getValue());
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
            v1_2 = v1_1.getStringExtra("robotType");
        }
        String v3_1 = "";
        if (v1_2 == 0) {
            v1_2 = "";
        }
        androidx.compose.ui.platform.ComposeView v4_0 = this.getIntent();
        if (v4_0 != null) {
            v2_0 = v4_0.getStringExtra("id");
        }
        if (v2_0 != 0) {
            v3_1 = v2_0;
        }
        v0_1.d(v1_2, v3_1);
        androidx.compose.ui.platform.ComposeView v4_2 = new androidx.compose.ui.platform.ComposeView(this, 0, 0, 6, 0);
        v4_2.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(808821277, 1, new com.yunke.helper.ui.newMain.aiHosting.HostingModelChooseActivity$setContentId$view$1$1(this)));
        this.setRootView(v4_2);
        return 0;
    }
}
