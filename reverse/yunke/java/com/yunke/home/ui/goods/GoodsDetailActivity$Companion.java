package com.yunke.home.ui.goods;
public final class GoodsDetailActivity$Companion {

    private GoodsDetailActivity$Companion()
    {
        return;
    }

    public synthetic GoodsDetailActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void start(android.content.Context p2, com.yunke.home.model.response.Goods p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "goods");
        android.content.Intent v1_2 = new android.content.Intent;
        v1_2(p2, com.yunke.home.ui.goods.GoodsDetailActivity);
        v1_2.putExtra("key_goods", p3);
        p2.startActivity(v1_2);
        return;
    }
}
