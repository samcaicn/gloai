package WV;

import org.chromium.mojo.bindings.DeserializationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fF, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1016fF extends AbstractC1573nw {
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
            if (pc.b(i) && pc.b == -1) {
                return AbstractC1701pw.a(this.a, AbstractC1081gF.a, a, interfaceC0820cD);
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
                    InterfaceC1637ow interfaceC1637ow = this.b;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            NC b = a.b();
                            C0008Ai[] c0008AiArr = C0822cF.c;
                            C0294Li c0294Li = new C0294Li(b);
                            c0294Li.b();
                            try {
                                c0294Li.c(C0822cF.c);
                                C0822cF c0822cF = new C0822cF();
                                c0822cF.b = C1593oE.d(c0294Li.p(8, false));
                                c0294Li.a();
                                ((C0951eF) interfaceC1637ow).c(c0822cF.b);
                                return true;
                            } catch (Throwable th) {
                                c0294Li.a();
                                throw th;
                            }
                        }
                    } else {
                        C0887dF d = C0887dF.d(a.b());
                        ((C0951eF) interfaceC1637ow).e(d.b, d.c, d.d);
                        return true;
                    }
                } else {
                    return AbstractC1701pw.b(AbstractC1081gF.a, a);
                }
            }
            return false;
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
    }
}
