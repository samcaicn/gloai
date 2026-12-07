package com.yunke.home.ui.script;
public final class ChooseScriptForStudioActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.script.ChooseScriptForStudioActivity$Companion Companion;

    static ChooseScriptForStudioActivity()
    {
        com.yunke.home.ui.script.ChooseScriptForStudioActivity.Companion = new com.yunke.home.ui.script.ChooseScriptForStudioActivity$Companion(0);
        return;
    }

    public ChooseScriptForStudioActivity()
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

    public void setupViews(android.os.Bundle p11)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        long v0_0 = this.getIntent().getLongExtra("selected_script_id", -1);
        androidx.fragment.app.FragmentTransaction v11_2 = this.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "beginTransaction(...)");
        android.os.Bundle v10_1 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v4_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v10_1, v11_2);
        com.yunke.home.ui.script.ChooseScriptForStudioFragment v5_1 = new com.yunke.home.ui.script.ChooseScriptForStudioFragment();
        android.os.Bundle v10_2 = new android.os.Bundle;
        v10_2();
        if (v0_0 >= 0) {
            v10_2.putLong("selected_script_id", v0_0);
        }
        v5_1.setArguments(v10_2);
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(v4_1, v5_1, 0, 0, 6, 0);
        v11_2.commit();
        return;
    }
}
