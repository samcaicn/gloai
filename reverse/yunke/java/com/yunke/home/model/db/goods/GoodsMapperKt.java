package com.yunke.home.model.db.goods;
public final class GoodsMapperKt {

    public static final com.yunke.home.model.response.Goods toGoods(com.yunke.home.model.db.goods.GoodsEntity p35)
    {
        com.yunke.home.model.db.goods.GoodsEntity v1 = p35;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "<this>");
        String v19 = kotlin.collections.CollectionsKt___CollectionsKt.k0(p35.getMainPicPaths(), "、", 0, 0, 0, 0, 0, 62, 0);
        String v0_3 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.d0(p35.getMainPicPaths()));
        if (v0_3 == null) {
            v0_3 = "";
        }
        int v23_0;
        String v17 = v0_3;
        String v0_4 = kotlin.collections.CollectionsKt___CollectionsKt.k0(p35.getDetailPicPaths(), "、", 0, 0, 0, 0, 0, 62, 0);
        if (p35.getDetailPicPaths().isEmpty()) {
            v23_0 = 0;
        } else {
            v23_0 = v0_4;
        }
        int v26_0;
        int v25_0 = p35.getFirstCategory();
        int v22_0 = p35.getSecondCategory();
        String v0_5 = p35.getGoodsUrl();
        if (kotlin.text.StringsKt__StringsKt.W(p35.getGoodsUrl())) {
            v26_0 = 0;
        } else {
            v26_0 = v0_5;
        }
        return new com.yunke.home.model.response.Goods(p35.getId(), p35.getName(), p35.getPrice(), p35.getOriginPrice(), v17, p35.getGoodsUrl(), v19, 0, 0, 0, 0, 0, 0, 0, 0, new com.yunke.home.model.response.GoodsExt(0, v22_0, v23_0, v1.getDiscounts(), v25_0, v26_0, 0, 0, p35.getSaleTips(), v1.getSalesGuarantee(), 0, 0, 3265, 0), 32640, 0);
    }

    public static final com.yunke.home.model.response.Goods toGoods(com.yunke.home.model.response.GoodsBean p31)
    {
        com.yunke.home.model.response.GoodsBean v1 = p31;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "<this>");
        int v0_2 = p31.getMainPicPaths();
        if (v0_2 == 0) {
            v0_2 = kotlin.collections.o.j();
        }
        com.yunke.home.model.response.GoodsExt v2_5 = v0_2;
        int v0_1 = p31.getDetailPicPaths();
        if (v0_1 == 0) {
            v0_1 = kotlin.collections.o.j();
        }
        String v19 = kotlin.collections.CollectionsKt___CollectionsKt.k0(v2_5, "、", 0, 0, 0, 0, 0, 62, 0);
        com.yunke.home.model.response.GoodsExt v2_1 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.d0(v2_5));
        if (v2_1 == null) {
            v2_1 = "";
        }
        String v17 = v2_1;
        int v3_1 = v0_1;
        int v0_3 = kotlin.collections.CollectionsKt___CollectionsKt.k0(v3_1, "、", 0, 0, 0, 0, 0, 62, 0);
        if (v3_1.isEmpty()) {
            v0_3 = 0;
        }
        return new com.yunke.home.model.response.Goods(p31.getId(), v1.getName(), v1.getPrice(), v1.getOriginPrice(), v17, 0, v19, 0, 0, 0, 0, 0, 0, 0, 0, new com.yunke.home.model.response.GoodsExt(0, p31.getSecondCategory(), v0_3, p31.getDiscounts(), p31.getFirstCategory(), 0, 0, 0, p31.getSaleTips(), p31.getSalesGuarantee(), 0, 0, 3297, 0), 32672, 0);
    }
}
