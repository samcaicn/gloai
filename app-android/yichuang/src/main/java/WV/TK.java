package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TK extends AbstractC1925tR {
    public static final C0008Ai[] d;
    public static final C0008Ai e;
    public C0695aH b;
    public boolean c;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(24, 0)};
        d = c0008AiArr;
        e = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.TK, WV.tR] */
    public static TK d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(d);
            ?? abstractC1925tR = new AbstractC1925tR(24);
            abstractC1925tR.b = C0695aH.d(c0294Li.p(8, false));
            abstractC1925tR.c = c0294Li.d(16, 0);
            return abstractC1925tR;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(e);
        r.i(this.b, 8, false);
        r.c(16, 0, this.c);
    }
}
