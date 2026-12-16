package WV;

import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1509mw {
    public final KL a(InterfaceC1637ow interfaceC1637ow, ZC zc) {
        KL kl = new KL(zc);
        CoreImpl B = zc.B();
        kl.a.e = interfaceC1637ow;
        kl.b = c(B, interfaceC1637ow);
        kl.a();
        return kl;
    }

    public final void b(InterfaceC1637ow interfaceC1637ow, C0022Aw c0022Aw) {
        a(interfaceC1637ow, c0022Aw.a.q());
    }

    public abstract AbstractC1573nw c(CoreImpl coreImpl, InterfaceC1637ow interfaceC1637ow);

    public abstract String d();
}
