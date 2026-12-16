package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ym, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2266ym extends AbstractC1925tR {
    public static final C0008Ai c = new C0008Ai[]{new C0008Ai(16, 0)}[0];
    public C2074vm[] b;

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(c);
        C2074vm[] c2074vmArr = this.b;
        if (c2074vmArr == null) {
            r.o(8, false);
            return;
        }
        C0167Gl p = r.p(8, c2074vmArr.length, 8, -1);
        int i = 0;
        while (true) {
            C2074vm[] c2074vmArr2 = this.b;
            if (i < c2074vmArr2.length) {
                p.i(c2074vmArr2[i], (i * 8) + 8, false);
                i++;
            } else {
                return;
            }
        }
    }
}
