package com.yunke.home.ui.liveStream.shopcar;
final class ShopCarForStudioFragment$setupExclusiveSwitches$turnOffDigital$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment this$0;

    public ShopCarForStudioFragment$setupExclusiveSwitches$turnOffDigital$1(com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1).booleanValue());
        return kotlin.l.a;
    }

    public final void invoke(boolean p1)
    {
        if (p1 != 0) {
            ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).digitalGoodsView.setChecked(0);
        }
        return;
    }
}
