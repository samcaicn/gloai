package glide.m_.c.r.d;

import glide.m_.c.g;

/* compiled from: FinderPattern.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class d extends g {
    public final float c;
    public final int d;

    public d(float f2, float f3, float f4) {
        this(f2, f3, f4, 1);
    }

    public boolean f(float f2, float f3, float f4) {
        if (Math.abs(f3 - d()) > f2 || Math.abs(f4 - c()) > f2) {
            return false;
        }
        float abs = Math.abs(f2 - this.c);
        return abs <= 1.0f || abs <= this.c;
    }

    public d g(float f2, float f3, float f4) {
        int i = this.d;
        int i2 = i + 1;
        float c = (i * c()) + f3;
        float f5 = i2;
        return new d(c / f5, ((this.d * d()) + f2) / f5, ((this.d * this.c) + f4) / f5, i2);
    }

    public int h() {
        return this.d;
    }

    public float i() {
        return this.c;
    }

    public d(float f2, float f3, float f4, int i) {
        super(f2, f3);
        this.c = f4;
        this.d = i;
    }
}
