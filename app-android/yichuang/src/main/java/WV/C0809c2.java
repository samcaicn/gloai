package WV;

import org.chromium.content.browser.androidoverlay.AndroidOverlayProviderImpl;
import org.chromium.content.browser.androidoverlay.DialogOverlayImpl;
import org.chromium.mojo.bindings.DeserializationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.c2, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0809c2 extends AbstractC1573nw {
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
                return AbstractC1701pw.a(this.a, AbstractC0874d2.a, a, interfaceC0820cD);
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
                        C0745b2 d = C0745b2.d(a.b());
                        AndroidOverlayProviderImpl androidOverlayProviderImpl = (AndroidOverlayProviderImpl) this.b;
                        C0022Aw c0022Aw = d.b;
                        U1 u1 = d.c;
                        X1 x1 = d.d;
                        int i3 = androidOverlayProviderImpl.a;
                        if (i3 >= 1) {
                            u1.c();
                            u1.close();
                            return true;
                        }
                        androidOverlayProviderImpl.a = i3 + 1;
                        AbstractC1133h2.a.b(new DialogOverlayImpl(u1, x1, androidOverlayProviderImpl.b), c0022Aw);
                        return true;
                    }
                } else {
                    return AbstractC1701pw.b(AbstractC0874d2.a, a);
                }
            }
            return false;
        } catch (DeserializationException e) {
            System.err.println(e.toString());
            return false;
        }
    }
}
