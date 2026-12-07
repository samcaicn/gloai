package com.yunke.rpa.business.datareport;
public abstract synthetic class f {
    public static final synthetic int[] a;

    static f()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.LivePlatform.values().length];
        com.yunke.api.live.model.LivePlatform.TIKTOK.ordinal()[int v1_2] = 1;
        try {
            com.yunke.api.live.model.LivePlatform.DY.ordinal()[int v1_0] = 2;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.business.datareport.f.a = v0_2;
        return;
    }
}
