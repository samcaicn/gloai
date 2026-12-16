package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Gf, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0161Gf extends AbstractC1925tR {
    public static final C0008Ai[] f;
    public static final C0008Ai g;
    public String b;
    public byte[] c;
    public byte[] d;
    public byte[] e;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(40, 0)};
        f = c0008AiArr;
        g = c0008AiArr[0];
    }

    public C0161Gf() {
        super(40);
    }

    public static C0161Gf d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(f);
            C0161Gf c0161Gf = new C0161Gf();
            c0161Gf.b = c0294Li.q(8, false);
            c0161Gf.c = c0294Li.e(16, 0, -1);
            c0161Gf.d = c0294Li.e(24, 0, -1);
            c0161Gf.e = c0294Li.e(32, 0, -1);
            return c0161Gf;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(g);
        r.k(this.b, 8, false);
        r.l(this.c, 16, 0, -1);
        r.l(this.d, 24, 0, -1);
        r.l(this.e, 32, 0, -1);
    }
}
