package com.iflytek.sparkchain.core;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public enum CodeType implements Const {
    CODEC_ENCODE(0),
    CODEC_DECODE(1);

    private final int a;

    CodeType(int i) {
        this.a = i;
    }

    public static CodeType valueOf(int i) {
        if (i == 0) {
            return CODEC_ENCODE;
        }
        if (i == 1) {
            return CODEC_DECODE;
        }
        return null;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.a;
    }
}
