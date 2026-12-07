package com.yunke.home.ui.liveStream.paster.chooseremote;
public abstract synthetic class ChooseRemotePasterLayerFragment$a {
    public static final synthetic int[] a;

    static ChooseRemotePasterLayerFragment$a()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.LiveType.values().length];
        com.yunke.api.live.model.LiveType.LIVE_GREEN.ordinal()[int v1_10] = 1;
        com.yunke.api.live.model.LiveType.LIVE_STUDIO.ordinal()[int v1_0] = 2;
        com.yunke.api.live.model.LiveType.LIVE_VIDEO.ordinal()[int v1_2] = 3;
        com.yunke.api.live.model.LiveType.LIVE_ACTION.ordinal()[int v1_4] = 4;
        com.yunke.api.live.model.LiveType.LIVE_DIGITAL.ordinal()[int v1_6] = 5;
        try {
            com.yunke.api.live.model.LiveType.LIVE_MIX.ordinal()[int v1_8] = 6;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$a.a = v0_2;
        return;
    }
}
