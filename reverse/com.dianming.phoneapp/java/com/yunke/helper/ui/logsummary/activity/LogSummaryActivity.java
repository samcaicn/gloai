package com.yunke.helper.ui.logsummary.activity;
public final class LogSummaryActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityAiLogSummarBinding a;

    static LogSummaryActivity()
    {
        return;
    }

    public LogSummaryActivity()
    {
        return;
    }

    private final void J()
    {
        this.getSupportFragmentManager().beginTransaction().replace(2131363228, new com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment()).commit();
        return;
    }

    protected void initView()
    {
        com.hjq.bar.TitleBar v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.logsummary.activity.LogSummaryActivity$initView$1(this));
        this.J();
        return;
    }

    public void onClick(android.view.View p1)
    {
        if (p1 != null) {
            p1.getId();
        }
        return;
    }

    protected void onResume()
    {
        super.onResume();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiLogSummarBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…this@LogSummaryActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
