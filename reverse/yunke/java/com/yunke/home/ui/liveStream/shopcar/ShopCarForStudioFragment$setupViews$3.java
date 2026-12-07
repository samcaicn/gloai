package com.yunke.home.ui.liveStream.shopcar;
final class ShopCarForStudioFragment$setupViews$3 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment this$0;

    public ShopCarForStudioFragment$setupViews$3(com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        int v0_8 = ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).digitalGoodsView.getBindings();
        java.util.ArrayList v1_0 = new java.util.ArrayList(kotlin.collections.p.t(v0_8, 10));
        int v0_1 = v0_8.iterator();
        while (v0_1.hasNext()) {
            v1_0.add(((com.yunke.api.rpa.model.DigitalGoodsBinding) v0_1.next()).getGoodsId());
        }
        int v0_3 = com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment.B(this.this$0);
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chooseDigitalGoodsLauncher");
            v0_3 = 0;
        }
        android.content.Intent v4_2 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "requireContext(...)");
        v0_3.launch(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseActivity.Companion.intent(v4_2, v1_0));
        return;
    }
}
