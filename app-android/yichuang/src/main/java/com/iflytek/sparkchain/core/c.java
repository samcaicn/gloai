package com.iflytek.sparkchain.core;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public enum c implements Const {
    TEXT(0),
    AUDIO(1),
    IMAGE(2),
    VIDEO(3),
    PER(4),
    OTHER(-1);

    private final int a;

    c(int i) {
        this.a = i;
    }

    public static c a(int i) {
        c cVar = TEXT;
        if (i == cVar.a) {
            return cVar;
        }
        c cVar2 = AUDIO;
        if (i == cVar2.a) {
            return cVar2;
        }
        c cVar3 = IMAGE;
        if (i == cVar3.a) {
            return cVar3;
        }
        c cVar4 = VIDEO;
        if (i == cVar4.a) {
            return cVar4;
        }
        c cVar5 = PER;
        if (i == cVar5.a) {
            return cVar5;
        }
        c cVar6 = OTHER;
        if (i == cVar6.a) {
            return cVar6;
        }
        throw new IllegalArgumentException("type not supported");
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.a;
    }
}
