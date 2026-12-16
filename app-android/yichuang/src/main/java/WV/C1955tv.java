package WV;

import android.view.ViewGroup;
import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.mojo.bindings.DeserializationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1955tv extends AbstractC1573nw {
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
                return AbstractC1701pw.a(this.a, AbstractC2019uv.a, a, interfaceC0820cD);
            }
            return false;
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [WV.sv, WV.tR] */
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
                        NC b = a.b();
                        C0008Ai[] c0008AiArr = C1891sv.c;
                        C0294Li c0294Li = new C0294Li(b);
                        c0294Li.b();
                        try {
                            c0294Li.c(C1891sv.c);
                            ?? abstractC1925tR = new AbstractC1925tR(16);
                            abstractC1925tR.b = C0410Pv.d(c0294Li.p(8, false));
                            c0294Li.a();
                            C1572nv c1572nv = (C1572nv) this.b;
                            C0410Pv c0410Pv = abstractC1925tR.b;
                            ImeAdapterImpl imeAdapterImpl = (ImeAdapterImpl) c1572nv.a.get();
                            if (imeAdapterImpl != null) {
                                ViewGroup viewGroup = imeAdapterImpl.g.b;
                                C2006ui c2006ui = imeAdapterImpl.h;
                                c2006ui.n = c0410Pv;
                                c2006ui.m = null;
                                c2006ui.d(viewGroup);
                                return true;
                            }
                            return true;
                        } catch (Throwable th) {
                            c0294Li.a();
                            throw th;
                        }
                    }
                } else {
                    return AbstractC1701pw.b(AbstractC2019uv.a, a);
                }
            }
            return false;
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
    }
}
