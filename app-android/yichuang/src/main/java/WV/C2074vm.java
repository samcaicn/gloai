package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2074vm extends AbstractC1925tR {
    public static final C0008Ai d = new C0008Ai[]{new C0008Ai(24, 0)}[0];
    public C1918tK b;
    public C2278yy[] c;

    public C2074vm() {
        super(24);
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(d);
        r.i(this.b, 8, false);
        C2278yy[] c2278yyArr = this.c;
        if (c2278yyArr == null) {
            r.o(16, false);
            return;
        }
        C0167Gl p = r.p(8, c2278yyArr.length, 16, -1);
        int i = 0;
        while (true) {
            C2278yy[] c2278yyArr2 = this.c;
            if (i < c2278yyArr2.length) {
                p.i(c2278yyArr2[i], (i * 8) + 8, false);
                i++;
            } else {
                return;
            }
        }
    }
}
