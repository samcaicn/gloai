package com.yunke.api.live.model;
public final synthetic class LiveLayerConfigCreator$WhenMappings {
    public static final synthetic int[] $EnumSwitchMapping$0;
    public static final synthetic int[] $EnumSwitchMapping$1;

    static LiveLayerConfigCreator$WhenMappings()
    {
        int[] v0_5 = new int[com.yunke.api.live.model.RatioType.values().length];
        com.yunke.api.live.model.RatioType.RATIO_SOURCE.ordinal()[int v2_2] = 1;
        com.yunke.api.live.model.RatioType.RATIO_4_3.ordinal()[int v3_1] = 2;
        try {
            com.yunke.api.live.model.RatioType.RATIO_16_9.ordinal()[int v4_1] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.api.live.model.LiveLayerConfigCreator$WhenMappings.$EnumSwitchMapping$0 = v0_5;
        int[] v0_4 = new int[com.yunke.api.live.model.DataSizeType.values().length];
        com.yunke.api.live.model.DataSizeType.TYPE_640P.ordinal()[int v4_3] = 1;
        com.yunke.api.live.model.DataSizeType.TYPE_720P.ordinal()[int v1_1] = 2;
        com.yunke.api.live.model.DataSizeType.TYPE_1080P.ordinal()[int v1_3] = 3;
        try {
            com.yunke.api.live.model.DataSizeType.TYPE_FULL.ordinal()[int v1_5] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.api.live.model.LiveLayerConfigCreator$WhenMappings.$EnumSwitchMapping$1 = v0_4;
        return;
    }
}
