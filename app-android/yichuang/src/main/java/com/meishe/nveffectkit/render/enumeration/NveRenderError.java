package com.meishe.nveffectkit.render.enumeration;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public enum NveRenderError {
    NO_ERROR(0),
    ERROR_UNKNOWN(-1),
    INVALID_TEXTURE(-2),
    INVALID_INPUT_PARAM(-10);

    private int code;

    NveRenderError(int i2) {
        this.code = i2;
    }

    public int getCode() {
        return this.code;
    }
}
