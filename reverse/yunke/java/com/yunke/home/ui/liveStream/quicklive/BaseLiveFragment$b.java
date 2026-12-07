package com.yunke.home.ui.liveStream.quicklive;
public final class BaseLiveFragment$b implements com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment a;

    public BaseLiveFragment$b(com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p10)
    {
        if (p10 != null) {
            androidx.fragment.app.FragmentManager v9_6 = this.a.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_6, "requireActivity(...)");
            androidx.fragment.app.FragmentTransaction v10_1 = v9_6.getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "beginTransaction(...)");
            androidx.fragment.app.FragmentManager v9_1 = v9_6.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "getSupportFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_1, v10_1), 0, new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment(), 0, 0, 13, 0);
            v10_1.commit();
            return;
        } else {
            androidx.fragment.app.FragmentManager v9_3 = this.a.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "requireActivity(...)");
            androidx.fragment.app.FragmentTransaction v10_3 = v9_3.getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "beginTransaction(...)");
            androidx.fragment.app.FragmentManager v9_4 = v9_3.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "getSupportFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_4, v10_3), 0, new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment(), 0, 0, 13, 0);
            v10_3.commit();
            return;
        }
    }
}
