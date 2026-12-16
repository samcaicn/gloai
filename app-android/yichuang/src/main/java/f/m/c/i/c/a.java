package f.m.c.i.c;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import f.m.c.g;
import f.m.c.k.b;
import f.m.c.k.h;
import f.m.c.k.m.c;

/* compiled from: Detector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class a {
    public static final int[] g = {3808, 476, 2107, 1799};
    public final b a;
    public boolean b;
    public int c;
    public int d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f321f;

    /* compiled from: Detector.java */
    /* renamed from: f.m.c.i.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class C0165a {
        public final int a;
        public final int b;

        public C0165a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public int a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }

        public g c() {
            return new g(a(), b());
        }

        public String toString() {
            return "<" + this.a + ' ' + this.b + '>';
        }
    }

    public a(b bVar) {
        this.a = bVar;
    }

    public static float b(g gVar, g gVar2) {
        return f.m.c.k.l.a.a(gVar.c(), gVar.d(), gVar2.c(), gVar2.d());
    }

    public static float c(C0165a c0165a, C0165a c0165a2) {
        return f.m.c.k.l.a.b(c0165a.a(), c0165a.b(), c0165a2.a(), c0165a2.b());
    }

    public static g[] d(g[] gVarArr, float f2, float f3) {
        float f4 = f3 / (f2 * 2.0f);
        float c = gVarArr[0].c() - gVarArr[2].c();
        float d = gVarArr[0].d() - gVarArr[2].d();
        float c2 = (gVarArr[0].c() + gVarArr[2].c()) / 2.0f;
        float d2 = (gVarArr[0].d() + gVarArr[2].d()) / 2.0f;
        float f5 = c * f4;
        float f6 = d * f4;
        g gVar = new g(c2 + f5, d2 + f6);
        g gVar2 = new g(c2 - f5, d2 - f6);
        float c3 = gVarArr[1].c() - gVarArr[3].c();
        float d3 = gVarArr[1].d() - gVarArr[3].d();
        float c4 = (gVarArr[1].c() + gVarArr[3].c()) / 2.0f;
        float d4 = (gVarArr[1].d() + gVarArr[3].d()) / 2.0f;
        float f7 = c3 * f4;
        float f8 = f4 * d3;
        return new g[]{gVar, new g(c4 + f7, d4 + f8), gVar2, new g(c4 - f7, d4 - f8)};
    }

    public static int h(long j, boolean z) {
        int i;
        int i2;
        if (z) {
            i = 7;
            i2 = 2;
        } else {
            i = 10;
            i2 = 4;
        }
        int i3 = i - i2;
        int[] iArr = new int[i];
        for (int i4 = i - 1; i4 >= 0; i4--) {
            iArr[i4] = ((int) j) & 15;
            j >>= 4;
        }
        try {
            new c(f.m.c.k.m.a.k).a(iArr, i3);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 = (i5 << 4) + iArr[i6];
            }
            return i5;
        } catch (ReedSolomonException unused) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    public static int m(int[] iArr, int i) {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(g[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public f.m.c.i.a a(boolean z) {
        g[] f2 = f(k());
        if (z) {
            g gVar = f2[0];
            f2[0] = f2[2];
            f2[2] = gVar;
        }
        e(f2);
        b bVar = this.a;
        int i = this.f321f;
        return new f.m.c.i.a(q(bVar, f2[i % 4], f2[(i + 1) % 4], f2[(i + 2) % 4], f2[(i + 3) % 4]), l(f2), this.b, this.d, this.c);
    }

    public final void e(g[] gVarArr) {
        long j;
        long j2;
        if (o(gVarArr[0]) && o(gVarArr[1]) && o(gVarArr[2]) && o(gVarArr[3])) {
            int i = this.e * 2;
            int[] iArr = {r(gVarArr[0], gVarArr[1], i), r(gVarArr[1], gVarArr[2], i), r(gVarArr[2], gVarArr[3], i), r(gVarArr[3], gVarArr[0], i)};
            this.f321f = m(iArr, i);
            long j3 = 0;
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = iArr[(this.f321f + i2) % 4];
                if (this.b) {
                    j = j3 << 7;
                    j2 = (i3 >> 1) & 127;
                } else {
                    j = j3 << 10;
                    j2 = ((i3 >> 2) & 992) + ((i3 >> 1) & 31);
                }
                j3 = j + j2;
            }
            int h = h(j3, this.b);
            if (this.b) {
                this.c = (h >> 6) + 1;
                this.d = (h & 63) + 1;
                return;
            } else {
                this.c = (h >> 11) + 1;
                this.d = (h & 2047) + 1;
                return;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final g[] f(C0165a c0165a) {
        this.e = 1;
        C0165a c0165a2 = c0165a;
        C0165a c0165a3 = c0165a2;
        C0165a c0165a4 = c0165a3;
        C0165a c0165a5 = c0165a4;
        boolean z = true;
        while (this.e < 9) {
            C0165a j = j(c0165a2, z, 1, -1);
            C0165a j2 = j(c0165a3, z, 1, 1);
            C0165a j3 = j(c0165a4, z, -1, 1);
            C0165a j4 = j(c0165a5, z, -1, -1);
            if (this.e > 2) {
                double c = (c(j4, j) * this.e) / (c(c0165a5, c0165a2) * (this.e + 2));
                if (c < 0.75d || c > 1.25d || !p(j, j2, j3, j4)) {
                    break;
                }
            }
            z = !z;
            this.e++;
            c0165a5 = j4;
            c0165a2 = j;
            c0165a3 = j2;
            c0165a4 = j3;
        }
        int i = this.e;
        if (i != 5 && i != 7) {
            throw NotFoundException.getNotFoundInstance();
        }
        this.b = i == 5;
        g[] gVarArr = {new g(c0165a2.a() + 0.5f, c0165a2.b() - 0.5f), new g(c0165a3.a() + 0.5f, c0165a3.b() + 0.5f), new g(c0165a4.a() - 0.5f, c0165a4.b() + 0.5f), new g(c0165a5.a() - 0.5f, c0165a5.b() - 0.5f)};
        int i2 = this.e;
        return d(gVarArr, (i2 * 2) - 3, i2 * 2);
    }

    public final int g(C0165a c0165a, C0165a c0165a2) {
        float c = c(c0165a, c0165a2);
        float a = (c0165a2.a() - c0165a.a()) / c;
        float b = (c0165a2.b() - c0165a.b()) / c;
        float a2 = c0165a.a();
        float b2 = c0165a.b();
        boolean e = this.a.e(c0165a.a(), c0165a.b());
        int ceil = (int) Math.ceil(c);
        int i = 0;
        for (int i2 = 0; i2 < ceil; i2++) {
            a2 += a;
            b2 += b;
            if (this.a.e(f.m.c.k.l.a.c(a2), f.m.c.k.l.a.c(b2)) != e) {
                i++;
            }
        }
        float f2 = i / c;
        if (f2 <= 0.1f || f2 >= 0.9f) {
            return (f2 <= 0.1f) == e ? 1 : -1;
        }
        return 0;
    }

    public final int i() {
        if (this.b) {
            return (this.c * 4) + 11;
        }
        int i = this.c;
        return i <= 4 ? (i * 4) + 15 : (i * 4) + ((((i - 4) / 8) + 1) * 2) + 15;
    }

    public final C0165a j(C0165a c0165a, boolean z, int i, int i2) {
        int a = c0165a.a() + i;
        int b = c0165a.b();
        while (true) {
            b += i2;
            if (!n(a, b) || this.a.e(a, b) != z) {
                break;
            }
            a += i;
        }
        int i3 = a - i;
        int i4 = b - i2;
        while (n(i3, i4) && this.a.e(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (n(i5, i4) && this.a.e(i5, i4) == z) {
            i4 += i2;
        }
        return new C0165a(i5, i4 - i2);
    }

    public final C0165a k() {
        g c;
        g gVar;
        g gVar2;
        g gVar3;
        g c2;
        g c3;
        g c4;
        g c5;
        try {
            g[] c6 = new f.m.c.k.l.b(this.a).c();
            gVar2 = c6[0];
            gVar3 = c6[1];
            gVar = c6[2];
            c = c6[3];
        } catch (NotFoundException unused) {
            int k = this.a.k() / 2;
            int h = this.a.h() / 2;
            int i = k + 7;
            int i2 = h - 7;
            g c7 = j(new C0165a(i, i2), false, 1, -1).c();
            int i3 = h + 7;
            g c8 = j(new C0165a(i, i3), false, 1, 1).c();
            int i4 = k - 7;
            g c9 = j(new C0165a(i4, i3), false, -1, 1).c();
            c = j(new C0165a(i4, i2), false, -1, -1).c();
            gVar = c9;
            gVar2 = c7;
            gVar3 = c8;
        }
        int c10 = f.m.c.k.l.a.c((((gVar2.c() + c.c()) + gVar3.c()) + gVar.c()) / 4.0f);
        int c11 = f.m.c.k.l.a.c((((gVar2.d() + c.d()) + gVar3.d()) + gVar.d()) / 4.0f);
        try {
            g[] c12 = new f.m.c.k.l.b(this.a, 15, c10, c11).c();
            c2 = c12[0];
            c3 = c12[1];
            c4 = c12[2];
            c5 = c12[3];
        } catch (NotFoundException unused2) {
            int i5 = c10 + 7;
            int i6 = c11 - 7;
            c2 = j(new C0165a(i5, i6), false, 1, -1).c();
            int i7 = c11 + 7;
            c3 = j(new C0165a(i5, i7), false, 1, 1).c();
            int i8 = c10 - 7;
            c4 = j(new C0165a(i8, i7), false, -1, 1).c();
            c5 = j(new C0165a(i8, i6), false, -1, -1).c();
        }
        return new C0165a(f.m.c.k.l.a.c((((c2.c() + c5.c()) + c3.c()) + c4.c()) / 4.0f), f.m.c.k.l.a.c((((c2.d() + c5.d()) + c3.d()) + c4.d()) / 4.0f));
    }

    public final g[] l(g[] gVarArr) {
        return d(gVarArr, this.e * 2, i());
    }

    public final boolean n(int i, int i2) {
        return i >= 0 && i < this.a.k() && i2 > 0 && i2 < this.a.h();
    }

    public final boolean o(g gVar) {
        return n(f.m.c.k.l.a.c(gVar.c()), f.m.c.k.l.a.c(gVar.d()));
    }

    public final boolean p(C0165a c0165a, C0165a c0165a2, C0165a c0165a3, C0165a c0165a4) {
        C0165a c0165a5 = new C0165a(c0165a.a() - 3, c0165a.b() + 3);
        C0165a c0165a6 = new C0165a(c0165a2.a() - 3, c0165a2.b() - 3);
        C0165a c0165a7 = new C0165a(c0165a3.a() + 3, c0165a3.b() - 3);
        C0165a c0165a8 = new C0165a(c0165a4.a() + 3, c0165a4.b() + 3);
        int g2 = g(c0165a8, c0165a5);
        return g2 != 0 && g(c0165a5, c0165a6) == g2 && g(c0165a6, c0165a7) == g2 && g(c0165a7, c0165a8) == g2;
    }

    public final b q(b bVar, g gVar, g gVar2, g gVar3, g gVar4) {
        h b = h.b();
        int i = i();
        float f2 = i / 2.0f;
        int i2 = this.e;
        float f3 = f2 - i2;
        float f4 = f2 + i2;
        return b.c(bVar, i, i, f3, f3, f4, f3, f4, f4, f3, f4, gVar.c(), gVar.d(), gVar2.c(), gVar2.d(), gVar3.c(), gVar3.d(), gVar4.c(), gVar4.d());
    }

    public final int r(g gVar, g gVar2, int i) {
        float b = b(gVar, gVar2);
        float f2 = b / i;
        float c = gVar.c();
        float d = gVar.d();
        float c2 = ((gVar2.c() - gVar.c()) * f2) / b;
        float d2 = (f2 * (gVar2.d() - gVar.d())) / b;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f3 = i3;
            if (this.a.e(f.m.c.k.l.a.c((f3 * c2) + c), f.m.c.k.l.a.c((f3 * d2) + d))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }
}
