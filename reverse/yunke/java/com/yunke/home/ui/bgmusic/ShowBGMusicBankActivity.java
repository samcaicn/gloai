package com.yunke.home.ui.bgmusic;
public final class ShowBGMusicBankActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.bgmusic.ShowBGMusicBankActivity$Companion Companion;

    static ShowBGMusicBankActivity()
    {
        com.yunke.home.ui.bgmusic.ShowBGMusicBankActivity.Companion = new com.yunke.home.ui.bgmusic.ShowBGMusicBankActivity$Companion(0);
        return;
    }

    public ShowBGMusicBankActivity()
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
        androidx.fragment.app.FragmentTransaction v7_3;
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        if (!this.getIntent().getBooleanExtra("isRemote", 1)) {
            v7_3 = new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment();
        } else {
            v7_3 = new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment();
        }
        com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment v1_0 = v7_3;
        androidx.fragment.app.FragmentTransaction v7_6 = this.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "beginTransaction(...)");
        androidx.fragment.app.FragmentManager v6_1 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v6_1, v7_6), v1_0, 0, 0, 6, 0);
        v7_6.commit();
        return;
    }
}
