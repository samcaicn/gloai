package com.luxin.yichuang.recy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public enum Align {
    LEFT(1),
    RIGHT(-1),
    TOP(1),
    BOTTOM(-1);

    public int layoutDirection;

    Align(int i) {
        this.layoutDirection = i;
    }
}
