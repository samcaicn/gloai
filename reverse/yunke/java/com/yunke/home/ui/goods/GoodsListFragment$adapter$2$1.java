package com.yunke.home.ui.goods;
final class GoodsListFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.goods.GoodsListFragment this$0;

    public GoodsListFragment$adapter$2$1(com.yunke.home.ui.goods.GoodsListFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p3)
    {
        com.yunke.home.model.response.Goods v3_2 = ((com.yunke.home.model.response.Goods) com.yunke.home.ui.goods.GoodsListFragment.M(this.this$0).getItem(p3));
        if (v3_2 != null) {
            android.content.Context v2_1 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
            com.yunke.home.ui.goods.GoodsDetailActivity.Companion.start(v2_1, v3_2);
        }
        return;
    }
}
