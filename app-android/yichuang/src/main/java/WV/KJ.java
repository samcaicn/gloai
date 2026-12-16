package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class KJ extends AbstractC1925tR {
    public static final C0008Ai[] l;
    public static final C0008Ai m;
    public boolean b;
    public int c;
    public byte[] d;
    public C0969eX e;
    public C1162hV f;
    public String g;
    public HJ[] h;
    public int[] i;
    public int j;
    public I4 k;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(80, 0)};
        l = c0008AiArr;
        m = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.tR, WV.KJ] */
    public static KJ d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(l);
            ?? abstractC1925tR = new AbstractC1925tR(80);
            abstractC1925tR.b = c0294Li.d(8, 0);
            abstractC1925tR.c = c0294Li.l(12);
            abstractC1925tR.d = c0294Li.e(16, 1, -1);
            abstractC1925tR.e = C0969eX.d(c0294Li.p(24, true));
            abstractC1925tR.f = C1162hV.d(c0294Li.p(32, true));
            abstractC1925tR.g = c0294Li.q(40, false);
            C0294Li p = c0294Li.p(48, false);
            int i = p.h(-1, 8L).b;
            abstractC1925tR.h = new HJ[i];
            for (int i2 = 0; i2 < i; i2++) {
                abstractC1925tR.h[i2] = HJ.d(AbstractC2283z1.a(i2, 8, 8, p, false));
            }
            abstractC1925tR.i = c0294Li.n(56);
            int i3 = 0;
            while (true) {
                int[] iArr = abstractC1925tR.i;
                if (i3 < iArr.length) {
                    int i4 = iArr[i3];
                    if (i4 < 0 || i4 > 2) {
                        break;
                    }
                    iArr[i3] = i4;
                    i3++;
                } else {
                    int l2 = c0294Li.l(64);
                    abstractC1925tR.j = l2;
                    if (l2 >= 0 && l2 <= 2) {
                        abstractC1925tR.j = l2;
                        abstractC1925tR.k = I4.d(c0294Li.p(72, false));
                        c0294Li.a();
                        return abstractC1925tR;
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
        C0167Gl r = c0167Gl.r(m);
        r.c(8, 0, this.b);
        r.b(this.c, 12);
        r.l(this.d, 16, 1, -1);
        r.i(this.e, 24, true);
        r.i(this.f, 32, true);
        r.k(this.g, 40, false);
        HJ[] hjArr = this.h;
        if (hjArr == null) {
            r.o(48, false);
        } else {
            C0167Gl p = r.p(8, hjArr.length, 48, -1);
            int i = 0;
            while (true) {
                HJ[] hjArr2 = this.h;
                if (i >= hjArr2.length) {
                    break;
                }
                p.i(hjArr2[i], (i * 8) + 8, false);
                i++;
            }
        }
        r.m(this.i, 56);
        r.b(this.j, 64);
        r.i(this.k, 72, false);
    }
}
