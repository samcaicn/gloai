package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1882sm extends AbstractC1925tR {
    public static final C0008Ai[] d;
    public static final C0008Ai e;
    public C0022Aw b;
    public C0090Dm c;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(24, 0)};
        d = c0008AiArr;
        e = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.sm, WV.tR] */
    public static C1882sm d(NC nc) {
        C0090Dm c0090Dm;
        C0294Li b = AbstractC2283z1.b(nc);
        try {
            b.c(d);
            ?? abstractC1925tR = new AbstractC1925tR(24);
            abstractC1925tR.b = b.m(8);
            C0294Li p = b.p(16, false);
            C0008Ai[] c0008AiArr = C0090Dm.d;
            if (p == null) {
                c0090Dm = null;
            } else {
                p.b();
                try {
                    p.c(C0090Dm.d);
                    C0090Dm c0090Dm2 = new C0090Dm();
                    c0090Dm2.b = p.l(8);
                    c0090Dm2.c = p.d(12, 0);
                    p.a();
                    c0090Dm = c0090Dm2;
                } catch (Throwable th) {
                    p.a();
                    throw th;
                }
            }
            abstractC1925tR.c = c0090Dm;
            return abstractC1925tR;
        } finally {
            b.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(e);
        r.h(this.b, 8);
        r.i(this.c, 16, false);
    }
}
