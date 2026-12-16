package WV;

import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class IL implements InterfaceC0820cD {
    public final /* synthetic */ KL a;

    public IL(KL kl) {
        this.a = kl;
    }

    @Override // WV.InterfaceC0820cD
    public final boolean R(NC nc) {
        KL kl = this.a;
        kl.getClass();
        PC pc = nc.a().d;
        if (pc.a(1)) {
            AbstractC1573nw abstractC1573nw = kl.b;
            if (abstractC1573nw != null) {
                return abstractC1573nw.A(nc, new JL(kl));
            }
            kl.close();
            return false;
        }
        if (pc.a(2)) {
            long j = pc.d;
            HashMap hashMap = kl.d;
            InterfaceC0820cD interfaceC0820cD = (InterfaceC0820cD) hashMap.get(Long.valueOf(j));
            if (interfaceC0820cD != null) {
                hashMap.remove(Long.valueOf(j));
                return interfaceC0820cD.R(nc);
            }
        } else {
            AbstractC1573nw abstractC1573nw2 = kl.b;
            if (abstractC1573nw2 != null) {
                return abstractC1573nw2.R(nc);
            }
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AbstractC1573nw abstractC1573nw = this.a.b;
        if (abstractC1573nw != null) {
            abstractC1573nw.close();
        }
    }
}
