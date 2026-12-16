package com.iflytek.sparkchain.core.asr;

import com.iflytek.sparkchain.core.Const;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public enum RegionType implements Const {
    EU_TYPE(2);

    private final int value;

    RegionType(int i) {
        this.value = i;
    }

    public static RegionType valueOf(int i) {
        if (i == 2) {
            return EU_TYPE;
        }
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.value;
    }
}
