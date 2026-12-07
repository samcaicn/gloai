package com.yunke.base.utils;
public abstract synthetic class ComponentParser$a {
    public static final synthetic int[] a;
    public static final synthetic int[] b;

    static ComponentParser$a()
    {
        int[] v0_2 = new int[com.yunke.api.studio.model.ComponentType.values().length];
        com.yunke.api.studio.model.ComponentType.VIDEO.ordinal()[int v2_1] = 1;
        com.yunke.api.studio.model.ComponentType.CAMERA.ordinal()[int v3_1] = 2;
        com.yunke.api.studio.model.ComponentType.IMAGE.ordinal()[int v4_1] = 3;
        com.yunke.api.studio.model.ComponentType.BG_MUSIC.ordinal()[int v4_3] = 4;
        com.yunke.api.studio.model.ComponentType.AUDIO.ordinal()[int v4_5] = 5;
        com.yunke.api.studio.model.ComponentType.SCRIPT.ordinal()[int v4_7] = 6;
        try {
            com.yunke.api.studio.model.ComponentType.DIGITAL_PERSON.ordinal()[int v4_9] = 7;
        } catch (NoSuchFieldError) {
        }
        com.yunke.base.utils.ComponentParser$a.a = v0_2;
        int[] v0_5 = new int[com.yunke.api.rpa.model.MaterialType.values().length];
        com.yunke.api.rpa.model.MaterialType.BACK.ordinal()[int v4_11] = 1;
        com.yunke.api.rpa.model.MaterialType.FRONT.ordinal()[int v1_2] = 2;
        try {
            com.yunke.api.rpa.model.MaterialType.AUDIO.ordinal()[int v1_4] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.base.utils.ComponentParser$a.b = v0_5;
        return;
    }
}
