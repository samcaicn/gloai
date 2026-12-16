package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class D1 extends AbstractC1925tR {
    public static final C0008Ai c = new C0008Ai[]{new C0008Ai(16, 0)}[0];
    public String[] b;

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(c);
        String[] strArr = this.b;
        if (strArr == null) {
            r.o(8, false);
            return;
        }
        C0167Gl p = r.p(8, strArr.length, 8, -1);
        int i = 0;
        while (true) {
            String[] strArr2 = this.b;
            if (i < strArr2.length) {
                p.k(strArr2[i], (i * 8) + 8, false);
                i++;
            } else {
                return;
            }
        }
    }
}
