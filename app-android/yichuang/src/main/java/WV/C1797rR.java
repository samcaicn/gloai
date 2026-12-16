package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rR, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1797rR extends AbstractC1925tR {
    public static final C0008Ai c = new C0008Ai[]{new C0008Ai(16, 0)}[0];
    public short[] b;

    public C1797rR() {
        super(16);
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(c);
        short[] sArr = this.b;
        if (sArr == null) {
            r.o(8, AbstractC1999ub.a(0));
        } else {
            r.q(2, sArr.length, 8, -1).b.b.asShortBuffer().put(sArr);
        }
    }
}
