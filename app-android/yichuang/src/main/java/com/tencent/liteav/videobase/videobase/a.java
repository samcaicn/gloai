package com.tencent.liteav.videobase.videobase;

import com.tencent.liteav.videobase.utils.Rotation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class a {
    public final int a;
    public final int b;
    public final Rotation c;
    public final boolean d;

    public a(int i, int i2) {
        this(i, i2, Rotation.NORMAL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return aVar.a == this.a && aVar.b == this.b && aVar.c == this.c && aVar.d == this.d;
    }

    public final int hashCode() {
        return (((this.a * 32713) + this.b) << 4) + (this.c.ordinal() << 1) + (this.d ? 1 : 0);
    }

    public a(int i, int i2, Rotation rotation) {
        this.a = i;
        this.b = i2;
        this.c = rotation;
        this.d = false;
    }
}
