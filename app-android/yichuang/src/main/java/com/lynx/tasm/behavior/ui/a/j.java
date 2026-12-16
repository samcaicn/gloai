package com.lynx.tasm.behavior.ui.a;

/* compiled from: BackgroundSize.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j {
    private final int a;
    private final float b;

    public boolean a() {
        return this.b == -33.0f;
    }

    public boolean b() {
        return this.b == -34.0f;
    }

    public boolean c() {
        return this.b == -32.0f;
    }

    public j(double d, int i) {
        this.b = (float) d;
        this.a = i;
    }

    public float a(float f, float f2) {
        if (this.a == 1) {
            return this.b * f;
        }
        return c() ? f2 : this.b;
    }
}
