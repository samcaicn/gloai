package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rE, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1784rE extends AbstractC1925tR {
    public static final C0008Ai[] j;
    public static final C0008Ai k;
    public int b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public byte[] h;
    public C1657pE i;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(72, 0)};
        j = c0008AiArr;
        k = c0008AiArr[0];
    }

    public C1784rE() {
        super(72);
    }

    public static C1784rE d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(j);
            C1784rE c1784rE = new C1784rE();
            int l = c0294Li.l(8);
            c1784rE.b = l;
            if (l >= 0 && l <= 2) {
                c1784rE.b = l;
                c1784rE.c = c0294Li.q(16, false);
                c1784rE.d = c0294Li.q(24, true);
                c1784rE.e = c0294Li.q(32, true);
                c1784rE.f = c0294Li.q(40, true);
                c1784rE.g = c0294Li.q(48, true);
                c1784rE.h = c0294Li.e(56, 0, -1);
                c1784rE.i = C1657pE.d(c0294Li.p(64, true));
                return c1784rE;
            }
            throw new RuntimeException("Invalid enum value.");
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(k);
        r.b(this.b, 8);
        r.k(this.c, 16, false);
        r.k(this.d, 24, true);
        r.k(this.e, 32, true);
        r.k(this.f, 40, true);
        r.k(this.g, 48, true);
        r.l(this.h, 56, 0, -1);
        r.i(this.i, 64, true);
    }
}
