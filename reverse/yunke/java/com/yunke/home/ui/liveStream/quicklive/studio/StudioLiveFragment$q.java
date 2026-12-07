package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLiveFragment$q implements com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;
    public final synthetic boolean b;

    public StudioLiveFragment$q(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(int p22, boolean p23)
    {
        if (!p23) {
            if (this.a.b2().K() != null) {
                androidx.fragment.app.FragmentTransaction v2_1 = this.a.b2().K();
                if (v2_1 != null) {
                    v2_1.setType(p22);
                }
            } else {
                com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.j0(this.a).setType(p22);
            }
        } else {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.j0(this.a).setType(p22);
        }
        androidx.fragment.app.FragmentTransaction v2_8;
        this.a.a2().H();
        com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$Companion v1_3 = this.a;
        String v3_0 = v1_3.b2().K();
        if (v3_0 == null) {
            v2_8 = 0;
        } else {
            v2_8 = com.yunke.api.studio.model.NewShopCarRuleVO.copy$default(v3_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        }
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.X0(v1_3, v2_8);
        com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$Companion v1_5 = this.a.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "requireActivity(...)");
        boolean v0_1 = this.b;
        androidx.fragment.app.FragmentTransaction v2_12 = v1_5.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_12, "beginTransaction(...)");
        com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$Companion v1_6 = v1_5.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_6, v2_12), 0, com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment.Companion.newInstance(v0_1), 0, 0, 13, 0);
        v2_12.commit();
        return;
    }
}
