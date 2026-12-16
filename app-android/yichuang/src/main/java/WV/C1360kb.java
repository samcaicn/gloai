package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1360kb extends AbstractC1925tR {
    public static final C0008Ai f = new C0008Ai[]{new C0008Ai(40, 0)}[0];
    public boolean b;
    public double c;
    public double d;
    public double e;

    public C1360kb() {
        super(40);
        this.b = true;
        this.c = 0.0d;
        this.d = Double.POSITIVE_INFINITY;
        this.e = 1.0d;
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(f);
        r.c(8, 0, this.b);
        double d = this.c;
        C0141Fl c0141Fl = r.b;
        c0141Fl.b.putDouble(r.a + 16, d);
        c0141Fl.b.putDouble(r.a + 24, this.d);
        c0141Fl.b.putDouble(r.a + 32, this.e);
    }
}
