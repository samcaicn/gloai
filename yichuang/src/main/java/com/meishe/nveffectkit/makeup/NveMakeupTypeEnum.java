package com.meishe.nveffectkit.makeup;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public enum NveMakeupTypeEnum {
    Lip,
    Eyebrow,
    Eyeshadow,
    Eyelash,
    Eyeliner,
    Blusher,
    Shadow,
    Brighten,
    Eyeball,
    ComposeMakeup;

    public static NveMakeupTypeEnum fromName(String str) {
        if (str == null) {
            return null;
        }
        for (NveMakeupTypeEnum nveMakeupTypeEnum : values()) {
            if (str.equalsIgnoreCase(nveMakeupTypeEnum.name())) {
                return nveMakeupTypeEnum;
            }
        }
        return null;
    }
}
