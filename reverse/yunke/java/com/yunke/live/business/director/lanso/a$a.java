package com.yunke.live.business.director.lanso;
public abstract synthetic class a$a {
    public static final synthetic int[] a;
    public static final synthetic int[] b;
    public static final synthetic int[] c;
    public static final synthetic int[] d;

    static a$a()
    {
        int[] v0_5 = new int[com.yunke.api.live.model.FrameDataFormatType.values().length];
        com.yunke.api.live.model.FrameDataFormatType.RGBA.ordinal()[int v2_1] = 1;
        com.yunke.api.live.model.FrameDataFormatType.NV21.ordinal()[int v3_1] = 2;
        com.yunke.api.live.model.FrameDataFormatType.NV12.ordinal()[int v4_1] = 3;
        try {
            com.yunke.api.live.model.FrameDataFormatType.YUV420P.ordinal()[int v5_1] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.live.business.director.lanso.a$a.a = v0_5;
        int[] v0_4 = new int[com.yunke.api.live.model.DataSizeType.values().length];
        com.yunke.api.live.model.DataSizeType.TYPE_640P.ordinal()[int v5_3] = 1;
        com.yunke.api.live.model.DataSizeType.TYPE_720P.ordinal()[int v5_5] = 2;
        com.yunke.api.live.model.DataSizeType.TYPE_1080P.ordinal()[int v5_7] = 3;
        try {
            com.yunke.api.live.model.DataSizeType.TYPE_FULL.ordinal()[int v5_9] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.live.business.director.lanso.a$a.b = v0_4;
        int[] v0_8 = new int[com.yunke.api.live.model.ScaleType.values().length];
        com.yunke.api.live.model.ScaleType.NONE.ordinal()[int v5_11] = 1;
        com.yunke.api.live.model.ScaleType.ORIGINAL.ordinal()[int v5_13] = 2;
        com.yunke.api.live.model.ScaleType.FILL_COMPOSITION.ordinal()[int v5_15] = 3;
        com.yunke.api.live.model.ScaleType.CROP_FILL_COMPOSITION.ordinal()[int v5_17] = 4;
        com.yunke.api.live.model.ScaleType.VIDEO_SCALE_TYPE.ordinal()[int v5_19] = 5;
        try {
            com.yunke.api.live.model.ScaleType.PIP_TYPE.ordinal()[int v5_21] = 6;
        } catch (NoSuchFieldError) {
        }
        com.yunke.live.business.director.lanso.a$a.c = v0_8;
        int[] v0_11 = new int[com.yunke.api.live.model.GreenMattingType.values().length];
        com.yunke.api.live.model.GreenMattingType.NONE.ordinal()[int v5_23] = 1;
        com.yunke.api.live.model.GreenMattingType.GREEN_MATTING.ordinal()[int v1_2] = 2;
        com.yunke.api.live.model.GreenMattingType.BLUE_MATTING.ordinal()[int v1_4] = 3;
        try {
            com.yunke.api.live.model.GreenMattingType.RED_MATTING.ordinal()[int v1_6] = 4;
        } catch (NoSuchFieldError) {
        }
        com.yunke.live.business.director.lanso.a$a.d = v0_11;
        return;
    }
}
