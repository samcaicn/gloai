package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JW extends AbstractC1925tR {
    public static final C0008Ai[] d;
    public static final C0008Ai e;
    public long b;
    public long c;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(24, 0)};
        d = c0008AiArr;
        e = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.tR, WV.JW] */
    public static JW d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(d);
            ?? abstractC1925tR = new AbstractC1925tR(24);
            abstractC1925tR.b = c0294Li.o(8);
            abstractC1925tR.c = c0294Li.o(16);
            return abstractC1925tR;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(e);
        r.d(8, this.b);
        r.d(16, this.c);
    }
}
