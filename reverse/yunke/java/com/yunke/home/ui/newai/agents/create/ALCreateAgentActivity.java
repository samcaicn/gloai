package com.yunke.home.ui.newai.agents.create;
public final class ALCreateAgentActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.newai.agents.create.ALCreateAgentActivity$Companion Companion;

    static ALCreateAgentActivity()
    {
        com.yunke.home.ui.newai.agents.create.ALCreateAgentActivity.Companion = new com.yunke.home.ui.newai.agents.create.ALCreateAgentActivity$Companion(0);
        return;
    }

    public ALCreateAgentActivity()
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

    public void setupViews(android.os.Bundle p10)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        String v10_1 = this.getIntent().getStringExtra("agent_json");
        boolean v0_1 = this.getIntent().getBooleanExtra("is_current", 0);
        androidx.fragment.app.FragmentTransaction v1_2 = this.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "beginTransaction(...)");
        com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$Companion v9_1 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_1, v1_2), com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.Companion.newInstance(v10_1, v0_1), 0, 0, 6, 0);
        v1_2.commit();
        return;
    }
}
