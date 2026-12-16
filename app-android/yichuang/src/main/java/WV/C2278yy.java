package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yy, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2278yy extends AbstractC1925tR {
    public static final C0008Ai d = new C0008Ai[]{new C0008Ai(24, 0)}[0];
    public C1788rI[] b;
    public int c;

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(d);
        C1788rI[] c1788rIArr = this.b;
        if (c1788rIArr == null) {
            r.o(8, false);
        } else {
            C0167Gl p = r.p(8, c1788rIArr.length, 8, -1);
            int i = 0;
            while (true) {
                C1788rI[] c1788rIArr2 = this.b;
                if (i >= c1788rIArr2.length) {
                    break;
                }
                p.i(c1788rIArr2[i], (i * 8) + 8, false);
                i++;
            }
        }
        r.b(this.c, 16);
    }
}
