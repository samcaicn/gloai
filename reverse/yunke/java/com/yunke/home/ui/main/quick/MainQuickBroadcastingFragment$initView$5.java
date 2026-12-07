package com.yunke.home.ui.main.quick;
final class MainQuickBroadcastingFragment$initView$5 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment this$0;

    public MainQuickBroadcastingFragment$initView$5(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.ui.main.quick.LivePlatformVO) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.ui.main.quick.LivePlatformVO p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        if (p3.getLivePlatform() != com.yunke.api.live.model.LivePlatform.SHOPEE) {
            if (p3.getLivePlatform() == com.yunke.api.live.model.LivePlatform.TIKTOK) {
                com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment.F(this.this$0);
            }
            return;
        } else {
            com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment.E(this.this$0);
            return;
        }
    }
}
