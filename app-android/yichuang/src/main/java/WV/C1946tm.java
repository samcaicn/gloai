package WV;

import org.chromium.mojo.bindings.DeserializationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1946tm extends AbstractC1573nw {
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
                return AbstractC1701pw.a(this.a, AbstractC2010um.a, a, interfaceC0820cD);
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
                        C1882sm d = C1882sm.d(a.b());
                        C1755qm c1755qm = (C1755qm) this.b;
                        C0022Aw c0022Aw = d.b;
                        C0090Dm c0090Dm = d.c;
                        c1755qm.getClass();
                        boolean a2 = AbstractC1171he.a(AbstractC0721ah.a);
                        C2138wm c2138wm = AbstractC0038Bm.a;
                        if (a2) {
                            c2138wm.b(new C1691pm(c0090Dm), c0022Aw);
                            return true;
                        }
                        c2138wm.b(new C1627om(c0090Dm), c0022Aw);
                        return true;
                    }
                } else {
                    return AbstractC1701pw.b(AbstractC2010um.a, a);
                }
            }
            return false;
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
    }
}
