package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ar, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0017Ar extends AbstractC1925tR {
    public static final C0008Ai[] g;
    public static final C0008Ai h;
    public C0161Gf b;
    public int c;
    public byte[] d;
    public byte[] e;
    public J4 f;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(48, 0)};
        g = c0008AiArr;
        h = c0008AiArr[0];
    }

    public C0017Ar() {
        super(48);
    }

    public static C0017Ar d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(g);
            C0017Ar c0017Ar = new C0017Ar();
            c0017Ar.b = C0161Gf.d(c0294Li.p(8, false));
            int l = c0294Li.l(16);
            c0017Ar.c = l;
            if (l >= 0 && l <= 2) {
                c0017Ar.c = l;
                c0017Ar.d = c0294Li.e(24, 0, -1);
                c0017Ar.e = c0294Li.e(32, 1, -1);
                c0017Ar.f = J4.d(c0294Li.p(40, false));
                return c0017Ar;
            }
            throw new RuntimeException("Invalid enum value.");
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(h);
        r.i(this.b, 8, false);
        r.b(this.c, 16);
        r.l(this.d, 24, 0, -1);
        r.l(this.e, 32, 1, -1);
        r.i(this.f, 40, false);
    }
}
