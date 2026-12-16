package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.na, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1551na extends AbstractC1925tR {
    public static final C0008Ai f = new C0008Ai[]{new C0008Ai(40, 0)}[0];
    public String b;
    public C1918tK c;
    public int d;
    public C1788rI[] e;

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(f);
        r.k(this.b, 8, false);
        r.i(this.c, 16, false);
        r.b(this.d, 24);
        C1788rI[] c1788rIArr = this.e;
        if (c1788rIArr == null) {
            r.o(32, false);
            return;
        }
        C0167Gl p = r.p(8, c1788rIArr.length, 32, -1);
        int i = 0;
        while (true) {
            C1788rI[] c1788rIArr2 = this.e;
            if (i < c1788rIArr2.length) {
                p.i(c1788rIArr2[i], (i * 8) + 8, false);
                i++;
            } else {
                return;
            }
        }
    }
}
