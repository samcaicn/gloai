package com.yunke.helper.ui.newMain.aiHosting;
public final class HostingTaskChooseActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity$Companion b = None;
    public static final int c = 0;
    private static final String d = "data";
    private final kotlin.Lazy a;

    static HostingTaskChooseActivity()
    {
        com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity.b = new com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity.c = 8;
        return;
    }

    public HostingTaskChooseActivity()
    {
        this.a = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel), new com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel J(com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity p0)
    {
        return p0.K();
    }

    private final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel K()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel) this.a.getValue());
    }

    private final java.util.List L(String p3)
    {
        if ((p3 != null) && (!kotlin.text.StringsKt.isBlank(p3))) {
            java.util.List v3_5;
            java.util.List v3_2 = ((java.util.List) new com.google.gson.Gson().fromJson(p3, new com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity$parseChosen$1$1().getType()));
            if (v3_2 == null) {
                v3_2 = kotlin.collections.CollectionsKt.emptyList();
            }
            v3_5 = kotlin.Result.constructor-impl(v3_2);
            java.util.List v0_1 = kotlin.collections.CollectionsKt.emptyList();
            if (kotlin.Result.isFailure-impl(v3_5)) {
                v3_5 = v0_1;
            }
            return ((java.util.List) v3_5);
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    protected void initView()
    {
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.K().i();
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
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.getStringExtra("data");
        }
        v0_1.g(this.L(v1_2));
        androidx.compose.ui.platform.ComposeView v2_2 = new androidx.compose.ui.platform.ComposeView(this, 0, 0, 6, 0);
        v2_2.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-504340749, 1, new com.yunke.helper.ui.newMain.aiHosting.HostingTaskChooseActivity$setContentId$view$1$1(this)));
        this.setRootView(v2_2);
        return 0;
    }
}
