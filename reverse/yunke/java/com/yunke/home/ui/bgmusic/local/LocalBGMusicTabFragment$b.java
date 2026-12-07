package com.yunke.home.ui.bgmusic.local;
public final class LocalBGMusicTabFragment$b implements c1.b {
    public final synthetic com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment a;

    public LocalBGMusicTabFragment$b(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p3)
    {
        com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p10)
    {
        if (!com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment.A(this.a).isEmpty()) {
            int v10_8 = this.a.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_8, "requireActivity(...)");
            com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment v9_1 = this.a;
            androidx.fragment.app.FragmentTransaction v0_1 = v10_8.getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "beginTransaction(...)");
            int v10_2 = v10_8.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_2, "getSupportFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v10_2, v0_1);
            com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment.H(v9_1, 1);
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(v2_1, 0, new com.yunke.home.ui.group.bgmusic.BGMusicManageGroupFragment(), 0, 0, 13, 0);
            v0_1.commit();
            return;
        } else {
            this.a.P();
            com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment.I(this.a, 0);
            com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment.K(this.a);
            return;
        }
    }
}
