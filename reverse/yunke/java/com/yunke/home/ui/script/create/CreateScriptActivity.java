package com.yunke.home.ui.script.create;
public final class CreateScriptActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.script.create.CreateScriptActivity$Companion Companion;

    static CreateScriptActivity()
    {
        com.yunke.home.ui.script.create.CreateScriptActivity.Companion = new com.yunke.home.ui.script.create.CreateScriptActivity$Companion(0);
        return;
    }

    public CreateScriptActivity()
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
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v1 = 1;
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        androidx.fragment.app.FragmentTransaction v10_2 = ((com.yunke.home.model.response.GoodsBean) this.getIntent().getParcelableExtra("goods"));
        String v0_1 = this.getIntent().getBooleanExtra("return_content_only", 0);
        if ((!this.getIntent().getBooleanExtra("return_script_mode", 0)) && (v0_1 == null)) {
            v1 = 0;
        }
        com.yunke.home.ui.script.create.CreateScriptFragment v4_1 = com.yunke.home.ui.script.create.CreateScriptFragment.Companion.newInstance(v10_2, v1, v0_1);
        androidx.fragment.app.FragmentTransaction v10_4 = this.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_4, "beginTransaction(...)");
        androidx.fragment.app.FragmentManager v9_1 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_1, v10_4), v4_1, 0, 0, 6, 0);
        v10_4.commit();
        return;
    }
}
