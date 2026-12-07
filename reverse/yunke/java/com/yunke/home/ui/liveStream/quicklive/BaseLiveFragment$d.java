package com.yunke.home.ui.liveStream.quicklive;
public final class BaseLiveFragment$d implements com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment a;

    public BaseLiveFragment$d(com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p1)
    {
        if (p1 != null) {
            this.a.T().L0(com.yunke.api.live.model.RatioType.RATIO_4_3);
            return;
        } else {
            this.a.T().L0(com.yunke.api.live.model.RatioType.RATIO_SOURCE);
            return;
        }
    }
}
