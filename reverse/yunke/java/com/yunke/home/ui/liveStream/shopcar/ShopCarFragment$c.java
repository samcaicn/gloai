package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarFragment$c implements com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView$a {
    public final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarFragment a;

    public ShopCarFragment$c(com.yunke.home.ui.liveStream.shopcar.ShopCarFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.api.studio.model.ShopCarKeywordVO p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "shopCarKeywordVO");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "selectedKeywords");
        com.yunke.home.ui.liveStream.shopcar.ShopCarFragment.D(this.a, p2);
        com.yunke.home.ui.liveStream.shopcar.ShopCarFragment.B(this.a).q(p3);
        return;
    }
}
