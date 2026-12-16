package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.eX, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0969eX extends AbstractC1925tR {
    public static final C0008Ai[] c;
    public static final C0008Ai d;
    public String b;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(16, 0)};
        c = c0008AiArr;
        d = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.eX, WV.tR] */
    public static C0969eX d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(c);
            ?? abstractC1925tR = new AbstractC1925tR(16);
            abstractC1925tR.b = c0294Li.q(8, false);
            return abstractC1925tR;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        c0167Gl.r(d).k(this.b, 8, false);
    }
}
