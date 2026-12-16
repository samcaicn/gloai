package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pE, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1657pE extends AbstractC1925tR {
    public static final C0008Ai[] c;
    public static final C0008Ai d;
    public C1784rE[] b;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(16, 0)};
        c = c0008AiArr;
        d = c0008AiArr[0];
    }

    public C1657pE() {
        super(16);
    }

    public static C1657pE d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(c);
            C1657pE c1657pE = new C1657pE();
            C0294Li p = c0294Li.p(8, false);
            int i = p.h(-1, 8L).b;
            c1657pE.b = new C1784rE[i];
            for (int i2 = 0; i2 < i; i2++) {
                c1657pE.b[i2] = C1784rE.d(AbstractC2283z1.a(i2, 8, 8, p, false));
            }
            return c1657pE;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(d);
        C1784rE[] c1784rEArr = this.b;
        if (c1784rEArr == null) {
            r.o(8, false);
            return;
        }
        C0167Gl p = r.p(8, c1784rEArr.length, 8, -1);
        int i = 0;
        while (true) {
            C1784rE[] c1784rEArr2 = this.b;
            if (i < c1784rEArr2.length) {
                p.i(c1784rEArr2[i], (i * 8) + 8, false);
                i++;
            } else {
                return;
            }
        }
    }
}
