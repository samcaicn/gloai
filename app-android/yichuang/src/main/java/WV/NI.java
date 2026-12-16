package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class NI extends AbstractC1925tR {
    public static final C0008Ai[] e;
    public static final C0008Ai f;
    public byte[] b;
    public byte[] c;
    public byte[] d;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(32, 0)};
        e = c0008AiArr;
        f = c0008AiArr[0];
    }

    public NI() {
        super(32);
    }

    public static NI d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(e);
            NI ni = new NI();
            ni.b = c0294Li.e(8, 1, -1);
            ni.c = c0294Li.e(16, 0, -1);
            ni.d = c0294Li.e(24, 1, -1);
            return ni;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(f);
        r.l(this.b, 8, 1, -1);
        r.l(this.c, 16, 0, -1);
        r.l(this.d, 24, 1, -1);
    }
}
