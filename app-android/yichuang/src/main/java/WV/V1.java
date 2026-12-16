package WV;

import org.chromium.mojo.bindings.DeserializationException;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class V1 extends AbstractC1573nw {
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
                    if (i2 == 2) {
                        NC b = a.b();
                        C0008Ai[] c0008AiArr = Q1.b;
                        C0294Li c0294Li = new C0294Li(b);
                        c0294Li.b();
                        try {
                            c0294Li.c(Q1.b);
                            c0294Li.a();
                            U1 u1 = (U1) this.b;
                            T1 t1 = new T1(coreImpl, interfaceC0820cD, pc.d);
                            u1.getClass();
                            AbstractC1925tR abstractC1925tR = new AbstractC1925tR(8);
                            C1381kw c1381kw = u1.a;
                            c1381kw.b.A(abstractC1925tR.c(c1381kw.a, new PC(2, 1, 0L)), new S1(t1));
                            return true;
                        } catch (Throwable th) {
                            c0294Li.a();
                            throw th;
                        }
                    }
                } else {
                    return AbstractC1701pw.a(coreImpl, W1.a, a, interfaceC0820cD);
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
        CO a;
        PC pc;
        int i;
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
                if (i2 != 3) {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            NC b = a.b();
                            C0008Ai[] c0008AiArr = N1.b;
                            c0294Li = new C0294Li(b);
                            c0294Li.b();
                            try {
                                c0294Li.c(N1.b);
                                c0294Li.a();
                                ((U1) interfaceC1637ow).c();
                                return true;
                            } finally {
                            }
                        }
                    } else {
                        NC b2 = a.b();
                        C0008Ai[] c0008AiArr2 = P1.c;
                        c0294Li = new C0294Li(b2);
                        c0294Li.b();
                        try {
                            c0294Li.c(P1.c);
                            P1 p1 = new P1();
                            p1.b = c0294Li.o(8);
                            c0294Li.a();
                            U1 u1 = (U1) interfaceC1637ow;
                            long j = p1.b;
                            u1.getClass();
                            P1 p12 = new P1();
                            p12.b = j;
                            C1381kw c1381kw = u1.a;
                            c1381kw.b.R(p12.c(c1381kw.a, new PC(0)));
                            return true;
                        } finally {
                        }
                    }
                } else {
                    NC b3 = a.b();
                    C0008Ai[] c0008AiArr3 = O1.c;
                    c0294Li = new C0294Li(b3);
                    c0294Li.b();
                    try {
                        c0294Li.c(O1.c);
                        O1 o1 = new O1();
                        o1.b = c0294Li.d(8, 0);
                        c0294Li.a();
                        U1 u12 = (U1) interfaceC1637ow;
                        boolean z = o1.b;
                        u12.getClass();
                        O1 o12 = new O1();
                        o12.b = z;
                        C1381kw c1381kw2 = u12.a;
                        c1381kw2.b.R(o12.c(c1381kw2.a, new PC(3)));
                        return true;
                    } finally {
                    }
                }
                System.err.println(e.toString());
                return false;
            }
            return AbstractC1701pw.b(W1.a, a);
        }
        return false;
    }
}
