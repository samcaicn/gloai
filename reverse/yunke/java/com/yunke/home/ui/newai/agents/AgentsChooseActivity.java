package com.yunke.home.ui.newai.agents;
public final class AgentsChooseActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.newai.agents.AgentsChooseActivity$Companion Companion;

    static AgentsChooseActivity()
    {
        com.yunke.home.ui.newai.agents.AgentsChooseActivity.Companion = new com.yunke.home.ui.newai.agents.AgentsChooseActivity$Companion(0);
        return;
    }

    public AgentsChooseActivity()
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
        java.io.Serializable v10_1 = this.getIntent().getExtras();
        if (v10_1 != null) {
            java.io.Serializable v10_2 = v10_1.getSerializable("model");
            if ((v10_2 != null) && ((v10_2 instanceof com.yunke.home.model.vo.ChooseRobotVO))) {
                androidx.fragment.app.FragmentTransaction v1_2 = this.getSupportFragmentManager().beginTransaction();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "beginTransaction(...)");
                android.os.Bundle v9_1 = this.getSupportFragmentManager();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "getSupportFragmentManager(...)");
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v3_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_1, v1_2);
                com.yunke.home.ui.alai.agents.ALAgentsFragment v4_1 = new com.yunke.home.ui.alai.agents.ALAgentsFragment();
                android.os.Bundle v9_2 = new android.os.Bundle;
                v9_2();
                v9_2.putSerializable("model", v10_2);
                v4_1.setArguments(v9_2);
                com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v3_1, v4_1, 0, 0, 6, 0);
                v1_2.commit();
            }
        }
        return;
    }
}
