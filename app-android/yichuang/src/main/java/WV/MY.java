package WV;

import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MY {
    public final NY a;
    public final KY b;
    public final AbstractC0851ci c;
    public final C0707aT d = new Object();

    /* JADX WARN: Type inference failed for: r1v1, types: [WV.aT, java.lang.Object] */
    public MY(NY ny, KY ky, AbstractC0851ci abstractC0851ci) {
        this.a = ny;
        this.b = ky;
        this.c = abstractC0851ci;
    }

    public final GY a(C1491me c1491me, String str) {
        GY gy;
        boolean isInstance;
        GY a;
        C0895dN c0895dN;
        C0569Vy c0569Vy;
        synchronized (this.d) {
            try {
                gy = (GY) this.a.a.get(str);
                Map map = C1491me.b;
                Class cls = c1491me.a;
                Integer num = (Integer) map.get(cls);
                if (num != null) {
                    isInstance = AbstractC2058vW.b(num.intValue(), gy);
                } else {
                    if (cls.isPrimitive()) {
                        cls = AbstractC1383ky.a(CK.a(cls));
                    }
                    isInstance = cls.isInstance(gy);
                }
                if (isInstance) {
                    KY ky = this.b;
                    if ((ky instanceof C0895dN) && (c0569Vy = (c0895dN = (C0895dN) ky).d) != null) {
                        AbstractC0232Iy.a(gy, c0895dN.e, c0569Vy);
                    }
                } else {
                    C1080gE c1080gE = new C1080gE(this.c);
                    c1080gE.a(LY.b, str);
                    KY ky2 = this.b;
                    try {
                        try {
                            a = ky2.b(c1491me, c1080gE);
                        } catch (AbstractMethodError unused) {
                            a = ky2.a(c1491me.a());
                        }
                    } catch (AbstractMethodError unused2) {
                        a = ky2.c(c1491me.a(), c1080gE);
                    }
                    gy = a;
                    GY gy2 = (GY) this.a.a.put(str, gy);
                    if (gy2 != null) {
                        gy2.a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gy;
    }
}
