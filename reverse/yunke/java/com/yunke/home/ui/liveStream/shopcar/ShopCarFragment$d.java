package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarFragment$d implements com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarFragment a;

    public ShopCarFragment$d(com.yunke.home.ui.liveStream.shopcar.ShopCarFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        com.yunke.home.ui.liveStream.shopcar.ShopCarFragment.B(this.a).i(p2);
        return;
    }

    public void b(java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "body");
        if (com.yunke.home.ui.liveStream.shopcar.ShopCarFragment.z(this.a) != null) {
            com.yunke.home.ui.liveStream.shopcar.ShopCarFragment v0_3 = this.a;
            com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView v7_5 = p7.iterator();
            while (v7_5.hasNext()) {
                String v1_2 = ((com.yunke.home.model.vo.ChooseLabelVO) v7_5.next());
                java.util.List v2_0 = com.yunke.home.ui.liveStream.shopcar.ShopCarFragment.z(v0_3);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
                java.util.List v2_2 = v2_0.getKeywords().iterator();
                while (v2_2.hasNext()) {
                    String v3_1 = v2_2.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v3_1), v1_2.getName())) {
                    }
                    if (((String) v3_1) == null) {
                        java.util.List v2_3 = com.yunke.home.ui.liveStream.shopcar.ShopCarFragment.z(v0_3);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3);
                        v2_3.getKeywords().add(v1_2.getName());
                    }
                    com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView v7_4 = ((com.yunke.home.databinding.FragmentShopCarBinding) this.a.getVb()).keywordView;
                    com.yunke.api.studio.model.ShopCarKeywordVO v6_2 = com.yunke.home.ui.liveStream.shopcar.ShopCarFragment.z(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_2);
                    v7_4.h(v6_2);
                    return;
                }
                v3_1 = 0;
            }
            v7_4 = ((com.yunke.home.databinding.FragmentShopCarBinding) this.a.getVb()).keywordView;
            v6_2 = com.yunke.home.ui.liveStream.shopcar.ShopCarFragment.z(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_2);
            v7_4.h(v6_2);
            return;
        } else {
            return;
        }
    }
}
