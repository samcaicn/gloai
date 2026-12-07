package com.yunke.helper.ui.newMain;
public final class CusListActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.ui.newMain.CusListActivity$Companion c = None;
    public static final int d = 0;
    private static final String e = "cus_list_type";
    private final kotlin.Lazy a;
    private final kotlin.Lazy b;

    static CusListActivity()
    {
        com.yunke.helper.ui.newMain.CusListActivity.c = new com.yunke.helper.ui.newMain.CusListActivity$Companion(0);
        com.yunke.helper.ui.newMain.CusListActivity.d = 8;
        return;
    }

    public CusListActivity()
    {
        this.a = kotlin.LazyKt.lazy(new com.yunke.helper.ui.newMain.CusListActivity$cusType$2(this));
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.newMain.viewModel.CusListViewModel), new com.yunke.helper.ui.newMain.CusListActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.newMain.CusListActivity$viewModel$2(this), new com.yunke.helper.ui.newMain.CusListActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static final synthetic void J(com.yunke.helper.ui.newMain.CusListActivity p0, String p1)
    {
        p0.M(p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.model.CusListType K(com.yunke.helper.ui.newMain.CusListActivity p0)
    {
        return p0.N();
    }

    public static final synthetic com.yunke.helper.ui.newMain.viewModel.CusListViewModel L(com.yunke.helper.ui.newMain.CusListActivity p0)
    {
        return p0.O();
    }

    private final void M(String p3)
    {
        int v0_2 = this.getSystemService("clipboard");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((android.content.ClipboardManager) v0_2).setPrimaryClip(android.content.ClipData.newPlainText("wx_alias", p3));
        android.widget.Toast.makeText(this, "已复制微信号", 0).show();
        return;
    }

    private final com.yunke.helper.ui.newMain.model.CusListType N()
    {
        return ((com.yunke.helper.ui.newMain.model.CusListType) this.a.getValue());
    }

    private final com.yunke.helper.ui.newMain.viewModel.CusListViewModel O()
    {
        return ((com.yunke.helper.ui.newMain.viewModel.CusListViewModel) this.b.getValue());
    }

    protected void initView()
    {
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.O().j();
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
        v2_1.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(316398159, 1, new com.yunke.helper.ui.newMain.CusListActivity$setContentId$view$1$1(this)));
        this.setRootView(v2_1);
        return 0;
    }
}
