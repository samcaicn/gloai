package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class IJ extends AbstractC1925tR {
    public static final C0008Ai[] d;
    public static final C0008Ai e;
    public int b;
    public int c;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(16, 0)};
        d = c0008AiArr;
        e = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.IJ, WV.tR] */
    public static IJ d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(d);
            ?? abstractC1925tR = new AbstractC1925tR(16);
            int l = c0294Li.l(8);
            abstractC1925tR.b = l;
            if (l >= 0 && l <= 0) {
                abstractC1925tR.b = l;
                abstractC1925tR.c = c0294Li.l(12);
                return abstractC1925tR;
            }
            throw new RuntimeException("Invalid enum value.");
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(e);
        r.b(this.b, 8);
        r.b(this.c, 12);
    }
}
