package com.yunke.home.ui.liveStream.quicklive.studio.template;
public abstract synthetic class StudioTemplateHelper$a {
    public static final synthetic int[] a;

    static StudioTemplateHelper$a()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.LiveType.values().length];
        com.yunke.api.live.model.LiveType.LIVE_VIDEO.ordinal()[int v1_6] = 1;
        com.yunke.api.live.model.LiveType.LIVE_MIX.ordinal()[int v1_0] = 2;
        com.yunke.api.live.model.LiveType.LIVE_GREEN.ordinal()[int v1_2] = 3;
        try {
            com.yunke.api.live.model.LiveType.LIVE_ACTION.ordinal()[int v1_4] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.liveStream.quicklive.studio.template.StudioTemplateHelper$a.a = v0_2;
        return;
    }
}
