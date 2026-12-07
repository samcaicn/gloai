package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarTimeView$a implements com.yunke.home.ui.liveStream.shopcar.SetTimeDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView a;
    public final synthetic int b;
    public final synthetic com.yunke.api.studio.model.ShopCarTimeVO c;

    public ShopCarTimeView$a(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView p1, int p2, com.yunke.api.studio.model.ShopCarTimeVO p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(long p7, long p9)
    {
        if (com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView.d(this.a, p7, p9, this.b)) {
            this.c.setStartTime(p7);
            this.c.setEndTime(p9);
            com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView.c(this.a).notifyItemChanged(this.b);
            return;
        } else {
            return;
        }
    }
}
