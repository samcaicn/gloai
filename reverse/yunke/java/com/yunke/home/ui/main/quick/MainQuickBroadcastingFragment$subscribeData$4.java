package com.yunke.home.ui.main.quick;
final class MainQuickBroadcastingFragment$subscribeData$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment this$0;

    public MainQuickBroadcastingFragment$subscribeData$4(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p1)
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
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.android.lib.base.data.a.a)) && ((p2 instanceof p.a))) {
            com.yunke.home.ui.main.quick.LivePlatformAdapter v1_2 = com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment.C(this.this$0);
            if (v1_2 != null) {
                v1_2.b(((java.util.List) ((p.a) p2).c()));
            }
        }
        return;
    }
}
