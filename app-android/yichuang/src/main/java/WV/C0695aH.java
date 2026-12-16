package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.aH, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0695aH extends AbstractC1925tR {
    public static final C0008Ai[] f;
    public static final C0008Ai g;
    public String b;
    public String c;
    public short d;
    public JW e;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(40, 0)};
        f = c0008AiArr;
        g = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.aH, WV.tR] */
    public static C0695aH d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(f);
            ?? abstractC1925tR = new AbstractC1925tR(40);
            abstractC1925tR.b = c0294Li.q(8, false);
            abstractC1925tR.c = c0294Li.q(16, false);
            c0294Li.s(24, 2);
            abstractC1925tR.d = c0294Li.a.a.getShort(c0294Li.b + 24);
            abstractC1925tR.e = JW.d(c0294Li.p(32, true));
            return abstractC1925tR;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(g);
        r.k(this.b, 8, false);
        r.k(this.c, 16, false);
        r.b.b.putShort(r.a + 24, this.d);
        r.i(this.e, 32, true);
    }
}
