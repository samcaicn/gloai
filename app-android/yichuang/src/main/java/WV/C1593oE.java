package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oE, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1593oE extends AbstractC1925tR {
    public static final C0008Ai[] d;
    public static final C0008Ai e;
    public int b;
    public String c;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(24, 0)};
        d = c0008AiArr;
        e = c0008AiArr[0];
    }

    public C1593oE() {
        super(24);
    }

    public static C1593oE d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(d);
            C1593oE c1593oE = new C1593oE();
            int l = c0294Li.l(8);
            c1593oE.b = l;
            if (l >= 0 && l <= 5) {
                c1593oE.b = l;
                c1593oE.c = c0294Li.q(16, false);
                return c1593oE;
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
        r.k(this.c, 16, false);
    }
}
