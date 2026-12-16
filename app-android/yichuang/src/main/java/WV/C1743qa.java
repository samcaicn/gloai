package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qa, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1743qa extends AbstractC1925tR {
    public static final C0008Ai c = new C0008Ai[]{new C0008Ai(16, 0)}[0];
    public C1551na[] b;

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(c);
        C1551na[] c1551naArr = this.b;
        if (c1551naArr == null) {
            r.o(8, false);
            return;
        }
        C0167Gl p = r.p(8, c1551naArr.length, 8, -1);
        int i = 0;
        while (true) {
            C1551na[] c1551naArr2 = this.b;
            if (i < c1551naArr2.length) {
                p.i(c1551naArr2[i], (i * 8) + 8, false);
                i++;
            } else {
                return;
            }
        }
    }
}
