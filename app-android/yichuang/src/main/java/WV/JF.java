package WV;

import java.util.ArrayList;
import org.chromium.mojo.bindings.DeserializationException;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JF extends AbstractC1573nw {
    /* JADX WARN: Type inference failed for: r13v11, types: [WV.tR, WV.HF] */
    @Override // WV.InterfaceC0885dD
    public final boolean A(NC nc, InterfaceC0820cD interfaceC0820cD) {
        CO a;
        PC pc;
        int i;
        C0294Li c0294Li;
        try {
            a = nc.a();
            pc = a.d;
            if (pc.a(4)) {
                i = 5;
            } else {
                i = 1;
            }
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
        if (pc.b(i)) {
            int i2 = pc.b;
            CoreImpl coreImpl = this.a;
            if (i2 != -1) {
                InterfaceC1637ow interfaceC1637ow = this.b;
                if (i2 != 1) {
                    if (i2 != 3) {
                        if (i2 == 5) {
                            NC b = a.b();
                            C0008Ai[] c0008AiArr = HF.c;
                            c0294Li = new C0294Li(b);
                            c0294Li.b();
                            try {
                                c0294Li.c(HF.c);
                                ?? abstractC1925tR = new AbstractC1925tR(16);
                                abstractC1925tR.b = c0294Li.l(8);
                                c0294Li.a();
                                C1466mF c1466mF = (C1466mF) interfaceC1637ow;
                                int i3 = abstractC1925tR.b;
                                DF df = new DF(coreImpl, interfaceC0820cD, pc.d, 2);
                                C1593oE e2 = c1466mF.e();
                                if (e2 != null) {
                                    df.a(e2);
                                } else {
                                    Integer valueOf = Integer.valueOf(i3);
                                    ArrayList arrayList = c1466mF.n;
                                    if (arrayList.contains(valueOf)) {
                                        df.a(C1466mF.h(2, "Cannot start because the received scan request is duplicate."));
                                    } else {
                                        arrayList.add(Integer.valueOf(i3));
                                        df.a(null);
                                        c1466mF.m();
                                        c1466mF.y();
                                    }
                                }
                                return true;
                            } finally {
                            }
                        }
                    } else {
                        NC b2 = a.b();
                        C0008Ai[] c0008AiArr2 = BF.b;
                        c0294Li = new C0294Li(b2);
                        c0294Li.b();
                        try {
                            c0294Li.c(BF.b);
                            c0294Li.a();
                            ((C1466mF) interfaceC1637ow).s(new DF(coreImpl, interfaceC0820cD, pc.d, 0));
                            return true;
                        } finally {
                        }
                    }
                    System.err.println(e.toString());
                    return false;
                }
                EF d = EF.d(a.b());
                ((C1466mF) interfaceC1637ow).z(d.b, d.c, new DF(coreImpl, interfaceC0820cD, pc.d, 1));
                return true;
            }
            return AbstractC1701pw.a(coreImpl, KF.a, a, interfaceC0820cD);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r6v14, types: [WV.AF, WV.tR] */
    @Override // WV.InterfaceC0820cD
    public final boolean R(NC nc) {
        CO a;
        PC pc;
        int i;
        C0294Li c0294Li;
        try {
            a = nc.a();
            pc = a.d;
            if (pc.a(4)) {
                i = 4;
            } else {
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
                    if (i2 != 2) {
                        if (i2 != 4) {
                            if (i2 == 6) {
                                NC b = a.b();
                                C0008Ai[] c0008AiArr = AF.c;
                                c0294Li = new C0294Li(b);
                                c0294Li.b();
                                try {
                                    c0294Li.c(AF.c);
                                    ?? abstractC1925tR = new AbstractC1925tR(16);
                                    abstractC1925tR.b = c0294Li.l(8);
                                    c0294Li.a();
                                    C1466mF c1466mF = (C1466mF) interfaceC1637ow;
                                    int i3 = abstractC1925tR.b;
                                    Integer valueOf = Integer.valueOf(i3);
                                    ArrayList arrayList = c1466mF.n;
                                    if (arrayList.contains(valueOf)) {
                                        arrayList.remove(arrayList.indexOf(Integer.valueOf(i3)));
                                        c1466mF.k();
                                    }
                                    return true;
                                } finally {
                                }
                            }
                        } else {
                            NC b2 = a.b();
                            C0008Ai[] c0008AiArr2 = C2233yF.b;
                            c0294Li = new C0294Li(b2);
                            c0294Li.b();
                            try {
                                c0294Li.c(C2233yF.b);
                                c0294Li.a();
                                ((C1466mF) interfaceC1637ow).b();
                                return true;
                            } finally {
                            }
                        }
                    } else {
                        NC b3 = a.b();
                        C0008Ai[] c0008AiArr3 = C2297zF.b;
                        c0294Li = new C0294Li(b3);
                        c0294Li.b();
                        try {
                            c0294Li.c(C2297zF.b);
                            c0294Li.a();
                            ((C1466mF) interfaceC1637ow).c();
                            return true;
                        } finally {
                        }
                    }
                    System.err.println(e.toString());
                    return false;
                }
                ((C1466mF) interfaceC1637ow).m = GF.d(a.b()).b;
                return true;
            }
            return AbstractC1701pw.b(KF.a, a);
        }
        return false;
    }
}
