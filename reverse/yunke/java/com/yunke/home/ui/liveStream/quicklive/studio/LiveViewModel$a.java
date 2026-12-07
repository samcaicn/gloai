package com.yunke.home.ui.liveStream.quicklive.studio;
public abstract synthetic class LiveViewModel$a {
    public static final synthetic int[] a;

    static LiveViewModel$a()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.LivePlatform.values().length];
        com.yunke.api.live.model.LivePlatform.SHOPEE.ordinal()[int v1_2] = 1;
        try {
            com.yunke.api.live.model.LivePlatform.TIKTOK.ordinal()[int v1_0] = 2;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$a.a = v0_2;
        return;
    }
}
