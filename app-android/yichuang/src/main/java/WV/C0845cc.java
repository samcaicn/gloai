package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0845cc extends AbstractC1925tR {
    public static final C0008Ai[] h;
    public static final C0008Ai i;
    public byte b;
    public byte[] c;
    public byte[] d;
    public byte[] e;
    public byte[] f;
    public byte[] g;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(56, 0)};
        h = c0008AiArr;
        i = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.tR, WV.cc] */
    public static C0845cc d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(h);
            ?? abstractC1925tR = new AbstractC1925tR(56);
            c0294Li.s(8, 1);
            abstractC1925tR.b = c0294Li.a.a.get(c0294Li.b + 8);
            abstractC1925tR.c = c0294Li.e(16, 1, 16);
            abstractC1925tR.d = c0294Li.e(24, 1, 16);
            abstractC1925tR.e = c0294Li.e(32, 1, 32);
            abstractC1925tR.f = c0294Li.e(40, 1, -1);
            abstractC1925tR.g = c0294Li.e(48, 1, -1);
            return abstractC1925tR;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(i);
        r.b.b.put(r.a + 8, this.b);
        r.l(this.c, 16, 1, 16);
        r.l(this.d, 24, 1, 16);
        r.l(this.e, 32, 1, 32);
        r.l(this.f, 40, 1, -1);
        r.l(this.g, 48, 1, -1);
    }
}
