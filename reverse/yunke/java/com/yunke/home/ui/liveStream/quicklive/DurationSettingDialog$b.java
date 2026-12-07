package com.yunke.home.ui.liveStream.quicklive;
public abstract synthetic class DurationSettingDialog$b {
    public static final synthetic int[] a;

    static DurationSettingDialog$b()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.DurationUseType.values().length];
        com.yunke.api.live.model.DurationUseType.CUSTOM.ordinal()[int v1_6] = 1;
        com.yunke.api.live.model.DurationUseType.USE_BACK_VIDEO_DURATION.ordinal()[int v1_0] = 2;
        com.yunke.api.live.model.DurationUseType.USE_FRONT_VIDEO_DURATION.ordinal()[int v1_2] = 3;
        try {
            com.yunke.api.live.model.DurationUseType.USE_AUDIO_DURATION.ordinal()[int v1_4] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog$b.a = v0_2;
        return;
    }
}
