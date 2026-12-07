package com.yunke.home.ui.liveStream.shopcar;
final class ShopCarForStudioFragment$handleDigitalGoodsResult$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.model.response.HBOpenGoodsItem $goods;
    final synthetic String $goodsId;
    final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment this$0;

    public ShopCarForStudioFragment$handleDigitalGoodsResult$2(String p1, com.yunke.home.model.response.HBOpenGoodsItem p2, com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p3)
    {
        this.$goodsId = p1;
        this.$goods = p2;
        this.this$0 = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "index");
        ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).digitalGoodsView.e(new com.yunke.api.rpa.model.DigitalGoodsBinding(this.$goodsId, this.$goods.displayName(), this.$goods.coverUrl(), p5));
        return;
    }
}
