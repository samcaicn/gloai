package glide.m_.c.k;

import com.google.zxing.NotFoundException;

/* compiled from: GlobalHistogramBinarizer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class g extends glide.m_.c.a {
    public static final byte[] d = new byte[0];
    public byte[] b;
    public final int[] c;

    public g(glide.m_.c.c cVar) {
        super(cVar);
        this.b = d;
        this.c = new int[32];
    }

    public static int f(int[] iArr) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (iArr[i4] > i) {
                i = iArr[i4];
                i3 = i4;
            }
            if (iArr[i4] > i2) {
                i2 = iArr[i4];
            }
        }
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 - i3;
            int i9 = iArr[i7] * i8 * i8;
            if (i9 > i6) {
                i5 = i7;
                i6 = i9;
            }
        }
        if (i3 <= i5) {
            int i10 = i3;
            i3 = i5;
            i5 = i10;
        }
        if (i3 - i5 <= length / 16) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i11 = i3 - 1;
        int i12 = i11;
        int i13 = -1;
        while (i11 > i5) {
            int i14 = i11 - i5;
            int i15 = i14 * i14 * (i3 - i11) * (i2 - iArr[i11]);
            if (i15 > i13) {
                i12 = i11;
                i13 = i15;
            }
            i11--;
        }
        return i12 << 3;
    }

    @Override // glide.m_.c.a
    public b a() {
        glide.m_.c.c d2 = d();
        int d3 = d2.d();
        int a = d2.a();
        b bVar = new b(d3, a);
        g(d3);
        int[] iArr = this.c;
        for (int i = 1; i < 5; i++) {
            byte[] c = d2.c((a * i) / 5, this.b);
            int i2 = (d3 << 2) / 5;
            for (int i3 = d3 / 5; i3 < i2; i3++) {
                int i4 = (c[i3] & 255) >> 3;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int f2 = f(iArr);
        byte[] b = d2.b();
        for (int i5 = 0; i5 < a; i5++) {
            int i6 = i5 * d3;
            for (int i7 = 0; i7 < d3; i7++) {
                if ((b[i6 + i7] & 255) < f2) {
                    bVar.m(i7, i5);
                }
            }
        }
        return bVar;
    }

    @Override // glide.m_.c.a
    public a b(int i, a aVar) {
        glide.m_.c.c d2 = d();
        int d3 = d2.d();
        if (aVar != null && aVar.l() >= d3) {
            aVar.e();
        } else {
            aVar = new a(d3);
        }
        g(d3);
        byte[] c = d2.c(i, this.b);
        int[] iArr = this.c;
        for (int i2 = 0; i2 < d3; i2++) {
            int i3 = (c[i2] & 255) >> 3;
            iArr[i3] = iArr[i3] + 1;
        }
        int f2 = f(iArr);
        if (d3 < 3) {
            for (int i4 = 0; i4 < d3; i4++) {
                if ((c[i4] & 255) < f2) {
                    aVar.q(i4);
                }
            }
        } else {
            int i5 = 1;
            int i6 = c[0] & 255;
            int i7 = c[1] & 255;
            while (i5 < d3 - 1) {
                int i8 = i5 + 1;
                int i9 = c[i8] & 255;
                if ((((i7 << 2) - i6) - i9) / 2 < f2) {
                    aVar.q(i5);
                }
                i6 = i7;
                i5 = i8;
                i7 = i9;
            }
        }
        return aVar;
    }

    public final void g(int i) {
        if (this.b.length < i) {
            this.b = new byte[i];
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.c[i2] = 0;
        }
    }
}
