package com.yunke.home.ui.liveStream.quicklive;
public final class BaseLiveFragment$g implements com.yunke.home.ui.liveStream.quicklive.ChooseShopCarTypeDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment a;

    public BaseLiveFragment$g(com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p18, boolean p19)
    {
        if (!p19) {
            if (this.a.T().m0() != null) {
                com.yunke.home.model.vo.ShopCarRuleVO v2_1 = this.a.T().m0();
                if (v2_1 != null) {
                    v2_1.setType(p18);
                }
            } else {
                com.yunke.home.model.vo.ShopCarRuleVO v2_3 = this.a.T();
                com.yunke.home.model.vo.ShopCarRuleVO v3_1 = new com.yunke.home.model.vo.ShopCarRuleVO(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, this.a.T().a0(), 1023, 0);
                v3_1.setType(p18);
                v2_3.N0(v3_1);
            }
        } else {
            com.yunke.home.model.vo.ShopCarRuleVO v2_6 = this.a.T();
            com.yunke.home.model.vo.ShopCarRuleVO v3_3 = new com.yunke.home.model.vo.ShopCarRuleVO(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, this.a.T().a0(), 1023, 0);
            v3_3.setType(p18);
            v2_6.N0(v3_3);
        }
        androidx.fragment.app.FragmentManager v0_2 = this.a.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireActivity(...)");
        androidx.fragment.app.FragmentTransaction v1_3 = v0_2.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "beginTransaction(...)");
        androidx.fragment.app.FragmentManager v0_3 = v0_2.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v0_3, v1_3), 0, new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment(), 0, 0, 13, 0);
        v1_3.commit();
        return;
    }
}
