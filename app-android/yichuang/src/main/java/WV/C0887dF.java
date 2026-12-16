package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.dF, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0887dF extends AbstractC1925tR {
    public static final C0008Ai[] e;
    public static final C0008Ai f;
    public int[] b;
    public String c;
    public C1657pE d;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(32, 0)};
        e = c0008AiArr;
        f = c0008AiArr[0];
    }

    public C0887dF() {
        super(32);
    }

    public static C0887dF d(NC nc) {
        C0294Li b = AbstractC2283z1.b(nc);
        try {
            b.c(e);
            C0887dF c0887dF = new C0887dF();
            c0887dF.b = b.n(8);
            c0887dF.c = b.q(16, true);
            c0887dF.d = C1657pE.d(b.p(24, false));
            return c0887dF;
        } finally {
            b.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(f);
        r.m(this.b, 8);
        r.k(this.c, 16, true);
        r.i(this.d, 24, false);
    }
}
