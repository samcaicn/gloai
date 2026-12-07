package com.yunke.home.ui.liveStream.quicklive.studio;
public abstract synthetic class StudioLayerUIHelper$a {
    public static final synthetic int[] a;

    static StudioLayerUIHelper$a()
    {
        int[] v0_2 = new int[com.yunke.api.studio.model.ComponentType.values().length];
        com.yunke.api.studio.model.ComponentType.CAMERA.ordinal()[int v1_8] = 1;
        com.yunke.api.studio.model.ComponentType.VIDEO.ordinal()[int v1_0] = 2;
        com.yunke.api.studio.model.ComponentType.IMAGE.ordinal()[int v1_2] = 3;
        com.yunke.api.studio.model.ComponentType.DIGITAL_PERSON.ordinal()[int v1_4] = 4;
        try {
            com.yunke.api.studio.model.ComponentType.AUDIO.ordinal()[int v1_6] = 5;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$a.a = v0_2;
        return;
    }
}
