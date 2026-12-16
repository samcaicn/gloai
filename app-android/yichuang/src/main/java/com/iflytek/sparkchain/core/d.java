package com.iflytek.sparkchain.core;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public enum d implements Const {
    TEXT_GENERATION(0),
    IMAGE_GENERATION(1),
    IMAGE_UNDERSTANDING(2);

    private final int a;

    d(int i) {
        this.a = i;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.a;
    }
}
