package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1744qb extends LW {
    public byte[] b;
    public C1807rb c;
    public boolean d;

    /* JADX WARN: Type inference failed for: r2v1, types: [WV.qb, java.lang.Object, WV.LW] */
    /* JADX WARN: Type inference failed for: r3v2, types: [WV.tR, WV.rb] */
    public static final C1744qb b(C0294Li c0294Li) {
        C0008Ai i = c0294Li.i(16);
        C1807rb c1807rb = null;
        if (i.a == 0) {
            return null;
        }
        ?? obj = new Object();
        int i2 = i.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    return obj;
                }
                obj.d = c0294Li.d(24, 0);
                obj.a = 2;
                return obj;
            }
            C0294Li p = c0294Li.p(24, false);
            C0008Ai[] c0008AiArr = C1807rb.d;
            if (p != null) {
                p.b();
                try {
                    p.c(C1807rb.d);
                    ?? abstractC1925tR = new AbstractC1925tR(16);
                    abstractC1925tR.b = C1318jx.a;
                    abstractC1925tR.b = p.r(8).L();
                    abstractC1925tR.c = p.l(12);
                } finally {
                    p.a();
                }
            }
            obj.c = c1807rb;
            obj.a = 1;
            return obj;
        }
        obj.b = c0294Li.e(24, 0, -1);
        obj.a = 0;
        return obj;
    }

    @Override // WV.LW
    public final void a(C0167Gl c0167Gl, int i) {
        c0167Gl.b(16, i);
        c0167Gl.b(this.a, i + 4);
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    return;
                }
                c0167Gl.c(i + 8, 0, this.d);
                return;
            }
            c0167Gl.i(this.c, i + 8, false);
            return;
        }
        c0167Gl.l(this.b, i + 8, 0, -1);
    }
}
