package f.m.c.p;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import java.util.Arrays;
import java.util.Map;

/* compiled from: CodaBarReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class a extends k {
    public static final char[] d = "0123456789-$:/.+ABCD".toCharArray();
    public static final int[] e = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* renamed from: f, reason: collision with root package name */
    public static final char[] f330f = {'A', 'B', 'C', 'D'};
    public final StringBuilder a = new StringBuilder(20);
    public int[] b = new int[80];
    public int c = 0;

    public static boolean g(char[] cArr, char c) {
        if (cArr != null) {
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // f.m.c.p.k
    public f.m.c.f b(int i, f.m.c.k.a aVar, Map<DecodeHintType, ?> map) {
        Arrays.fill(this.b, 0);
        j(aVar);
        int i2 = i();
        this.a.setLength(0);
        int i3 = i2;
        do {
            int k = k(i3);
            if (k != -1) {
                this.a.append((char) k);
                i3 += 8;
                if (this.a.length() > 1 && g(f330f, d[k])) {
                    break;
                }
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        } while (i3 < this.c);
        int i4 = i3 - 1;
        int i5 = this.b[i4];
        int i6 = 0;
        for (int i7 = -8; i7 < -1; i7++) {
            i6 += this.b[i3 + i7];
        }
        if (i3 < this.c && i5 < i6 / 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        l(i2);
        for (int i8 = 0; i8 < this.a.length(); i8++) {
            StringBuilder sb = this.a;
            sb.setCharAt(i8, d[sb.charAt(i8)]);
        }
        char charAt = this.a.charAt(0);
        char[] cArr = f330f;
        if (g(cArr, charAt)) {
            StringBuilder sb2 = this.a;
            if (g(cArr, sb2.charAt(sb2.length() - 1))) {
                if (this.a.length() > 3) {
                    if (map == null || !map.containsKey(DecodeHintType.RETURN_CODABAR_START_END)) {
                        StringBuilder sb3 = this.a;
                        sb3.deleteCharAt(sb3.length() - 1);
                        this.a.deleteCharAt(0);
                    }
                    int i9 = 0;
                    for (int i10 = 0; i10 < i2; i10++) {
                        i9 += this.b[i10];
                    }
                    float f2 = i9;
                    while (i2 < i4) {
                        i9 += this.b[i2];
                        i2++;
                    }
                    float f3 = i;
                    return new f.m.c.f(this.a.toString(), null, new f.m.c.g[]{new f.m.c.g(f2, f3), new f.m.c.g(i9, f3)}, BarcodeFormat.CODABAR);
                }
                throw NotFoundException.getNotFoundInstance();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final void h(int i) {
        int[] iArr = this.b;
        int i2 = this.c;
        iArr[i2] = i;
        int i3 = i2 + 1;
        this.c = i3;
        if (i3 >= iArr.length) {
            int[] iArr2 = new int[i3 << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            this.b = iArr2;
        }
    }

    public final int i() {
        for (int i = 1; i < this.c; i += 2) {
            int k = k(i);
            if (k != -1 && g(f330f, d[k])) {
                int i2 = 0;
                for (int i3 = i; i3 < i + 7; i3++) {
                    i2 += this.b[i3];
                }
                if (i == 1 || this.b[i - 1] >= i2 / 2) {
                    return i;
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final void j(f.m.c.k.a aVar) {
        int i = 0;
        this.c = 0;
        int k = aVar.k(0);
        int l = aVar.l();
        if (k < l) {
            boolean z = true;
            while (k < l) {
                if (aVar.h(k) ^ z) {
                    i++;
                } else {
                    h(i);
                    z = !z;
                    i = 1;
                }
                k++;
            }
            h(i);
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final int k(int i) {
        int i2 = i + 7;
        if (i2 >= this.c) {
            return -1;
        }
        int[] iArr = this.b;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        int i5 = Integer.MAX_VALUE;
        int i6 = 0;
        for (int i7 = i; i7 < i2; i7 += 2) {
            int i8 = iArr[i7];
            if (i8 < i5) {
                i5 = i8;
            }
            if (i8 > i6) {
                i6 = i8;
            }
        }
        int i9 = (i5 + i6) / 2;
        int i10 = 0;
        for (int i11 = i + 1; i11 < i2; i11 += 2) {
            int i12 = iArr[i11];
            if (i12 < i3) {
                i3 = i12;
            }
            if (i12 > i10) {
                i10 = i12;
            }
        }
        int i13 = (i3 + i10) / 2;
        int i14 = 128;
        int i15 = 0;
        for (int i16 = 0; i16 < 7; i16++) {
            i14 >>= 1;
            if (iArr[i + i16] > ((i16 & 1) == 0 ? i9 : i13)) {
                i15 |= i14;
            }
        }
        while (true) {
            int[] iArr2 = e;
            if (i4 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i4] == i15) {
                return i4;
            }
            i4++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ae, code lost:
    
        throw com.google.zxing.NotFoundException.getNotFoundInstance();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(int r15) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.m.c.p.a.l(int):void");
    }
}
