package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.x00, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2154x00 extends AbstractC1925tR {
    public static final C0008Ai[] d;
    public static final C0008Ai e;
    public C0022Aw b;
    public long c;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(24, 0)};
        d = c0008AiArr;
        e = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.x00, WV.tR] */
    public static C2154x00 d(NC nc) {
        C0294Li b = AbstractC2283z1.b(nc);
        try {
            b.c(d);
            ?? abstractC1925tR = new AbstractC1925tR(24);
            abstractC1925tR.b = b.m(8);
            abstractC1925tR.c = b.o(16);
            return abstractC1925tR;
        } finally {
            b.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(e);
        r.h(this.b, 8);
        r.d(16, this.c);
    }
}
