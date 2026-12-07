package com.yunke.home.ui.liveStream.shopcar.hbxgoods;
public final class HBXGoodsChooseActivity$Companion {

    private HBXGoodsChooseActivity$Companion()
    {
        return;
    }

    public synthetic HBXGoodsChooseActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic android.content.Intent intent$default(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseActivity$Companion p0, android.content.Context p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = kotlin.collections.o.j();
        }
        return p0.intent(p1, p2);
    }

    public final com.yunke.home.model.response.HBOpenGoodsItem getResultGoods(android.content.Intent p2)
    {
        if (p2 == null) {
            return 0;
        } else {
            return ((com.yunke.home.model.response.HBOpenGoodsItem) androidx.core.content.IntentCompat.getParcelableExtra(p2, "result_hbx_goods", com.yunke.home.model.response.HBOpenGoodsItem));
        }
    }

    public final android.content.Intent intent(android.content.Context p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "excludeIds");
        android.content.Intent v1_2 = new android.content.Intent;
        v1_2(p2, com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseActivity);
        v1_2.putStringArrayListExtra("exclude_goods_ids", new java.util.ArrayList(p3));
        return v1_2;
    }
}
