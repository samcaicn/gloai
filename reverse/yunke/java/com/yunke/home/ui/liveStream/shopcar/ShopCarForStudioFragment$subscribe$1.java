package com.yunke.home.ui.liveStream.shopcar;
final class ShopCarForStudioFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment this$0;

    public ShopCarForStudioFragment$subscribe$1(com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p2)
    {
        if (!(p2 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.android.lib.base.data.a.a)) {
                if (!(p2 instanceof p.a)) {
                    if ((p2 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment.G(this.this$0, ((kotlin.Pair) ((p.a) p2).c()));
                    com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment.H(this.this$0);
                    return;
                }
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            return;
        }
    }
}
