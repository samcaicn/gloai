package com.meishe.nveffectkit.beauty;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public enum NveBeautyBlurTypeEnum {
    BuffingSkin,
    AdvancedBuffingSkin1,
    AdvancedBuffingSkin2,
    AdvancedBuffingSkin3,
    AdvancedBuffingSkin4;

    public static NveBeautyBlurTypeEnum fromName(String str) {
        if (str == null) {
            return null;
        }
        for (NveBeautyBlurTypeEnum nveBeautyBlurTypeEnum : values()) {
            if (str.equalsIgnoreCase(nveBeautyBlurTypeEnum.name())) {
                return nveBeautyBlurTypeEnum;
            }
        }
        return null;
    }
}
