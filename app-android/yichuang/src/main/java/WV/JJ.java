package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JJ extends AbstractC1925tR {
    public static final C0008Ai[] f;
    public static final C0008Ai g;
    public String b;
    public byte[] c;
    public C0936e1 d;
    public C1751qi e;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(40, 0)};
        f = c0008AiArr;
        g = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.tR, WV.JJ] */
    public static JJ d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(f);
            ?? abstractC1925tR = new AbstractC1925tR(40);
            abstractC1925tR.b = c0294Li.q(8, false);
            abstractC1925tR.c = c0294Li.e(16, 1, -1);
            abstractC1925tR.d = C0936e1.d(c0294Li.p(24, true));
            abstractC1925tR.e = C1751qi.d(c0294Li.p(32, true));
            return abstractC1925tR;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(g);
        r.k(this.b, 8, false);
        r.l(this.c, 16, 1, -1);
        r.i(this.d, 24, true);
        r.i(this.e, 32, true);
    }
}
