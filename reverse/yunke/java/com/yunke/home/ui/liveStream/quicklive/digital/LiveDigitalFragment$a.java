package com.yunke.home.ui.liveStream.quicklive.digital;
public abstract synthetic class LiveDigitalFragment$a {
    public static final synthetic int[] a;

    static LiveDigitalFragment$a()
    {
        int[] v0_2 = new int[com.LanSongSDK.box.LSOGreenMattingType.values().length];
        com.LanSongSDK.box.LSOGreenMattingType.NONE.ordinal()[int v1_6] = 1;
        com.LanSongSDK.box.LSOGreenMattingType.GREEN_MATTING.ordinal()[int v1_0] = 2;
        com.LanSongSDK.box.LSOGreenMattingType.BLUE_MATTING.ordinal()[int v1_2] = 3;
        try {
            com.LanSongSDK.box.LSOGreenMattingType.RED_MATTING.ordinal()[int v1_4] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$a.a = v0_2;
        return;
    }
}
