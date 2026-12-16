package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2127wb extends AbstractC1925tR {
    public static final C0008Ai[] d;
    public static final C0008Ai e;
    public C2191xb b;
    public C1744qb c;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(32, 0)};
        d = c0008AiArr;
        e = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.wb, WV.tR] */
    public static C2127wb d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(d);
            ?? abstractC1925tR = new AbstractC1925tR(32);
            abstractC1925tR.b = C2191xb.d(c0294Li.p(8, false));
            abstractC1925tR.c = C1744qb.b(c0294Li);
            return abstractC1925tR;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(e);
        r.i(this.b, 8, false);
        r.j(this.c, 16, false);
    }
}
