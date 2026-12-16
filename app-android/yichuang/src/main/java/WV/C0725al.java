package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.al, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0725al extends AbstractC1925tR {
    public static final C0008Ai[] d;
    public static final C0008Ai e;
    public C1918tK b;
    public C1918tK c;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(24, 0)};
        d = c0008AiArr;
        e = c0008AiArr[0];
    }

    public C0725al() {
        super(24);
    }

    public static C0725al d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(d);
            C0725al c0725al = new C0725al();
            c0725al.b = C1918tK.d(c0294Li.p(8, false));
            c0725al.c = C1918tK.d(c0294Li.p(16, false));
            return c0725al;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(e);
        r.i(this.b, 8, false);
        r.i(this.c, 16, false);
    }
}
