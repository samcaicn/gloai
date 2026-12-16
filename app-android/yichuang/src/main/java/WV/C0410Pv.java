package WV;

import org.chromium.gfx.mojom.Rect;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Pv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0410Pv extends AbstractC1925tR {
    public static final C0008Ai[] f;
    public static final C0008Ai g;
    public Rect[] b;
    public C0725al c;
    public C1031fU d;
    public Rect[] e;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(40, 0)};
        f = c0008AiArr;
        g = c0008AiArr[0];
    }

    public C0410Pv() {
        super(40);
    }

    public static C0410Pv d(C0294Li c0294Li) {
        if (c0294Li == null) {
            return null;
        }
        c0294Li.b();
        try {
            c0294Li.c(f);
            C0410Pv c0410Pv = new C0410Pv();
            C0294Li p = c0294Li.p(8, false);
            int i = p.h(-1, 8L).b;
            c0410Pv.b = new Rect[i];
            for (int i2 = 0; i2 < i; i2++) {
                c0410Pv.b[i2] = Rect.d(AbstractC2283z1.a(i2, 8, 8, p, false));
            }
            c0410Pv.c = C0725al.d(c0294Li.p(16, false));
            c0410Pv.d = C1031fU.d(c0294Li.p(24, false));
            C0294Li p2 = c0294Li.p(32, false);
            int i3 = p2.h(-1, 8L).b;
            c0410Pv.e = new Rect[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                c0410Pv.e[i4] = Rect.d(AbstractC2283z1.a(i4, 8, 8, p2, false));
            }
            c0294Li.a();
            return c0410Pv;
        } catch (Throwable th) {
            c0294Li.a();
            throw th;
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(g);
        Rect[] rectArr = this.b;
        if (rectArr == null) {
            r.o(8, false);
        } else {
            C0167Gl p = r.p(8, rectArr.length, 8, -1);
            int i = 0;
            while (true) {
                Rect[] rectArr2 = this.b;
                if (i >= rectArr2.length) {
                    break;
                }
                p.i(rectArr2[i], (i * 8) + 8, false);
                i++;
            }
        }
        r.i(this.c, 16, false);
        r.i(this.d, 24, false);
        Rect[] rectArr3 = this.e;
        if (rectArr3 == null) {
            r.o(32, false);
            return;
        }
        C0167Gl p2 = r.p(8, rectArr3.length, 32, -1);
        int i2 = 0;
        while (true) {
            Rect[] rectArr4 = this.e;
            if (i2 < rectArr4.length) {
                p2.i(rectArr4[i2], (i2 * 8) + 8, false);
                i2++;
            } else {
                return;
            }
        }
    }
}
