package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2191xb extends AbstractC1925tR {
    public static final C0008Ai[] g;
    public static final C0008Ai h;
    public int b;
    public int c;
    public int d;
    public float[] e;
    public float[] f;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(40, 0)};
        g = c0008AiArr;
        h = c0008AiArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.xb, WV.tR] */
    public static C2191xb d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(g);
            ?? abstractC1925tR = new AbstractC1925tR(40);
            int l = c0294Li.l(8);
            abstractC1925tR.b = l;
            if (l < 0 || l > 3) {
                l = 0;
            }
            abstractC1925tR.b = l;
            abstractC1925tR.c = c0294Li.l(12);
            abstractC1925tR.d = c0294Li.l(16);
            abstractC1925tR.e = c0294Li.k(24, 7);
            abstractC1925tR.f = c0294Li.k(32, 9);
            return abstractC1925tR;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(h);
        r.b(this.b, 8);
        r.b(this.c, 12);
        r.b(this.d, 16);
        float[] fArr = this.e;
        if (fArr == null) {
            r.o(24, AbstractC1999ub.a(1));
        } else {
            r.q(4, fArr.length, 24, 7).b.b.asFloatBuffer().put(fArr);
        }
        float[] fArr2 = this.f;
        if (fArr2 == null) {
            r.o(32, AbstractC1999ub.a(1));
        } else {
            r.q(4, fArr2.length, 32, 9).b.b.asFloatBuffer().put(fArr2);
        }
    }
}
