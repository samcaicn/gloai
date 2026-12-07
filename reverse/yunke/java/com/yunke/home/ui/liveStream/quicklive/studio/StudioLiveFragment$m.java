package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLiveFragment$m implements com.yunke.home.ui.dialog.ChooseShopeePlatformDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;
    public final synthetic com.yunke.home.ui.dialog.ChooseRoomPlatformDialog b;

    public StudioLiveFragment$m(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, com.yunke.home.ui.dialog.ChooseRoomPlatformDialog p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.home.model.vo.PlatformVersionVo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "livePlatform");
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.f0(this.a).l0(p2);
        this.b.setData(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.f0(this.a).v());
        return;
    }
}
