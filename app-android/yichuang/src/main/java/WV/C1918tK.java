package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tK, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1918tK extends AbstractC1925tR {
    public static final C0008Ai[] f;
    public static final C0008Ai g;
    public float b;
    public float c;
    public float d;
    public float e;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(24, 0)};
        f = c0008AiArr;
        g = c0008AiArr[0];
    }

    public C1918tK() {
        super(24);
    }

    public static C1918tK d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(f);
            C1918tK c1918tK = new C1918tK();
            c1918tK.b = c0294Li.j(8);
            c1918tK.c = c0294Li.j(12);
            c1918tK.d = c0294Li.j(16);
            c1918tK.e = c0294Li.j(20);
            return c1918tK;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(g);
        r.a(8, this.b);
        r.a(12, this.c);
        r.a(16, this.d);
        r.a(20, this.e);
    }
}
