package com.yunke.live.business.hook.image;
public abstract synthetic class c$a {
    public static final synthetic int[] a;

    static c$a()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.LivePlatform.values().length];
        com.yunke.api.live.model.LivePlatform.CUSTOM.ordinal()[int v1_2] = 1;
        try {
            com.yunke.api.live.model.LivePlatform.KS.ordinal()[int v1_0] = 2;
        } catch (NoSuchFieldError) {
        }
        com.yunke.live.business.hook.image.c$a.a = v0_2;
        return;
    }
}
