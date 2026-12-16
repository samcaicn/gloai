package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class I4 extends AbstractC1925tR {
    public static final C0008Ai[] m;
    public static final C0008Ai n;
    public String b;
    public C0845cc[] c;
    public boolean d;
    public boolean e;
    public NI[] f;
    public boolean g;
    public byte[] h;
    public boolean i;
    public TK j;
    public QR k;
    public IJ[] l;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(72, 0)};
        m = c0008AiArr;
        n = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [WV.I4, WV.tR] */
    public static I4 d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(m);
            ?? abstractC1925tR = new AbstractC1925tR(72);
            abstractC1925tR.b = c0294Li.q(8, true);
            C0294Li p = c0294Li.p(16, false);
            int i = p.h(-1, 8L).b;
            abstractC1925tR.c = new C0845cc[i];
            for (int i2 = 0; i2 < i; i2++) {
                abstractC1925tR.c[i2] = C0845cc.d(AbstractC2283z1.a(i2, 8, 8, p, false));
            }
            abstractC1925tR.d = c0294Li.d(24, 0);
            abstractC1925tR.e = c0294Li.d(24, 1);
            abstractC1925tR.g = c0294Li.d(24, 2);
            abstractC1925tR.i = c0294Li.d(24, 3);
            C0294Li p2 = c0294Li.p(32, false);
            int i3 = p2.h(-1, 8L).b;
            abstractC1925tR.f = new NI[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                abstractC1925tR.f[i4] = NI.d(AbstractC2283z1.a(i4, 8, 8, p2, false));
            }
            abstractC1925tR.h = c0294Li.e(40, 1, -1);
            abstractC1925tR.j = TK.d(c0294Li.p(48, true));
            abstractC1925tR.k = QR.d(c0294Li.p(56, true));
            C0294Li p3 = c0294Li.p(64, true);
            if (p3 == null) {
                abstractC1925tR.l = null;
            } else {
                int i5 = p3.h(-1, 8L).b;
                abstractC1925tR.l = new IJ[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    abstractC1925tR.l[i6] = IJ.d(AbstractC2283z1.a(i6, 8, 8, p3, false));
                }
            }
            c0294Li.a();
            return abstractC1925tR;
        } catch (Throwable th) {
            c0294Li.a();
            throw th;
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(n);
        r.k(this.b, 8, true);
        C0845cc[] c0845ccArr = this.c;
        if (c0845ccArr == null) {
            r.o(16, false);
        } else {
            C0167Gl p = r.p(8, c0845ccArr.length, 16, -1);
            int i = 0;
            while (true) {
                C0845cc[] c0845ccArr2 = this.c;
                if (i >= c0845ccArr2.length) {
                    break;
                }
                p.i(c0845ccArr2[i], (i * 8) + 8, false);
                i++;
            }
        }
        r.c(24, 0, this.d);
        r.c(24, 1, this.e);
        r.c(24, 2, this.g);
        r.c(24, 3, this.i);
        NI[] niArr = this.f;
        if (niArr == null) {
            r.o(32, false);
        } else {
            C0167Gl p2 = r.p(8, niArr.length, 32, -1);
            int i2 = 0;
            while (true) {
                NI[] niArr2 = this.f;
                if (i2 >= niArr2.length) {
                    break;
                }
                p2.i(niArr2[i2], (i2 * 8) + 8, false);
                i2++;
            }
        }
        r.l(this.h, 40, 1, -1);
        r.i(this.j, 48, true);
        r.i(this.k, 56, true);
        IJ[] ijArr = this.l;
        if (ijArr == null) {
            r.o(64, true);
            return;
        }
        C0167Gl p3 = r.p(8, ijArr.length, 64, -1);
        int i3 = 0;
        while (true) {
            IJ[] ijArr2 = this.l;
            if (i3 < ijArr2.length) {
                p3.i(ijArr2[i3], (i3 * 8) + 8, false);
                i3++;
            } else {
                return;
            }
        }
    }
}
