package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class B00 extends LW {
    public int b;
    public String c;

    @Override // WV.LW
    public final void a(C0167Gl c0167Gl, int i) {
        c0167Gl.b(16, i);
        c0167Gl.b(this.a, i + 4);
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            c0167Gl.k(this.c, i + 8, false);
            return;
        }
        c0167Gl.b(this.b, i + 8);
    }
}
