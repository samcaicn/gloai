package com.yunke.home.ui.liveStream.shopcar.hbxgoods;
final class HBXGoodsChooseFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment this$0;

    public HBXGoodsChooseFragment$adapter$2$1(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.model.response.HBOpenGoodsItem) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.response.HBOpenGoodsItem p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        android.content.Intent v0_2 = new android.content.Intent();
        v0_2.putExtra("result_hbx_goods", p3);
        this.this$0.requireActivity().setResult(-1, v0_2);
        this.this$0.requireActivity().finish();
        return;
    }
}
