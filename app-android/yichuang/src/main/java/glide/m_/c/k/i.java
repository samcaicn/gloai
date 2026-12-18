package glide.m_.c.k;

import com.meicam.sdk.NvsMakeupEffectInfo;
import java.lang.reflect.Array;

/* compiled from: HybridBinarizer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class i extends g {
    public b e;

    public i(glide.m_.c.c cVar) {
        super(cVar);
    }

    public static int[][] h(byte[] bArr, int i, int i2, int i3, int i4) {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, i2, i);
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i5 << 3;
            int i7 = i4 - 8;
            if (i6 > i7) {
                i6 = i7;
            }
            for (int i8 = 0; i8 < i; i8++) {
                int i9 = i8 << 3;
                int i10 = i3 - 8;
                if (i9 > i10) {
                    i9 = i10;
                }
                int i11 = (i6 * i3) + i9;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
                while (i12 < 8) {
                    for (int i16 = 0; i16 < 8; i16++) {
                        int i17 = bArr[i11 + i16] & 255;
                        i13 += i17;
                        if (i17 < i15) {
                            i15 = i17;
                        }
                        if (i17 > i14) {
                            i14 = i17;
                        }
                    }
                    if (i14 - i15 <= 24) {
                        i12++;
                        i11 += i3;
                    }
                    while (true) {
                        i12++;
                        i11 += i3;
                        if (i12 < 8) {
                            for (int i18 = 0; i18 < 8; i18++) {
                                i13 += bArr[i11 + i18] & 255;
                            }
                        }
                    }
                    i12++;
                    i11 += i3;
                }
                int i19 = i13 >> 6;
                if (i14 - i15 <= 24) {
                    i19 = i15 / 2;
                    if (i5 > 0 && i8 > 0) {
                        int i20 = i5 - 1;
                        int i21 = i8 - 1;
                        int i22 = ((iArr[i20][i8] + (iArr[i5][i21] * 2)) + iArr[i20][i21]) / 4;
                        if (i15 < i22) {
                            i19 = i22;
                        }
                        iArr[i5][i8] = i19;
                    }
                }
                iArr[i5][i8] = i19;
            }
        }
        return iArr;
    }

    public static void i(byte[] bArr, int i, int i2, int i3, int i4, int[][] iArr, b bVar) {
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i5 << 3;
            int i7 = i4 - 8;
            if (i6 > i7) {
                i6 = i7;
            }
            for (int i8 = 0; i8 < i; i8++) {
                int i9 = i8 << 3;
                int i10 = i3 - 8;
                if (i9 <= i10) {
                    i10 = i9;
                }
                int j = j(i8, 2, i - 3);
                int j2 = j(i5, 2, i2 - 3);
                int i11 = 0;
                for (int i12 = -2; i12 <= 2; i12++) {
                    int[] iArr2 = iArr[j2 + i12];
                    i11 += iArr2[j - 2] + iArr2[j - 1] + iArr2[j] + iArr2[j + 1] + iArr2[j + 2];
                }
                k(bArr, i10, i6, i11 / 25, i3, bVar);
            }
        }
    }

    public static int j(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    public static void k(byte[] bArr, int i, int i2, int i3, int i4, b bVar) {
        int i5 = (i2 * i4) + i;
        int i6 = 0;
        while (i6 < 8) {
            for (int i7 = 0; i7 < 8; i7++) {
                if ((bArr[i5 + i7] & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL) <= i3) {
                    bVar.m(i + i7, i2 + i6);
                }
            }
            i6++;
            i5 += i4;
        }
    }

    @Override // glide.m_.c.k.g, glide.m_.c.a
    public b a() {
        b bVar = this.e;
        if (bVar != null) {
            return bVar;
        }
        glide.m_.c.c d = d();
        int d2 = d.d();
        int a = d.a();
        if (d2 >= 40 && a >= 40) {
            byte[] b = d.b();
            int i = d2 >> 3;
            if ((d2 & 7) != 0) {
                i++;
            }
            int i2 = i;
            int i3 = a >> 3;
            if ((a & 7) != 0) {
                i3++;
            }
            int i4 = i3;
            int[][] h = h(b, i2, i4, d2, a);
            b bVar2 = new b(d2, a);
            i(b, i2, i4, d2, a, h, bVar2);
            this.e = bVar2;
        } else {
            this.e = super.a();
        }
        return this.e;
    }
}
