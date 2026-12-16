package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RR extends AbstractC1925tR {
    public static final C0008Ai[] c;
    public static final C0008Ai d;
    public byte[][] b;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(16, 0)};
        c = c0008AiArr;
        d = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.tR, WV.RR] */
    public static RR d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(c);
            ?? abstractC1925tR = new AbstractC1925tR(16);
            C0294Li p = c0294Li.p(8, false);
            int i = p.h(-1, 8L).b;
            abstractC1925tR.b = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                abstractC1925tR.b[i2] = p.e((i2 * 8) + 8, 0, -1);
            }
            return abstractC1925tR;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(d);
        byte[][] bArr = this.b;
        if (bArr == null) {
            r.o(8, false);
            return;
        }
        C0167Gl p = r.p(8, bArr.length, 8, -1);
        int i = 0;
        while (true) {
            byte[][] bArr2 = this.b;
            if (i < bArr2.length) {
                p.l(bArr2[i], (i * 8) + 8, 0, -1);
                i++;
            } else {
                return;
            }
        }
    }
}
