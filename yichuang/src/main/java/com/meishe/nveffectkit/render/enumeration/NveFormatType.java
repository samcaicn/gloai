package com.meishe.nveffectkit.render.enumeration;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public enum NveFormatType {
    VIDEO_FRAME_PIXEL_FROMAT_NV21(0),
    VIDEO_FRAME_PIXEL_FROMAT_YUV420(1),
    VIDEO_FRAME_PIXEL_FROMAT_RGBA(2),
    VIDEO_FRAME_PIXEL_FROMAT_NV12(4),
    VIDEO_FRAME_PIXEL_FROMAT_GRAY8(5);

    private int type;

    NveFormatType(int i2) {
        this.type = i2;
    }

    public int getType() {
        return this.type;
    }
}
