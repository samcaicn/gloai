package WV;

import android.util.Log;
import org.chromium.mojo.bindings.DeserializationException;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ib, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1233ib extends AbstractC1573nw {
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
                        C0008Ai[] c0008AiArr = C1038fb.b;
                        C0294Li c0294Li = new C0294Li(b);
                        c0294Li.b();
                        try {
                            c0294Li.c(C1038fb.b);
                            c0294Li.a();
                            C0909db c0909db = (C0909db) this.b;
                            C1168hb c1168hb = new C1168hb(coreImpl, interfaceC0820cD, pc.d);
                            if (c0909db.b != null) {
                                Log.e("cr_BatteryMonitorImpl", "Overlapped call to queryNextStatus!");
                                c0909db.b();
                            } else {
                                c0909db.b = c1168hb;
                                if (c0909db.d) {
                                    c1168hb.a(c0909db.c);
                                    c0909db.b = null;
                                    c0909db.d = false;
                                }
                            }
                            return true;
                        } catch (Throwable th) {
                            c0294Li.a();
                            throw th;
                        }
                    }
                } else {
                    return AbstractC1701pw.a(coreImpl, AbstractC1296jb.a, a, interfaceC0820cD);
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
                return AbstractC1701pw.b(AbstractC1296jb.a, a);
            }
            return false;
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
    }
}
