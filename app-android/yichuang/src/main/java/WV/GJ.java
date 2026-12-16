package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class GJ extends AbstractC1925tR {
    public static final C0008Ai[] A;
    public static final C0008Ai B;
    public LJ b;
    public MJ c;
    public byte[] d;
    public IJ[] e;
    public C1162hV f;
    public HJ[] g;
    public W4 h;
    public int[] i;
    public int j;
    public boolean k;
    public boolean l;
    public NI m;
    public int n;
    public boolean o;
    public String p;
    public boolean q;
    public int r;
    public boolean s;
    public byte[] t;
    public boolean u;
    public TK v;
    public QR w;
    public IJ[] x;
    public String[] y;
    public boolean z;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(144, 0)};
        A = c0008AiArr;
        B = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [WV.GJ, WV.tR] */
    /* JADX WARN: Type inference failed for: r8v1, types: [WV.tR, WV.LJ] */
    public static GJ d(C0294Li c0294Li) {
        LJ lj;
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(A);
            ?? abstractC1925tR = new AbstractC1925tR(144);
            abstractC1925tR.u = false;
            abstractC1925tR.z = false;
            C0294Li p = c0294Li.p(8, false);
            C0008Ai[] c0008AiArr = LJ.d;
            if (p == null) {
                lj = null;
            } else {
                p.b();
                try {
                    p.c(LJ.d);
                    ?? abstractC1925tR2 = new AbstractC1925tR(24);
                    abstractC1925tR2.b = p.q(8, false);
                    abstractC1925tR2.c = p.q(16, false);
                } finally {
                    p.a();
                }
            }
            abstractC1925tR.b = lj;
            abstractC1925tR.c = MJ.d(c0294Li.p(16, false));
            abstractC1925tR.d = c0294Li.e(24, 0, -1);
            C0294Li p2 = c0294Li.p(32, false);
            int i = p2.h(-1, 8L).b;
            abstractC1925tR.e = new IJ[i];
            for (int i2 = 0; i2 < i; i2++) {
                abstractC1925tR.e[i2] = IJ.d(AbstractC2283z1.a(i2, 8, 8, p2, false));
            }
            abstractC1925tR.f = C1162hV.d(c0294Li.p(40, true));
            C0294Li p3 = c0294Li.p(48, false);
            int i3 = p3.h(-1, 8L).b;
            abstractC1925tR.g = new HJ[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                abstractC1925tR.g[i4] = HJ.d(AbstractC2283z1.a(i4, 8, 8, p3, false));
            }
            abstractC1925tR.h = W4.d(c0294Li.p(56, true));
            abstractC1925tR.i = c0294Li.n(64);
            int i5 = 0;
            while (true) {
                int[] iArr = abstractC1925tR.i;
                if (i5 < iArr.length) {
                    int i6 = iArr[i5];
                    if (i6 < 0 || i6 > 2) {
                        break;
                    }
                    iArr[i5] = i6;
                    i5++;
                } else {
                    int l = c0294Li.l(72);
                    abstractC1925tR.j = l;
                    if (l >= 0 && l <= 3) {
                        abstractC1925tR.j = l;
                        abstractC1925tR.k = c0294Li.d(76, 0);
                        abstractC1925tR.l = c0294Li.d(76, 1);
                        abstractC1925tR.o = c0294Li.d(76, 2);
                        abstractC1925tR.q = c0294Li.d(76, 3);
                        abstractC1925tR.s = c0294Li.d(76, 4);
                        abstractC1925tR.u = c0294Li.d(76, 5);
                        abstractC1925tR.z = c0294Li.d(76, 6);
                        abstractC1925tR.m = NI.d(c0294Li.p(80, true));
                        int l2 = c0294Li.l(88);
                        abstractC1925tR.n = l2;
                        if (l2 >= 0 && l2 <= 3) {
                            abstractC1925tR.n = l2;
                            int l3 = c0294Li.l(92);
                            abstractC1925tR.r = l3;
                            if (l3 >= 0 && l3 <= 2) {
                                abstractC1925tR.r = l3;
                                abstractC1925tR.p = c0294Li.q(96, true);
                                abstractC1925tR.t = c0294Li.e(104, 1, -1);
                                abstractC1925tR.v = TK.d(c0294Li.p(112, true));
                                abstractC1925tR.w = QR.d(c0294Li.p(120, true));
                                C0294Li p4 = c0294Li.p(128, true);
                                if (p4 == null) {
                                    abstractC1925tR.x = null;
                                } else {
                                    int i7 = p4.h(-1, 8L).b;
                                    abstractC1925tR.x = new IJ[i7];
                                    for (int i8 = 0; i8 < i7; i8++) {
                                        abstractC1925tR.x[i8] = IJ.d(AbstractC2283z1.a(i8, 8, 8, p4, false));
                                    }
                                }
                                C0294Li p5 = c0294Li.p(136, false);
                                int i9 = p5.h(-1, 8L).b;
                                abstractC1925tR.y = new String[i9];
                                for (int i10 = 0; i10 < i9; i10++) {
                                    abstractC1925tR.y[i10] = p5.q((i10 * 8) + 8, false);
                                }
                                c0294Li.a();
                                return abstractC1925tR;
                            }
                            throw new RuntimeException("Invalid enum value.");
                        }
                        throw new RuntimeException("Invalid enum value.");
                    }
                    throw new RuntimeException("Invalid enum value.");
                }
            }
            throw new RuntimeException("Invalid enum value.");
        } catch (Throwable th) {
            c0294Li.a();
            throw th;
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(B);
        r.i(this.b, 8, false);
        r.i(this.c, 16, false);
        r.l(this.d, 24, 0, -1);
        IJ[] ijArr = this.e;
        if (ijArr == null) {
            r.o(32, false);
        } else {
            C0167Gl p = r.p(8, ijArr.length, 32, -1);
            int i = 0;
            while (true) {
                IJ[] ijArr2 = this.e;
                if (i >= ijArr2.length) {
                    break;
                }
                p.i(ijArr2[i], (i * 8) + 8, false);
                i++;
            }
        }
        r.i(this.f, 40, true);
        HJ[] hjArr = this.g;
        if (hjArr == null) {
            r.o(48, false);
        } else {
            C0167Gl p2 = r.p(8, hjArr.length, 48, -1);
            int i2 = 0;
            while (true) {
                HJ[] hjArr2 = this.g;
                if (i2 >= hjArr2.length) {
                    break;
                }
                p2.i(hjArr2[i2], (i2 * 8) + 8, false);
                i2++;
            }
        }
        r.i(this.h, 56, true);
        r.m(this.i, 64);
        r.b(this.j, 72);
        r.c(76, 0, this.k);
        r.c(76, 1, this.l);
        r.c(76, 2, this.o);
        r.c(76, 3, this.q);
        r.c(76, 4, this.s);
        r.c(76, 5, this.u);
        r.c(76, 6, this.z);
        r.i(this.m, 80, true);
        r.b(this.n, 88);
        r.b(this.r, 92);
        r.k(this.p, 96, true);
        r.l(this.t, 104, 1, -1);
        r.i(this.v, 112, true);
        r.i(this.w, 120, true);
        IJ[] ijArr3 = this.x;
        if (ijArr3 == null) {
            r.o(128, true);
        } else {
            C0167Gl p3 = r.p(8, ijArr3.length, 128, -1);
            int i3 = 0;
            while (true) {
                IJ[] ijArr4 = this.x;
                if (i3 >= ijArr4.length) {
                    break;
                }
                p3.i(ijArr4[i3], (i3 * 8) + 8, false);
                i3++;
            }
        }
        String[] strArr = this.y;
        if (strArr == null) {
            r.o(136, false);
            return;
        }
        C0167Gl p4 = r.p(8, strArr.length, 136, -1);
        int i4 = 0;
        while (true) {
            String[] strArr2 = this.y;
            if (i4 < strArr2.length) {
                p4.k(strArr2[i4], (i4 * 8) + 8, false);
                i4++;
            } else {
                return;
            }
        }
    }
}
