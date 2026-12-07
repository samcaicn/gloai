package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLiveFragment$CanvasRatio$Companion {

    private StudioLiveFragment$CanvasRatio$Companion()
    {
        return;
    }

    public synthetic StudioLiveFragment$CanvasRatio$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio fromSize(int p1, int p2)
    {
        if (p2 < p1) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio v0_6 = (((float) p1) / ((float) p2));
            if (Math.abs((v0_6 - 1068149419)) >= Math.abs((v0_6 - 1071877689))) {
                return com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.RATIO_16_9;
            } else {
                return com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.RATIO_4_3;
            }
        } else {
            return com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.RATIO_9_16;
        }
    }
}
