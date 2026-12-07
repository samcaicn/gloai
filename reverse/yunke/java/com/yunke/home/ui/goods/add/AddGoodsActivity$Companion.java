package com.yunke.home.ui.goods.add;
public final class AddGoodsActivity$Companion {

    private AddGoodsActivity$Companion()
    {
        return;
    }

    public synthetic AddGoodsActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic android.content.Intent newIntent$default(com.yunke.home.ui.goods.add.AddGoodsActivity$Companion p0, android.content.Context p1, Long p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.newIntent(p1, p2);
    }

    public static synthetic void to$default(com.yunke.home.ui.goods.add.AddGoodsActivity$Companion p0, android.content.Context p1, Long p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.to(p1, p2);
        return;
    }

    public final android.content.Intent newIntent(android.content.Context p2, Long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.goods.add.AddGoodsActivity);
        if (p3 != null) {
            v1_1.putExtra("key_goods_id", p3.longValue());
        }
        return v1_1;
    }

    public final void to(android.content.Context p2, Long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        p2.startActivity(this.newIntent(p2, p3));
        return;
    }
}
