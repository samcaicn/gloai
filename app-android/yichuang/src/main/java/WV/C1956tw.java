package WV;

import org.chromium.mojo.bindings.DeserializationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1956tw extends AbstractC1573nw {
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
                return AbstractC1701pw.a(this.a, AbstractC2020uw.a, a, interfaceC0820cD);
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
                        C1892sw d = C1892sw.d(a.b());
                        C2340zw c2340zw = (C2340zw) this.b;
                        String str = d.b;
                        ZC zc = d.c;
                        C2276yw c2276yw = (C2276yw) c2340zw.a.get(str);
                        if (c2276yw != null) {
                            InterfaceC1637ow a2 = c2276yw.b.a();
                            if (a2 == null) {
                                zc.close();
                                return true;
                            }
                            c2276yw.a.a(a2, zc);
                            return true;
                        }
                        return true;
                    }
                } else {
                    return AbstractC1701pw.b(AbstractC2020uw.a, a);
                }
            }
            return false;
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
    }
}
