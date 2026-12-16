package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yX, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2251yX extends AbstractC1925tR {
    public static final C0008Ai[] e;
    public static final C0008Ai f;
    public int b;
    public short c;
    public short d;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(16, 0)};
        e = c0008AiArr;
        f = c0008AiArr[0];
    }

    public C2251yX() {
        super(16);
    }

    public static C2251yX d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        int i = c0294Li.b;
        NC nc = c0294Li.a;
        c0294Li.b();
        try {
            c0294Li.c(e);
            C2251yX c2251yX = new C2251yX();
            c2251yX.b = c0294Li.l(8);
            c0294Li.s(12, 2);
            c2251yX.c = nc.a.getShort(i + 12);
            c0294Li.s(14, 2);
            c2251yX.d = nc.a.getShort(i + 14);
            return c2251yX;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(f);
        r.b(this.b, 8);
        short s = this.c;
        C0141Fl c0141Fl = r.b;
        c0141Fl.b.putShort(r.a + 12, s);
        c0141Fl.b.putShort(r.a + 14, this.d);
    }
}
