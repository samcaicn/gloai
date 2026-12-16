package f.m.c.k;

import com.meicam.sdk.NvsMakeupEffectInfo;

/* compiled from: BitSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class c {
    public final byte[] a;
    public int b;
    public int c;

    public c(byte[] bArr) {
        this.a = bArr;
    }

    public int a() {
        return ((this.a.length - this.b) * 8) - this.c;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.b;
    }

    public int d(int i) {
        if (i > 0 && i <= 32 && i <= a()) {
            int i2 = this.c;
            int i3 = 0;
            if (i2 > 0) {
                int i4 = 8 - i2;
                int i5 = i < i4 ? i : i4;
                int i6 = i4 - i5;
                int i7 = (NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL >> (8 - i5)) << i6;
                byte[] bArr = this.a;
                int i8 = this.b;
                int i9 = (i7 & bArr[i8]) >> i6;
                i -= i5;
                int i10 = i2 + i5;
                this.c = i10;
                if (i10 == 8) {
                    this.c = 0;
                    this.b = i8 + 1;
                }
                i3 = i9;
            }
            if (i <= 0) {
                return i3;
            }
            while (i >= 8) {
                int i11 = i3 << 8;
                byte[] bArr2 = this.a;
                int i12 = this.b;
                i3 = (bArr2[i12] & 255) | i11;
                this.b = i12 + 1;
                i -= 8;
            }
            if (i <= 0) {
                return i3;
            }
            int i13 = 8 - i;
            int i14 = (i3 << i) | ((((NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL >> i13) << i13) & this.a[this.b]) >> i13);
            this.c += i;
            return i14;
        }
        throw new IllegalArgumentException(String.valueOf(i));
    }
}
