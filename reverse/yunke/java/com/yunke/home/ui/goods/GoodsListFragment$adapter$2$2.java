package com.yunke.home.ui.goods;
final class GoodsListFragment$adapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.goods.GoodsListFragment this$0;

    public GoodsListFragment$adapter$2$2(com.yunke.home.ui.goods.GoodsListFragment p1)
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

    public final void invoke(int p2)
    {
        com.yunke.home.ui.goods.GoodsOptionBottomSheetFragment.Companion.newInstance(p2).show(this.this$0.getChildFragmentManager(), "GoodsOptionBottomSheet");
        return;
    }
}
