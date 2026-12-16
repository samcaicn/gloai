package WV;

import org.chromium.mojo.bindings.DeserializationException;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.la, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1423la extends AbstractC1573nw {
    /* JADX WARN: Type inference failed for: r10v1, types: [WV.ja, WV.tR] */
    @Override // WV.InterfaceC0885dD
    public final boolean A(NC nc, InterfaceC0820cD interfaceC0820cD) {
        int i = 5;
        try {
            CO a = nc.a();
            PC pc = a.d;
            if (!pc.a(4)) {
                i = 1;
            }
            if (pc.b(i)) {
                int i2 = pc.b;
                CoreImpl coreImpl = this.a;
                if (i2 != -1) {
                    if (i2 == 1) {
                        NC b = a.b();
                        C0008Ai[] c0008AiArr = C1232ia.b;
                        C0294Li c0294Li = new C0294Li(b);
                        c0294Li.b();
                        try {
                            c0294Li.c(C1232ia.b);
                            c0294Li.a();
                            C1037fa c1037fa = (C1037fa) this.b;
                            C1359ka c1359ka = new C1359ka(coreImpl, interfaceC0820cD, pc.d);
                            c1037fa.getClass();
                            ?? abstractC1925tR = new AbstractC1925tR(16);
                            abstractC1925tR.b = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 13};
                            c1359ka.b.R(abstractC1925tR.c(c1359ka.a, new PC(1, 2, c1359ka.c)));
                            return true;
                        } catch (Throwable th) {
                            c0294Li.a();
                            throw th;
                        }
                    }
                } else {
                    return AbstractC1701pw.a(coreImpl, AbstractC1487ma.a, a, interfaceC0820cD);
                }
            }
            return false;
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
    }

    @Override // WV.InterfaceC0820cD
    public final boolean R(NC nc) {
        try {
            CO a = nc.a();
            PC pc = a.d;
            int i = 4;
            if (!pc.a(4)) {
                i = 0;
            }
            if (pc.b(i)) {
                int i2 = pc.b;
                if (i2 != -2) {
                    if (i2 == 0) {
                        C1167ha d = C1167ha.d(a.b());
                        ((C1037fa) this.b).b(d.b, d.c);
                        return true;
                    }
                } else {
                    return AbstractC1701pw.b(AbstractC1487ma.a, a);
                }
            }
            return false;
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
    }
}
