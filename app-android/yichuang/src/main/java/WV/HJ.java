package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class HJ extends AbstractC1925tR {
    public static final C0008Ai[] e;
    public static final C0008Ai f;
    public int b;
    public byte[] c;
    public int[] d;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(32, 0)};
        e = c0008AiArr;
        f = c0008AiArr[0];
    }

    public HJ() {
        super(32);
    }

    public static HJ d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(e);
            HJ hj = new HJ();
            int l = c0294Li.l(8);
            hj.b = l;
            if (l >= 0 && l <= 0) {
                hj.b = l;
                int i = 0;
                hj.c = c0294Li.e(16, 0, -1);
                hj.d = c0294Li.n(24);
                while (true) {
                    int[] iArr = hj.d;
                    if (i < iArr.length) {
                        int i2 = iArr[i];
                        if (i2 < 0 || i2 > 4) {
                            break;
                        }
                        iArr[i] = i2;
                        i++;
                    } else {
                        c0294Li.a();
                        return hj;
                    }
                }
                throw new RuntimeException("Invalid enum value.");
            }
            throw new RuntimeException("Invalid enum value.");
        } catch (Throwable th) {
            c0294Li.a();
            throw th;
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(f);
        r.b(this.b, 8);
        r.l(this.c, 16, 0, -1);
        r.m(this.d, 24);
    }
}
