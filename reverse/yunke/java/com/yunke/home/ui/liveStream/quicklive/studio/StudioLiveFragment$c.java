package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLiveFragment$c implements com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;

    public StudioLiveFragment$c(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p3)
    {
        if (this.a.V1() != com.yunke.api.live.model.LivePlatform.CUSTOM) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.w0(this.a, p3, 0);
            return;
        } else {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.c1(this.a, p3);
            return;
        }
    }
}
