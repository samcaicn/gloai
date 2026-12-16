package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class QR extends AbstractC1925tR {
    public static final C0008Ai[] f;
    public static final C0008Ai g;
    public boolean b;
    public boolean c;
    public int d;
    public String[] e;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(24, 0)};
        f = c0008AiArr;
        g = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.QR, WV.tR] */
    public static QR d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(f);
            ?? abstractC1925tR = new AbstractC1925tR(24);
            abstractC1925tR.b = c0294Li.d(8, 0);
            abstractC1925tR.c = c0294Li.d(8, 1);
            int l = c0294Li.l(12);
            abstractC1925tR.d = l;
            if (l >= 0 && l <= 3) {
                abstractC1925tR.d = l;
                C0294Li p = c0294Li.p(16, false);
                int i = p.h(-1, 8L).b;
                abstractC1925tR.e = new String[i];
                for (int i2 = 0; i2 < i; i2++) {
                    abstractC1925tR.e[i2] = p.q((i2 * 8) + 8, false);
                }
                return abstractC1925tR;
            }
            throw new RuntimeException("Invalid enum value.");
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(g);
        r.c(8, 0, this.b);
        r.c(8, 1, this.c);
        r.b(this.d, 12);
        String[] strArr = this.e;
        if (strArr == null) {
            r.o(16, false);
            return;
        }
        C0167Gl p = r.p(8, strArr.length, 16, -1);
        int i = 0;
        while (true) {
            String[] strArr2 = this.e;
            if (i < strArr2.length) {
                p.k(strArr2[i], (i * 8) + 8, false);
                i++;
            } else {
                return;
            }
        }
    }
}
