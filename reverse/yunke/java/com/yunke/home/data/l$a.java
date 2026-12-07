package com.yunke.home.data;
public abstract synthetic class l$a {
    public static final synthetic int[] a;
    public static final synthetic int[] b;
    public static final synthetic int[] c;
    public static final synthetic int[] d;
    public static final synthetic int[] e;

    static l$a()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.LiveType.values().length];
        com.yunke.api.live.model.LiveType.LIVE_ACTION.ordinal()[int v2_1] = 1;
        com.yunke.api.live.model.LiveType.LIVE_STUDIO.ordinal()[int v3_1] = 2;
        com.yunke.api.live.model.LiveType.LIVE_VIDEO.ordinal()[int v4_1] = 3;
        com.yunke.api.live.model.LiveType.LIVE_GREEN.ordinal()[int v5_1] = 4;
        com.yunke.api.live.model.LiveType.LIVE_DIGITAL.ordinal()[int v5_3] = 5;
        try {
            com.yunke.api.live.model.LiveType.LIVE_MIX.ordinal()[int v5_5] = 6;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.data.l$a.a = v0_2;
        int[] v0_5 = new int[com.yunke.api.live.model.DurationUseType.values().length];
        com.yunke.api.live.model.DurationUseType.USE_FRONT_VIDEO_DURATION.ordinal()[int v5_7] = 1;
        com.yunke.api.live.model.DurationUseType.USE_BACK_VIDEO_DURATION.ordinal()[int v5_9] = 2;
        com.yunke.api.live.model.DurationUseType.USE_AUDIO_DURATION.ordinal()[int v5_11] = 3;
        try {
            com.yunke.api.live.model.DurationUseType.CUSTOM.ordinal()[int v5_13] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.data.l$a.b = v0_5;
        int[] v0_8 = new int[com.yunke.api.rpa.model.MaterialType.values().length];
        com.yunke.api.rpa.model.MaterialType.AUDIO.ordinal()[int v4_4] = 1;
        com.yunke.api.rpa.model.MaterialType.FRONT.ordinal()[int v4_6] = 2;
        try {
            com.yunke.api.rpa.model.MaterialType.BACK.ordinal()[int v4_8] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.data.l$a.c = v0_8;
        int[] v0_11 = new int[com.yunke.api.live.model.AudioSourceType.values().length];
        com.yunke.api.live.model.AudioSourceType.BACK.ordinal()[int v4_10] = 1;
        com.yunke.api.live.model.AudioSourceType.FRONT.ordinal()[int v4_12] = 2;
        try {
            com.yunke.api.live.model.AudioSourceType.CUSTOM.ordinal()[int v4_14] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.data.l$a.d = v0_11;
        int[] v0_14 = new int[com.yunke.api.live.model.RatioType.values().length];
        com.yunke.api.live.model.RatioType.RATIO_SOURCE.ordinal()[int v4_16] = 1;
        com.yunke.api.live.model.RatioType.RATIO_16_9.ordinal()[int v1_0] = 2;
        try {
            com.yunke.api.live.model.RatioType.RATIO_4_3.ordinal()[int v1_2] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.data.l$a.e = v0_14;
        return;
    }
}
