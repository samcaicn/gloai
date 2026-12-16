package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class J4 extends AbstractC1925tR {
    public static final C0008Ai[] p;
    public static final C0008Ai q;
    public boolean b;
    public boolean c;
    public boolean d;
    public C2251yX[] e;
    public boolean f;
    public NI g;
    public boolean h;
    public boolean i;
    public byte[] j;
    public boolean k;
    public boolean l;
    public byte[] m;
    public RR n;
    public K4 o;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(64, 0)};
        p = c0008AiArr;
        q = c0008AiArr[0];
    }

    public J4() {
        super(64);
    }

    public static J4 d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(p);
            J4 j4 = new J4();
            j4.b = c0294Li.d(8, 0);
            j4.c = c0294Li.d(8, 1);
            j4.d = c0294Li.d(8, 2);
            j4.f = c0294Li.d(8, 3);
            j4.h = c0294Li.d(8, 4);
            j4.i = c0294Li.d(8, 5);
            j4.k = c0294Li.d(8, 6);
            j4.l = c0294Li.d(8, 7);
            C0294Li p2 = c0294Li.p(16, true);
            if (p2 == null) {
                j4.e = null;
            } else {
                int i = p2.h(-1, 8L).b;
                j4.e = new C2251yX[i];
                for (int i2 = 0; i2 < i; i2++) {
                    j4.e[i2] = C2251yX.d(AbstractC2283z1.a(i2, 8, 8, p2, false));
                }
            }
            j4.g = NI.d(c0294Li.p(24, true));
            j4.j = c0294Li.e(32, 1, -1);
            j4.m = c0294Li.e(40, 1, -1);
            j4.n = RR.d(c0294Li.p(48, true));
            j4.o = K4.d(c0294Li.p(56, true));
            c0294Li.a();
            return j4;
        } catch (Throwable th) {
            c0294Li.a();
            throw th;
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(q);
        r.c(8, 0, this.b);
        r.c(8, 1, this.c);
        r.c(8, 2, this.d);
        r.c(8, 3, this.f);
        r.c(8, 4, this.h);
        r.c(8, 5, this.i);
        r.c(8, 6, this.k);
        r.c(8, 7, this.l);
        C2251yX[] c2251yXArr = this.e;
        if (c2251yXArr == null) {
            r.o(16, true);
        } else {
            C0167Gl p2 = r.p(8, c2251yXArr.length, 16, -1);
            int i = 0;
            while (true) {
                C2251yX[] c2251yXArr2 = this.e;
                if (i >= c2251yXArr2.length) {
                    break;
                }
                p2.i(c2251yXArr2[i], (i * 8) + 8, false);
                i++;
            }
        }
        r.i(this.g, 24, true);
        r.l(this.j, 32, 1, -1);
        r.l(this.m, 40, 1, -1);
        r.i(this.n, 48, true);
        r.i(this.o, 56, true);
    }
}
