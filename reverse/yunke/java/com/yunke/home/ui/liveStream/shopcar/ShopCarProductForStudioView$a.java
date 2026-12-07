package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarProductForStudioView$a implements com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog$a {
    public final synthetic com.yunke.api.studio.model.ShopCarProductComponentVO a;
    public final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView b;
    public final synthetic int c;

    public ShopCarProductForStudioView$a(com.yunke.api.studio.model.ShopCarProductComponentVO p1, com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p2)
    {
        this.a.setShowProductIndex(p2);
        com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView.c(this.b).notifyItemChanged(this.c);
        return;
    }
}
