package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarProductView$a implements com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog$a {
    public final synthetic com.yunke.home.model.vo.ShopCarProductVO a;
    public final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarProductView b;
    public final synthetic int c;

    public ShopCarProductView$a(com.yunke.home.model.vo.ShopCarProductVO p1, com.yunke.home.ui.liveStream.shopcar.ShopCarProductView p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p2)
    {
        this.a.setShowProductIndex(p2);
        com.yunke.home.ui.liveStream.shopcar.ShopCarProductView.c(this.b).notifyItemChanged(this.c);
        return;
    }
}
