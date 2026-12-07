package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLiveFragment$k implements com.yunke.home.ui.dialog.ChooseRoomPlatformDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;

    public StudioLiveFragment$k(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.api.live.model.LivePlatform p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "livePlatform");
        this.a.a3(p2);
        this.a.b2().p(p2);
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.q0(this.a);
        return;
    }
}
