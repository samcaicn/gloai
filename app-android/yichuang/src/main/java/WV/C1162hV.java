package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hV, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1162hV extends AbstractC1925tR {
    public static final C0008Ai[] c;
    public static final C0008Ai d;
    public long b;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(16, 0)};
        c = c0008AiArr;
        d = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.tR, WV.hV] */
    public static C1162hV d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(c);
            ?? abstractC1925tR = new AbstractC1925tR(16);
            abstractC1925tR.b = c0294Li.o(8);
            return abstractC1925tR;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        c0167Gl.r(d).d(8, this.b);
    }
}
