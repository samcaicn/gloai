package WV;

import org.chromium.gfx.mojom.Rect;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class X1 extends AbstractC1925tR {
    public static final C0008Ai[] f;
    public static final C0008Ai g;
    public JW b;
    public Rect c;
    public boolean d;
    public boolean e;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(32, 0)};
        f = c0008AiArr;
        g = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.X1, WV.tR] */
    public static X1 d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(f);
            ?? abstractC1925tR = new AbstractC1925tR(32);
            abstractC1925tR.b = JW.d(c0294Li.p(8, false));
            abstractC1925tR.c = Rect.d(c0294Li.p(16, false));
            abstractC1925tR.d = c0294Li.d(24, 0);
            abstractC1925tR.e = c0294Li.d(24, 1);
            return abstractC1925tR;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(g);
        r.i(this.b, 8, false);
        r.i(this.c, 16, false);
        r.c(24, 0, this.d);
        r.c(24, 1, this.e);
    }
}
