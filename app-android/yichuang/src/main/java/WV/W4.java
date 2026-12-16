package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class W4 extends AbstractC1925tR {
    public static final C0008Ai[] e;
    public static final C0008Ai f;
    public int b;
    public int c;
    public int d;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(24, 0)};
        e = c0008AiArr;
        f = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.tR, WV.W4] */
    public static W4 d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(e);
            ?? abstractC1925tR = new AbstractC1925tR(24);
            int l = c0294Li.l(8);
            abstractC1925tR.b = l;
            if (l >= 0 && l <= 2) {
                abstractC1925tR.b = l;
                int l2 = c0294Li.l(12);
                abstractC1925tR.c = l2;
                if (l2 >= 0 && l2 <= 2) {
                    abstractC1925tR.c = l2;
                    int l3 = c0294Li.l(16);
                    abstractC1925tR.d = l3;
                    if (l3 >= 0 && l3 <= 2) {
                        abstractC1925tR.d = l3;
                        return abstractC1925tR;
                    }
                    throw new RuntimeException("Invalid enum value.");
                }
                throw new RuntimeException("Invalid enum value.");
            }
            throw new RuntimeException("Invalid enum value.");
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(f);
        r.b(this.b, 8);
        r.b(this.c, 12);
        r.b(this.d, 16);
    }
}
