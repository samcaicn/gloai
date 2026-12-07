package com.yunke.home.ui.goods;
public final class GoodsChooseActivity$Companion {

    private GoodsChooseActivity$Companion()
    {
        return;
    }

    public synthetic GoodsChooseActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic void start$default(com.yunke.home.ui.goods.GoodsChooseActivity$Companion p0, android.content.Context p1, long p2, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = -1;
        }
        p0.start(p1, p2);
        return;
    }

    public final com.yunke.home.model.response.GoodsBean getResultGoods(android.content.Intent p1)
    {
        if (p1 == null) {
            return 0;
        } else {
            return ((com.yunke.home.model.response.GoodsBean) p1.getParcelableExtra("result_goods"));
        }
    }

    public final void start(android.content.Context p3, long p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        android.content.Intent v2_1 = new android.content.Intent;
        v2_1(p3, com.yunke.home.ui.goods.GoodsChooseActivity);
        if (p4 > 0) {
            v2_1.putExtra("preselected_goods_id", p4);
        }
        p3.startActivity(v2_1);
        return;
    }
}
