package com.yunke.home.ui.liveStream.shopcar;
final class ShopCarKeywordView$shopCarKeywordAdapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView this$0;

    public ShopCarKeywordView$shopCarKeywordAdapter$2$2(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView p1)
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

    public final void invoke(int p4)
    {
        com.yunke.api.studio.model.ShopCarKeywordVO v4_2 = ((com.yunke.api.studio.model.ShopCarKeywordVO) com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView.c(this.this$0).getItem(p4));
        if (v4_2 != null) {
            java.util.ArrayList v0_3 = new java.util.ArrayList();
            java.util.Iterator v1_2 = com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView.c(this.this$0).g().iterator();
            while (v1_2.hasNext()) {
                v0_3.addAll(((com.yunke.api.studio.model.ShopCarKeywordVO) v1_2.next()).getKeywords());
            }
            com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView$a v3_2 = com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView.b(this.this$0);
            if (v3_2 != null) {
                v3_2.a(v4_2, v0_3);
            }
        }
        return;
    }
}
