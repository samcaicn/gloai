package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qi, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1751qi extends AbstractC1925tR {
    public static final C0008Ai[] e;
    public static final C0008Ai f;
    public byte[] b;
    public String c;
    public String d;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(32, 0)};
        e = c0008AiArr;
        f = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.qi, WV.tR] */
    public static C1751qi d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(e);
            ?? abstractC1925tR = new AbstractC1925tR(32);
            abstractC1925tR.b = c0294Li.e(8, 0, -1);
            abstractC1925tR.c = c0294Li.q(16, false);
            abstractC1925tR.d = c0294Li.q(24, false);
            return abstractC1925tR;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(f);
        r.l(this.b, 8, 0, -1);
        r.k(this.c, 16, false);
        r.k(this.d, 24, false);
    }
}
