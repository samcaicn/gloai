package com.yunke.home.ui.liveStream;
public abstract synthetic class QuickLiveViewModel$a {
    public static final synthetic int[] a;
    public static final synthetic int[] b;
    public static final synthetic int[] c;

    static QuickLiveViewModel$a()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.LiveType.values().length];
        com.yunke.api.live.model.LiveType.LIVE_STUDIO.ordinal()[int v2_1] = 1;
        com.yunke.api.live.model.LiveType.LIVE_VIDEO.ordinal()[int v3_1] = 2;
        com.yunke.api.live.model.LiveType.LIVE_ACTION.ordinal()[int v4_1] = 3;
        com.yunke.api.live.model.LiveType.LIVE_DIGITAL.ordinal()[int v5_1] = 4;
        com.yunke.api.live.model.LiveType.LIVE_MIX.ordinal()[int v5_3] = 5;
        try {
            com.yunke.api.live.model.LiveType.LIVE_GREEN.ordinal()[int v5_5] = 6;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.liveStream.QuickLiveViewModel$a.a = v0_2;
        int[] v0_5 = new int[com.yunke.api.live.model.DurationUseType.values().length];
        com.yunke.api.live.model.DurationUseType.USE_AUDIO_DURATION.ordinal()[int v5_7] = 1;
        com.yunke.api.live.model.DurationUseType.CUSTOM.ordinal()[int v5_9] = 2;
        com.yunke.api.live.model.DurationUseType.USE_BACK_VIDEO_DURATION.ordinal()[int v5_11] = 3;
        try {
            com.yunke.api.live.model.DurationUseType.USE_FRONT_VIDEO_DURATION.ordinal()[int v3_4] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.liveStream.QuickLiveViewModel$a.b = v0_5;
        int[] v0_8 = new int[com.yunke.api.live.model.LivePlatform.values().length];
        com.yunke.api.live.model.LivePlatform.SHOPEE.ordinal()[int v3_6] = 1;
        try {
            com.yunke.api.live.model.LivePlatform.TIKTOK.ordinal()[int v1_2] = 2;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.liveStream.QuickLiveViewModel$a.c = v0_8;
        return;
    }
}
