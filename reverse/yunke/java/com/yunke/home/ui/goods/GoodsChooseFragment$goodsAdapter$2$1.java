package com.yunke.home.ui.goods;
final class GoodsChooseFragment$goodsAdapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.goods.GoodsChooseFragment this$0;

    public GoodsChooseFragment$goodsAdapter$2$1(com.yunke.home.ui.goods.GoodsChooseFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.model.response.GoodsBean) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.response.GoodsBean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "entity");
        com.yunke.home.ui.goods.GoodsChooseFragment.O(this.this$0, p3);
        com.yunke.home.ui.goods.GoodsChooseFragment.K(this.this$0).y(Long.valueOf(p3.getId()));
        return;
    }
}
