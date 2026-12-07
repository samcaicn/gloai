package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarTimeView$b implements com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog$a {
    public final synthetic com.yunke.api.studio.model.ShopCarTimeVO a;
    public final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView b;
    public final synthetic int c;

    public ShopCarTimeView$b(com.yunke.api.studio.model.ShopCarTimeVO p1, com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p2)
    {
        this.a.setShowIndex(p2);
        com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView.c(this.b).notifyItemChanged(this.c);
        return;
    }
}
