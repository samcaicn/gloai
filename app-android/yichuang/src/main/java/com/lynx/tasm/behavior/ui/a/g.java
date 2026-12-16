package com.lynx.tasm.behavior.ui.a;

/* compiled from: BackgroundPosition.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    private final int a;
    private final float b;

    public g(double d, int i) {
        this.b = (float) d;
        this.a = i;
    }

    public float a(float f) {
        if (this.a == 1) {
            return this.b * f;
        }
        return this.b;
    }
}
