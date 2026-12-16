package WV;

import org.chromium.mojo.bindings.DeserializationException;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kU, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1353kU extends AbstractC1573nw {
    /* JADX WARN: Type inference failed for: r9v5, types: [WV.lU, WV.tR] */
    @Override // WV.InterfaceC0885dD
    public final boolean A(NC nc, InterfaceC0820cD interfaceC0820cD) {
        int i;
        try {
            CO a = nc.a();
            PC pc = a.d;
            if (pc.a(4)) {
                i = 5;
            } else {
                i = 1;
            }
            if (pc.b(i)) {
                int i2 = pc.b;
                CoreImpl coreImpl = this.a;
                if (i2 != -1) {
                    if (i2 == 0) {
                        NC b = a.b();
                        C0008Ai[] c0008AiArr = C1417lU.c;
                        C0294Li c0294Li = new C0294Li(b);
                        c0294Li.b();
                        try {
                            c0294Li.c(C1417lU.c);
                            ?? abstractC1925tR = new AbstractC1925tR(16);
                            abstractC1925tR.b = C2127wb.d(c0294Li.p(8, false));
                            c0294Li.a();
                            ((C1161hU) this.b).b(abstractC1925tR.b, new C1545nU(coreImpl, interfaceC0820cD, pc.d));
                            return true;
                        } catch (Throwable th) {
                            c0294Li.a();
                            throw th;
                        }
                    }
                } else {
                    return AbstractC1701pw.a(coreImpl, AbstractC1609oU.a, a, interfaceC0820cD);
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
            if (pc.b(i) && pc.b == -2) {
                return AbstractC1701pw.b(AbstractC1609oU.a, a);
            }
            return false;
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
    }
}
