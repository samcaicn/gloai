package com.yunke.home.ui.task.detail;
public final class TaskDetailActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.task.detail.TaskDetailActivity$Companion Companion;

    static TaskDetailActivity()
    {
        com.yunke.home.ui.task.detail.TaskDetailActivity.Companion = new com.yunke.home.ui.task.detail.TaskDetailActivity$Companion(0);
        return;
    }

    public TaskDetailActivity()
    {
        return;
    }

    public Integer layout()
    {
        return Integer.valueOf(com.yunke.base.R$layout.app_base_activity);
    }

    public bridge synthetic Object layout()
    {
        return this.layout();
    }

    public void setupViews(android.os.Bundle p9)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        String v9_1 = this.getIntent().getStringExtra("task_id");
        if (v9_1 == null) {
            v9_1 = "";
        }
        androidx.fragment.app.FragmentTransaction v0_1 = this.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "beginTransaction(...)");
        com.yunke.home.ui.task.detail.TaskDetailFragment$Companion v8_1 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v8_1, v0_1), com.yunke.home.ui.task.detail.TaskDetailFragment.Companion.newInstance(v9_1), 0, 0, 6, 0);
        v0_1.commit();
        return;
    }
}
