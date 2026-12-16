package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1892sw extends AbstractC1925tR {
    public static final C0008Ai[] d;
    public static final C0008Ai e;
    public String b;
    public ZC c;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(24, 0)};
        d = c0008AiArr;
        e = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.sw, WV.tR] */
    public static C1892sw d(NC nc) {
        C0294Li b = AbstractC2283z1.b(nc);
        try {
            b.c(d);
            ?? abstractC1925tR = new AbstractC1925tR(24);
            abstractC1925tR.c = C1318jx.a;
            abstractC1925tR.b = b.q(8, false);
            abstractC1925tR.c = b.r(16).l();
            return abstractC1925tR;
        } finally {
            b.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(e);
        r.k(this.b, 8, false);
        r.f(this.c, 16);
    }
}
