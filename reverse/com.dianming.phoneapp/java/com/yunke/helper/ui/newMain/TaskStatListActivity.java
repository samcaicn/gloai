package com.yunke.helper.ui.newMain;
public final class TaskStatListActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.newMain.TaskStatListActivity$Companion c = None;
    public static final int d = 0;
    private static final String e = "section";
    private final kotlin.Lazy a;
    private final kotlin.Lazy b;

    static TaskStatListActivity()
    {
        com.yunke.helper.ui.newMain.TaskStatListActivity.c = new com.yunke.helper.ui.newMain.TaskStatListActivity$Companion(0);
        com.yunke.helper.ui.newMain.TaskStatListActivity.d = 8;
        return;
    }

    public TaskStatListActivity()
    {
        this.a = kotlin.LazyKt.lazy(new com.yunke.helper.ui.newMain.TaskStatListActivity$section$2(this));
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel), new com.yunke.helper.ui.newMain.TaskStatListActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.newMain.TaskStatListActivity$viewModel$2(this), new com.yunke.helper.ui.newMain.TaskStatListActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.model.TaskStatSection J(com.yunke.helper.ui.newMain.TaskStatListActivity p0)
    {
        return p0.L();
    }

    public static final synthetic com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel K(com.yunke.helper.ui.newMain.TaskStatListActivity p0)
    {
        return p0.M();
    }

    private final com.yunke.helper.ui.newMain.model.TaskStatSection L()
    {
        return ((com.yunke.helper.ui.newMain.model.TaskStatSection) this.a.getValue());
    }

    private final com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel M()
    {
        return ((com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel) this.b.getValue());
    }

    protected void initView()
    {
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.M().f();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        this.getWindow().getDecorView().setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(androidx.core.content.ContextCompat.getColor(this, 2131100677));
        androidx.compose.ui.platform.ComposeView v2_1 = new androidx.compose.ui.platform.ComposeView(this, 0, 0, 6, 0);
        v2_1.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-203046465, 1, new com.yunke.helper.ui.newMain.TaskStatListActivity$setContentId$view$1$1(this)));
        this.setRootView(v2_1);
        return 0;
    }
}
