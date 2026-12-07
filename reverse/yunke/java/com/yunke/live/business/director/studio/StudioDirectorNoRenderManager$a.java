package com.yunke.live.business.director.studio;
public abstract synthetic class StudioDirectorNoRenderManager$a {
    public static final synthetic int[] a;

    static StudioDirectorNoRenderManager$a()
    {
        int[] v0_2 = new int[com.yunke.api.studio.model.ComponentType.values().length];
        com.yunke.api.studio.model.ComponentType.VIDEO.ordinal()[int v1_12] = 1;
        com.yunke.api.studio.model.ComponentType.DIGITAL_PERSON.ordinal()[int v1_0] = 2;
        com.yunke.api.studio.model.ComponentType.BG_MUSIC.ordinal()[int v1_2] = 3;
        com.yunke.api.studio.model.ComponentType.AUDIO.ordinal()[int v1_4] = 4;
        com.yunke.api.studio.model.ComponentType.SCRIPT.ordinal()[int v1_6] = 5;
        com.yunke.api.studio.model.ComponentType.CAMERA.ordinal()[int v1_8] = 6;
        try {
            com.yunke.api.studio.model.ComponentType.IMAGE.ordinal()[int v1_10] = 7;
        } catch (NoSuchFieldError) {
        }
        com.yunke.live.business.director.studio.StudioDirectorNoRenderManager$a.a = v0_2;
        return;
    }
}
