package com.yunke.home.ui.liveStream.shopcar.hbxgoods;
final class HBXGoodsChooseFragment$excludeIds$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment this$0;

    public HBXGoodsChooseFragment$excludeIds$2(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }

    public final java.util.HashSet invoke()
    {
        java.util.HashSet v1_6 = this.this$0.requireActivity().getIntent().getStringArrayListExtra("exclude_goods_ids");
        if (v1_6 != null) {
            java.util.HashSet v1_2 = kotlin.collections.CollectionsKt___CollectionsKt.D0(v1_6);
            if (v1_2 != null) {
                return v1_2;
            }
        }
        java.util.HashSet v1_3 = new java.util.HashSet;
        v1_3();
        return v1_3;
    }
}
