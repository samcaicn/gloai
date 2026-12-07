package com.yunke.home.ui.pasterbank.add.local.layer;
public abstract synthetic class PasterViewModel$savePasterConfig$1$a {
    public static final synthetic int[] a;

    static PasterViewModel$savePasterConfig$1$a()
    {
        int[] v0_2 = new int[com.yunke.api.live.model.RatioType.values().length];
        com.yunke.api.live.model.RatioType.RATIO_SOURCE.ordinal()[int v1_4] = 1;
        com.yunke.api.live.model.RatioType.RATIO_16_9.ordinal()[int v1_0] = 2;
        try {
            com.yunke.api.live.model.RatioType.RATIO_4_3.ordinal()[int v1_2] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel$savePasterConfig$1$a.a = v0_2;
        return;
    }
}
