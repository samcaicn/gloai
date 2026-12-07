package com.yunke.home.ui.ttsbank;
public final class ShowTTSBankActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.ttsbank.ShowTTSBankActivity$Companion Companion;

    static ShowTTSBankActivity()
    {
        com.yunke.home.ui.ttsbank.ShowTTSBankActivity.Companion = new com.yunke.home.ui.ttsbank.ShowTTSBankActivity$Companion(0);
        return;
    }

    public ShowTTSBankActivity()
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

    public void setupViews(android.os.Bundle p7)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment v1_2 = new com.yunke.home.ui.ttsbank.remote.RemoteTTSTabFragment();
        androidx.fragment.app.FragmentTransaction v7_2 = this.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "beginTransaction(...)");
        androidx.fragment.app.FragmentManager v6_1 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v6_1, v7_2), v1_2, 0, 0, 6, 0);
        v7_2.commit();
        return;
    }
}
