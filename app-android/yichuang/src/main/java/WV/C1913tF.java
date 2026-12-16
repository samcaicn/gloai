package WV;

import org.chromium.mojo.bindings.DeserializationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tF, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1913tF extends AbstractC1573nw {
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
                return AbstractC1701pw.a(this.a, AbstractC1977uF.a, a, interfaceC0820cD);
            }
            return false;
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
    }

    @Override // WV.InterfaceC0820cD
    public final boolean R(NC nc) {
        CO a;
        PC pc;
        int i;
        KL kl;
        C0294Li c0294Li;
        try {
            a = nc.a();
            pc = a.d;
            i = 4;
            if (!pc.a(4)) {
                i = 0;
            }
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
        if (pc.b(i)) {
            int i2 = pc.b;
            if (i2 != -2) {
                InterfaceC1637ow interfaceC1637ow = this.b;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            NC b = a.b();
                            C0008Ai[] c0008AiArr = C1785rF.b;
                            c0294Li = new C0294Li(b);
                            c0294Li.b();
                            try {
                                c0294Li.c(C1785rF.b);
                                c0294Li.a();
                                C1466mF c1466mF = ((C1594oF) interfaceC1637ow).b;
                                if (c1466mF != null) {
                                    c1466mF.h = false;
                                    c1466mF.m();
                                }
                                return true;
                            } finally {
                            }
                        }
                    } else {
                        NC b2 = a.b();
                        C0008Ai[] c0008AiArr2 = C1849sF.b;
                        c0294Li = new C0294Li(b2);
                        c0294Li.b();
                        try {
                            c0294Li.c(C1849sF.b);
                            c0294Li.a();
                            C1466mF c1466mF2 = ((C1594oF) interfaceC1637ow).b;
                            if (c1466mF2 != null) {
                                c1466mF2.h = true;
                                c1466mF2.i();
                                c1466mF2.c();
                                c1466mF2.b();
                            }
                            return true;
                        } finally {
                        }
                    }
                    System.err.println(e.toString());
                    return false;
                }
                C1722qF d = C1722qF.d(a.b());
                C1594oF c1594oF = (C1594oF) interfaceC1637ow;
                int i3 = d.b;
                C0022Aw c0022Aw = d.c;
                C1466mF c1466mF3 = c1594oF.b;
                if (c1466mF3 != null && (kl = c1466mF3.c) != null) {
                    kl.close();
                    c1466mF3.c = null;
                }
                c1594oF.b = new C1466mF(i3, c1594oF.a, c0022Aw);
                return true;
            }
            return AbstractC1701pw.b(AbstractC1977uF.a, a);
        }
        return false;
    }
}
