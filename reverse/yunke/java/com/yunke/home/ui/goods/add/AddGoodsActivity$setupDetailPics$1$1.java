package com.yunke.home.ui.goods.add;
final class AddGoodsActivity$setupDetailPics$1$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.goods.add.AddGoodsActivity this$0;

    public AddGoodsActivity$setupDetailPics$1$1(com.yunke.home.ui.goods.add.AddGoodsActivity p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.l.a;
    }

    public final void invoke(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "paths");
        com.yunke.home.ui.goods.add.AddGoodsActivity v0_1 = this.this$0;
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            if (com.yunke.home.ui.goods.add.AddGoodsActivity.v(v0_1).size() < 10) {
                com.yunke.home.ui.goods.add.AddGoodsActivity.v(v0_1).add(((String) v5_1.next()));
            }
        }
        com.yunke.home.ui.goods.add.AddGoodsActivity.D(this.this$0);
        return;
    }
}
