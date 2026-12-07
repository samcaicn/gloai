package com.yunke.home.ui.liveStream.quicklive.studio;
public abstract synthetic class StudioLiveFragment$a {
    public static final synthetic int[] a;
    public static final synthetic int[] b;

    static StudioLiveFragment$a()
    {
        int[] v0_5 = new int[com.yunke.api.live.model.LiveType.values().length];
        try {
            com.yunke.api.live.model.LiveType.LIVE_ACTION.ordinal()[int v2_5] = 1;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$a.a = v0_5;
        int[] v0_3 = new int[com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.values().length];
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.RATIO_9_16.ordinal()[int v2_1] = 1;
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.RATIO_16_9.ordinal()[int v1_1] = 2;
        try {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$CanvasRatio.RATIO_4_3.ordinal()[int v1_3] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$a.b = v0_3;
        return;
    }
}
