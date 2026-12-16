package com.meishe.nveffectkit.shape;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public enum NveShapeTypeEnum {
    FACE_WIDTH,
    FACE_LENGTH,
    FACE_SIZE,
    FORE_HEAD,
    CHIN,
    EYE_SIZE,
    EYE_ANGLE,
    NOSE_WIDTH,
    NOSE_LENGTH,
    MOUTH_SIZE,
    MOUTH_CORNER;

    public static NveShapeTypeEnum fromName(String str) {
        if (str == null) {
            return FACE_WIDTH;
        }
        for (NveShapeTypeEnum nveShapeTypeEnum : values()) {
            if (str.equalsIgnoreCase(nveShapeTypeEnum.name())) {
                return nveShapeTypeEnum;
            }
        }
        return FACE_WIDTH;
    }
}
