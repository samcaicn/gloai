package com.yunke.home.ui.main.quick;
public final class MainQuickBroadcastingFragment$g implements com.yunke.home.ui.dialog.ChooseLiveTypeDialog$a {
    public final synthetic com.yunke.api.live.model.LivePlatform a;
    public final synthetic com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment b;

    public MainQuickBroadcastingFragment$g(com.yunke.api.live.model.LivePlatform p1, com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.api.live.model.LiveType p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "liveType");
        com.yunke.api.live.model.LivePlatform v1_0 = com.yunke.api.live.LanSoContext.a;
        if ((!v1_0.o()) || (!v1_0.n())) {
            com.yunke.api.live.LanSoContext.m(v1_0, com.yunke.base.YKAppContext.Companion.getContext(), 0, 0, 6, 0);
        }
        if (p8 == com.yunke.api.live.model.LiveType.LIVE_GREEN) {
            com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment v0_2 = this.a;
            if ((v0_2 == com.yunke.api.live.model.LivePlatform.CUSTOM) || (v0_2 == com.yunke.api.live.model.LivePlatform.DY)) {
                this.b.I(v0_2, p8);
                return;
            }
        }
        com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment v0_3 = this.b;
        com.yunke.api.live.model.LivePlatform v1_4 = new android.content.Intent();
        com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment v7_1 = this.a;
        v1_4.setClass(this.b.requireContext(), com.yunke.home.ui.liveStream.QuickLiveActivity);
        v1_4.putExtra("live_platform", v7_1);
        v1_4.putExtra("live_type", p8);
        v0_3.startActivity(v1_4);
        return;
    }
}
