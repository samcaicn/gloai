package com.yunke.rpa.business.interaction.dataengine;
public abstract synthetic class y {
    public static final synthetic int[] a;

    static y()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.LivePlatform.values().length];
        com.yunke.api.live.model.LivePlatform.DY.ordinal()[int v1_21] = 1;
        com.yunke.api.live.model.LivePlatform.TIKTOK.ordinal()[int v1_0] = 2;
        com.yunke.api.live.model.LivePlatform.KS.ordinal()[int v1_2] = 3;
        com.yunke.api.live.model.LivePlatform.WX_VIDEO.ordinal()[int v1_4] = 4;
        com.yunke.api.live.model.LivePlatform.PDD.ordinal()[int v1_6] = 5;
        com.yunke.api.live.model.LivePlatform.TB.ordinal()[int v1_8] = 6;
        com.yunke.api.live.model.LivePlatform.MT.ordinal()[int v1_10] = 7;
        com.yunke.api.live.model.LivePlatform.XHS.ordinal()[int v1_13] = 8;
        com.yunke.api.live.model.LivePlatform.SHOPEE.ordinal()[int v1_15] = 9;
        com.yunke.api.live.model.LivePlatform.LAZADA.ordinal()[int v1_17] = 10;
        com.yunke.api.live.model.LivePlatform.FACEBOOK.ordinal()[int v1_19] = 11;
        try {
            com.yunke.api.live.model.LivePlatform.CUSTOM.ordinal()[int v1_22] = 12;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.business.interaction.dataengine.y.a = v0_2;
        return;
    }
}
