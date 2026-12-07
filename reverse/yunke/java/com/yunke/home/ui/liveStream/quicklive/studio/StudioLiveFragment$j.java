package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLiveFragment$j implements com.yunke.home.ui.dialog.ChooseSinglePlatformDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;
    public final synthetic int b;

    public StudioLiveFragment$j(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.api.live.model.LivePlatform p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "selectedPlatform");
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.w0(this.a, this.b, p2);
        return;
    }
}
