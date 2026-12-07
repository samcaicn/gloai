package com.yunke.home.ui.main.quick;
public final class MainQuickBroadcastingFragment$b implements com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog$a {
    public final synthetic com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment a;
    public final synthetic com.yunke.api.live.model.LivePlatform b;
    public final synthetic com.yunke.api.live.model.LiveType c;

    public MainQuickBroadcastingFragment$b(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p1, com.yunke.api.live.model.LivePlatform p2, com.yunke.api.live.model.LiveType p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(int p6)
    {
        com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment v0 = this.a;
        android.content.Intent v1_1 = new android.content.Intent();
        com.yunke.api.live.model.LivePlatform v3 = this.b;
        String v5_2 = this.c;
        v1_1.setClass(this.a.requireContext(), com.yunke.home.ui.liveStream.QuickLiveActivity);
        v1_1.putExtra("live_platform", v3);
        v1_1.putExtra("live_type", v5_2);
        v1_1.putExtra("ratio_type", p6);
        v0.startActivity(v1_1);
        return;
    }
}
