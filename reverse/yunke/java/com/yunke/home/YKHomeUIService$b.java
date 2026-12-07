package com.yunke.home;
public abstract synthetic class YKHomeUIService$b {
    public static final synthetic int[] a;

    static YKHomeUIService$b()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.LivePlatform.values().length];
        com.yunke.api.live.model.LivePlatform.SHOPEE.ordinal()[int v1_2] = 1;
        try {
            com.yunke.api.live.model.LivePlatform.TIKTOK.ordinal()[int v1_0] = 2;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.YKHomeUIService$b.a = v0_2;
        return;
    }
}
