package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ML extends LW {
    public NJ b;
    public C0144Fo c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, WV.LW, WV.ML] */
    /* JADX WARN: Type inference failed for: r3v2, types: [WV.tR] */
    /* JADX WARN: Type inference failed for: r3v4, types: [WV.tR] */
    public static final ML b(C0294Li c0294Li) {
        C0008Ai i = c0294Li.i(8);
        NJ nj = null;
        C0144Fo c0144Fo = null;
        if (i.a == 0) {
            return null;
        }
        ?? obj = new Object();
        int i2 = i.b;
        if (i2 != 0) {
            if (i2 != 1) {
                return obj;
            }
            C0294Li p = c0294Li.p(16, false);
            C0008Ai[] c0008AiArr = C0144Fo.b;
            if (p != null) {
                p.b();
                try {
                    p.c(C0144Fo.b);
                } finally {
                }
            }
            obj.c = c0144Fo;
            obj.a = 1;
            return obj;
        }
        C0294Li p2 = c0294Li.p(16, false);
        C0008Ai[] c0008AiArr2 = NJ.b;
        if (p2 != null) {
            p2.b();
            try {
                p2.c(NJ.b);
            } finally {
            }
        }
        obj.b = nj;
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
                return;
            }
            c0167Gl.i(this.c, i + 8, false);
            return;
        }
        c0167Gl.i(this.b, i + 8, false);
    }
}
