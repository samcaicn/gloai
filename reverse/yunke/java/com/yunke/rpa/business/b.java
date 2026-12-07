package com.yunke.rpa.business;
public abstract synthetic class b {
    public static final synthetic int[] a;

    static b()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.LivePlatform.values().length];
        com.yunke.api.live.model.LivePlatform.TIKTOK.ordinal()[int v1_6] = 1;
        com.yunke.api.live.model.LivePlatform.TEST.ordinal()[int v1_0] = 2;
        com.yunke.api.live.model.LivePlatform.CUSTOM.ordinal()[int v1_2] = 3;
        try {
            com.yunke.api.live.model.LivePlatform.DY.ordinal()[int v1_4] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.business.b.a = v0_2;
        return;
    }
}
