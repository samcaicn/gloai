package WV;

import org.chromium.mojo.bindings.DeserializationException;
import org.chromium.mojo.system.impl.CoreImpl;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.m5, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1456m5 extends AbstractC1573nw {
    /* JADX WARN: Type inference failed for: r0v13, types: [WV.Z4, WV.tR] */
    /* JADX WARN: Type inference failed for: r0v29, types: [WV.k5, WV.tR] */
    /* JADX WARN: Type inference failed for: r0v30, types: [WV.l5, WV.tR] */
    /* JADX WARN: Type inference failed for: r0v8, types: [WV.i5, WV.tR] */
    @Override // WV.InterfaceC0885dD
    public final boolean A(NC nc, InterfaceC0820cD interfaceC0820cD) {
        CO a;
        PC pc;
        int i;
        C0294Li c0294Li;
        int i2 = 2;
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
            int i3 = pc.b;
            InterfaceC1637ow interfaceC1637ow = this.b;
            CoreImpl coreImpl = this.a;
            switch (i3) {
                case -1:
                    return AbstractC1701pw.a(coreImpl, AbstractC1520n5.a, a, interfaceC0820cD);
                case 0:
                    NC b = a.b();
                    C0008Ai[] c0008AiArr = C1201i5.c;
                    c0294Li = new C0294Li(b);
                    c0294Li.b();
                    try {
                        c0294Li.c(C1201i5.c);
                        ?? abstractC1925tR = new AbstractC1925tR(16);
                        abstractC1925tR.b = GJ.d(c0294Li.p(8, false));
                        c0294Li.a();
                        ((V4) interfaceC1637ow).s(abstractC1925tR.b, new C0748b5(coreImpl, interfaceC0820cD, pc.d, 4));
                        return true;
                    } finally {
                    }
                case 1:
                    NC b2 = a.b();
                    C0008Ai[] c0008AiArr2 = Z4.c;
                    c0294Li = new C0294Li(b2);
                    c0294Li.b();
                    try {
                        c0294Li.c(Z4.c);
                        ?? abstractC1925tR2 = new AbstractC1925tR(16);
                        abstractC1925tR2.b = KJ.d(c0294Li.p(8, false));
                        c0294Li.a();
                        ((V4) interfaceC1637ow).i(abstractC1925tR2.b, new C0748b5(coreImpl, interfaceC0820cD, pc.d, 0));
                        return true;
                    } finally {
                    }
                case 2:
                    NC b3 = a.b();
                    C0008Ai[] c0008AiArr3 = C1071g5.b;
                    c0294Li = new C0294Li(b3);
                    c0294Li.b();
                    try {
                        c0294Li.c(C1071g5.b);
                        c0294Li.a();
                        ((V4) interfaceC1637ow).n(new C0748b5(coreImpl, interfaceC0820cD, pc.d, 3));
                        return true;
                    } finally {
                    }
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    NC b4 = a.b();
                    C0008Ai[] c0008AiArr4 = C0941e5.b;
                    c0294Li = new C0294Li(b4);
                    c0294Li.b();
                    try {
                        c0294Li.c(C0941e5.b);
                        c0294Li.a();
                        V4 v4 = (V4) interfaceC1637ow;
                        C0748b5 c0748b5 = new C0748b5(coreImpl, interfaceC0820cD, pc.d, 2);
                        if (!v4.c()) {
                            c0748b5.b(false);
                        } else {
                            v4.m().j(new Q4(i2, c0748b5));
                        }
                        return true;
                    } finally {
                    }
                case 4:
                    NC b5 = a.b();
                    C0008Ai[] c0008AiArr5 = C1328k5.c;
                    c0294Li = new C0294Li(b5);
                    c0294Li.b();
                    try {
                        c0294Li.c(C1328k5.c);
                        new AbstractC1925tR(16).b = JJ.d(c0294Li.p(8, false));
                        c0294Li.a();
                        C0748b5 c0748b52 = new C0748b5(coreImpl, interfaceC0820cD, pc.d, 5);
                        ((V4) interfaceC1637ow).getClass();
                        ?? abstractC1925tR3 = new AbstractC1925tR(24);
                        abstractC1925tR3.b = 5;
                        c0748b52.c.R(abstractC1925tR3.c(c0748b52.b, new PC(4, 2, c0748b52.d)));
                        return true;
                    } finally {
                    }
                case 5:
                    NC b6 = a.b();
                    C0008Ai[] c0008AiArr6 = C0812c5.b;
                    c0294Li = new C0294Li(b6);
                    c0294Li.b();
                    try {
                        c0294Li.c(C0812c5.b);
                        c0294Li.a();
                        ((V4) interfaceC1637ow).k(new C0748b5(coreImpl, interfaceC0820cD, pc.d, 1));
                        return true;
                    } finally {
                    }
            }
            System.err.println(e.toString());
            return false;
        }
        return false;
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
                    if (i2 == 6) {
                        NC b = a.b();
                        C0008Ai[] c0008AiArr = Y4.b;
                        C0294Li c0294Li = new C0294Li(b);
                        c0294Li.b();
                        try {
                            c0294Li.c(Y4.b);
                            c0294Li.a();
                            ((V4) this.b).b();
                            return true;
                        } catch (Throwable th) {
                            c0294Li.a();
                            throw th;
                        }
                    }
                } else {
                    return AbstractC1701pw.b(AbstractC1520n5.a, a);
                }
            }
            return false;
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
    }
}
