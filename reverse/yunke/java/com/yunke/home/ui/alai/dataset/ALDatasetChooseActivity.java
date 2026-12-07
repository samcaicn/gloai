package com.yunke.home.ui.alai.dataset;
public final class ALDatasetChooseActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.alai.dataset.ALDatasetChooseActivity$Companion Companion;

    static ALDatasetChooseActivity()
    {
        com.yunke.home.ui.alai.dataset.ALDatasetChooseActivity.Companion = new com.yunke.home.ui.alai.dataset.ALDatasetChooseActivity$Companion(0);
        return;
    }

    public ALDatasetChooseActivity()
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

    public void setupViews(android.os.Bundle p8)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        androidx.fragment.app.FragmentTransaction v8_1 = this.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "beginTransaction(...)");
        androidx.fragment.app.FragmentManager v7_1 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v7_1, v8_1), new com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment(), 0, 0, 6, 0);
        v8_1.commit();
        return;
    }
}
