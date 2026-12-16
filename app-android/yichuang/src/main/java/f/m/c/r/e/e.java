package f.m.c.r.e;

import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import f.m.c.r.c.g;

/* compiled from: MatrixUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class e {
    public static final int[][] a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    public static final int[][] b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    public static final int[][] c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};
    public static final int[][] d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    public static void a(f.m.c.k.a aVar, ErrorCorrectionLevel errorCorrectionLevel, g gVar, int i, b bVar) {
        c(bVar);
        d(gVar, bVar);
        l(errorCorrectionLevel, i, bVar);
        s(gVar, bVar);
        f(aVar, i, bVar);
    }

    public static int b(int i, int i2) {
        if (i2 != 0) {
            int n = n(i2);
            int i3 = i << (n - 1);
            while (n(i3) >= n) {
                i3 ^= i2 << (n(i3) - n);
            }
            return i3;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    public static void c(b bVar) {
        bVar.a((byte) -1);
    }

    public static void d(g gVar, b bVar) {
        j(bVar);
        e(bVar);
        r(gVar, bVar);
        k(bVar);
    }

    public static void e(b bVar) {
        if (bVar.b(8, bVar.d() - 8) != 0) {
            bVar.f(8, bVar.d() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    public static void f(f.m.c.k.a aVar, int i, b bVar) {
        boolean z;
        int e = bVar.e() - 1;
        int d2 = bVar.d() - 1;
        int i2 = 0;
        int i3 = -1;
        while (e > 0) {
            if (e == 6) {
                e--;
            }
            while (d2 >= 0 && d2 < bVar.d()) {
                for (int i4 = 0; i4 < 2; i4++) {
                    int i5 = e - i4;
                    if (o(bVar.b(i5, d2))) {
                        if (i2 < aVar.l()) {
                            z = aVar.h(i2);
                            i2++;
                        } else {
                            z = false;
                        }
                        if (i != -1 && d.f(i, i5, d2)) {
                            z = !z;
                        }
                        bVar.g(i5, d2, z);
                    }
                }
                d2 += i3;
            }
            i3 = -i3;
            d2 += i3;
            e -= 2;
        }
        if (i2 == aVar.l()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i2 + '/' + aVar.l());
    }

    public static void g(int i, int i2, b bVar) {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (o(bVar.b(i4, i2))) {
                bVar.f(i4, i2, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    public static void h(int i, int i2, b bVar) {
        for (int i3 = 0; i3 < 5; i3++) {
            for (int i4 = 0; i4 < 5; i4++) {
                bVar.f(i + i4, i2 + i3, b[i3][i4]);
            }
        }
    }

    public static void i(int i, int i2, b bVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            for (int i4 = 0; i4 < 7; i4++) {
                bVar.f(i + i4, i2 + i3, a[i3][i4]);
            }
        }
    }

    public static void j(b bVar) {
        int length = a[0].length;
        i(0, 0, bVar);
        i(bVar.e() - length, 0, bVar);
        i(0, bVar.e() - length, bVar);
        g(0, 7, bVar);
        g(bVar.e() - 8, 7, bVar);
        g(0, bVar.e() - 8, bVar);
        m(7, 0, bVar);
        m((bVar.d() - 7) - 1, 0, bVar);
        m(7, bVar.d() - 7, bVar);
    }

    public static void k(b bVar) {
        int i = 8;
        while (i < bVar.e() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (o(bVar.b(i, 6))) {
                bVar.f(i, 6, i3);
            }
            if (o(bVar.b(6, i))) {
                bVar.f(6, i, i3);
            }
            i = i2;
        }
    }

    public static void l(ErrorCorrectionLevel errorCorrectionLevel, int i, b bVar) {
        f.m.c.k.a aVar = new f.m.c.k.a();
        p(errorCorrectionLevel, i, aVar);
        for (int i2 = 0; i2 < aVar.l(); i2++) {
            boolean h = aVar.h((aVar.l() - 1) - i2);
            int[][] iArr = d;
            bVar.g(iArr[i2][0], iArr[i2][1], h);
            if (i2 < 8) {
                bVar.g((bVar.e() - i2) - 1, 8, h);
            } else {
                bVar.g(8, (bVar.d() - 7) + (i2 - 8), h);
            }
        }
    }

    public static void m(int i, int i2, b bVar) {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (o(bVar.b(i, i4))) {
                bVar.f(i, i4, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    public static int n(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    public static boolean o(int i) {
        return i == -1;
    }

    public static void p(ErrorCorrectionLevel errorCorrectionLevel, int i, f.m.c.k.a aVar) {
        if (f.b(i)) {
            int bits = (errorCorrectionLevel.getBits() << 3) | i;
            aVar.d(bits, 5);
            aVar.d(b(bits, 1335), 10);
            f.m.c.k.a aVar2 = new f.m.c.k.a();
            aVar2.d(21522, 15);
            aVar.t(aVar2);
            if (aVar.l() == 15) {
                return;
            }
            throw new WriterException("should not happen but we got: " + aVar.l());
        }
        throw new WriterException("Invalid mask pattern");
    }

    public static void q(g gVar, f.m.c.k.a aVar) {
        aVar.d(gVar.j(), 6);
        aVar.d(b(gVar.j(), 7973), 12);
        if (aVar.l() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + aVar.l());
    }

    public static void r(g gVar, b bVar) {
        if (gVar.j() < 2) {
            return;
        }
        int j = gVar.j() - 1;
        int[][] iArr = c;
        int[] iArr2 = iArr[j];
        int length = iArr[j].length;
        for (int i = 0; i < length; i++) {
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = iArr2[i];
                int i4 = iArr2[i2];
                if (i4 != -1 && i3 != -1 && o(bVar.b(i4, i3))) {
                    h(i4 - 2, i3 - 2, bVar);
                }
            }
        }
    }

    public static void s(g gVar, b bVar) {
        if (gVar.j() < 7) {
            return;
        }
        f.m.c.k.a aVar = new f.m.c.k.a();
        q(gVar, aVar);
        int i = 17;
        for (int i2 = 0; i2 < 6; i2++) {
            for (int i3 = 0; i3 < 3; i3++) {
                boolean h = aVar.h(i);
                i--;
                bVar.g(i2, (bVar.d() - 11) + i3, h);
                bVar.g((bVar.d() - 11) + i3, i2, h);
            }
        }
    }
}
