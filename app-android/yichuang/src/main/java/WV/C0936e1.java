package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.e1, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0936e1 extends AbstractC1925tR {
    public static final C0008Ai[] d;
    public static final C0008Ai e;
    public byte[] b;
    public byte[][] c;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(24, 0)};
        d = c0008AiArr;
        e = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.e1, WV.tR] */
    public static C0936e1 d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(d);
            ?? abstractC1925tR = new AbstractC1925tR(24);
            abstractC1925tR.b = c0294Li.e(8, 0, -1);
            C0294Li p = c0294Li.p(16, false);
            int i = p.h(-1, 8L).b;
            abstractC1925tR.c = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                abstractC1925tR.c[i2] = p.e((i2 * 8) + 8, 0, -1);
            }
            return abstractC1925tR;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(e);
        r.l(this.b, 8, 0, -1);
        byte[][] bArr = this.c;
        if (bArr == null) {
            r.o(16, false);
            return;
        }
        C0167Gl p = r.p(8, bArr.length, 16, -1);
        int i = 0;
        while (true) {
            byte[][] bArr2 = this.c;
            if (i < bArr2.length) {
                p.l(bArr2[i], (i * 8) + 8, 0, -1);
                i++;
            } else {
                return;
            }
        }
    }
}
