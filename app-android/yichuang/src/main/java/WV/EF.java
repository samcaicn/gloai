package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EF extends AbstractC1925tR {
    public static final C0008Ai[] d;
    public static final C0008Ai e;
    public C1657pE b;
    public C1848sE c;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(24, 0)};
        d = c0008AiArr;
        e = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.EF, WV.tR] */
    /* JADX WARN: Type inference failed for: r5v2, types: [WV.sE, WV.tR] */
    public static EF d(NC nc) {
        C1848sE c1848sE;
        C0294Li b = AbstractC2283z1.b(nc);
        try {
            b.c(d);
            ?? abstractC1925tR = new AbstractC1925tR(24);
            abstractC1925tR.b = C1657pE.d(b.p(8, false));
            C0294Li p = b.p(16, true);
            C0008Ai[] c0008AiArr = C1848sE.c;
            if (p == null) {
                c1848sE = null;
            } else {
                p.b();
                try {
                    p.c(C1848sE.c);
                    ?? abstractC1925tR2 = new AbstractC1925tR(16);
                    abstractC1925tR2.b = p.d(8, 0);
                    p.a();
                    c1848sE = abstractC1925tR2;
                } catch (Throwable th) {
                    p.a();
                    throw th;
                }
            }
            abstractC1925tR.c = c1848sE;
            return abstractC1925tR;
        } finally {
            b.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(e);
        r.i(this.b, 8, false);
        r.i(this.c, 16, true);
    }
}
