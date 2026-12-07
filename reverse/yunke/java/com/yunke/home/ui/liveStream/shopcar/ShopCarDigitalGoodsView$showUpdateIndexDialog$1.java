package com.yunke.home.ui.liveStream.shopcar;
final class ShopCarDigitalGoodsView$showUpdateIndexDialog$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.api.rpa.model.DigitalGoodsBinding $item;
    final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView this$0;

    public ShopCarDigitalGoodsView$showUpdateIndexDialog$1(com.yunke.api.rpa.model.DigitalGoodsBinding p1, com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView p2)
    {
        this.$item = p1;
        this.this$0 = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "index");
        this.$item.setProductIndex(p2);
        this.this$0.j();
        return;
    }
}
