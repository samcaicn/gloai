package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fU, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1031fU extends AbstractC1925tR {
    public static final C0008Ai[] c;
    public static final C0008Ai d;
    public IP b;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(16, 0)};
        c = c0008AiArr;
        d = c0008AiArr[0];
    }

    public C1031fU() {
        super(16);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [WV.IP, WV.tR] */
    public static C1031fU d(C0294Li c0294Li) {
        IP ip = null;
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(c);
            C1031fU c1031fU = new C1031fU();
            C0294Li p = c0294Li.p(8, false);
            C0008Ai[] c0008AiArr = IP.c;
            if (p != null) {
                p.b();
                try {
                    p.c(IP.c);
                    ?? abstractC1925tR = new AbstractC1925tR(16);
                    abstractC1925tR.b = p.l(8);
                } finally {
                    p.a();
                }
            }
            c1031fU.b = ip;
            return c1031fU;
        } finally {
            c0294Li.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        c0167Gl.r(d).i(this.b, 8, false);
    }
}
