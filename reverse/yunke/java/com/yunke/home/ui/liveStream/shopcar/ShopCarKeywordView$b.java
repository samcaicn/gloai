package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarKeywordView$b implements com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog$a {
    public final synthetic com.yunke.api.studio.model.ShopCarKeywordVO a;
    public final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView b;
    public final synthetic int c;

    public ShopCarKeywordView$b(com.yunke.api.studio.model.ShopCarKeywordVO p1, com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p2)
    {
        if (p2 == null) {
            p2 = "";
        }
        this.a.setShowProductIndex(p2);
        com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView.c(this.b).notifyItemChanged(this.c);
        return;
    }
}
