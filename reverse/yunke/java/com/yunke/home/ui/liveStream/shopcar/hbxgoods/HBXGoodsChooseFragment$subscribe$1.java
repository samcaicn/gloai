package com.yunke.home.ui.liveStream.shopcar.hbxgoods;
final class HBXGoodsChooseFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment this$0;

    public HBXGoodsChooseFragment$subscribe$1(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p4)
    {
        if (!(p4 instanceof com.android.lib.base.data.a)) {
            if (!(p4 instanceof p.b)) {
                if ((p4 instanceof p.d)) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(p4);
                    if (!(((p.d) p4) instanceof p.c)) {
                        if ((((p.d) p4) instanceof p.a)) {
                            com.android.lib.base.ui.c.d(this.this$0, ((java.util.List) ((p.a) p4).c()), new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment$subscribe$1$2(kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment.K(this.this$0).i().getValue(), Boolean.TRUE)), 0);
                        }
                    } else {
                        com.android.lib.base.ui.c.d(this.this$0, 0, com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment$subscribe$1$1.INSTANCE, 0);
                        return;
                    }
                }
                return;
            } else {
                com.android.lib.base.ui.c.a(this.this$0, ((p.b) p4).a());
                return;
            }
        } else {
            com.android.lib.base.ui.c.e(this.this$0);
            return;
        }
    }
}
