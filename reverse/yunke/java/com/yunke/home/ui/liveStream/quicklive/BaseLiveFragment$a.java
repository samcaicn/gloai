package com.yunke.home.ui.liveStream.quicklive;
public abstract synthetic class BaseLiveFragment$a {
    public static final synthetic int[] a;

    static BaseLiveFragment$a()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.LivePlatform.values().length];
        com.yunke.api.live.model.LivePlatform.KS.ordinal()[int v1_12] = 1;
        com.yunke.api.live.model.LivePlatform.DY.ordinal()[int v1_0] = 2;
        com.yunke.api.live.model.LivePlatform.MT.ordinal()[int v1_2] = 3;
        com.yunke.api.live.model.LivePlatform.XHS.ordinal()[int v1_4] = 4;
        com.yunke.api.live.model.LivePlatform.TB.ordinal()[int v1_6] = 5;
        com.yunke.api.live.model.LivePlatform.TIKTOK.ordinal()[int v1_8] = 6;
        try {
            com.yunke.api.live.model.LivePlatform.CUSTOM.ordinal()[int v1_10] = 7;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$a.a = v0_2;
        return;
    }
}
