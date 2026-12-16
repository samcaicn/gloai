package org.chromium.services.device;

import WV.AbstractC0122Es;
import WV.AbstractC1296jb;
import WV.AbstractC1430lh;
import WV.AbstractC1977uF;
import WV.C0844cb;
import WV.C1658pF;
import WV.C2340zw;
import org.chromium.device.nfc.NfcDelegate;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class InterfaceRegistrar {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [WV.qw, WV.nF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [WV.aD, WV.Es] */
    public static void createInterfaceRegistryForContext(long j, NfcDelegate nfcDelegate) {
        CoreImpl coreImpl = AbstractC1430lh.a;
        coreImpl.getClass();
        C2340zw c = C2340zw.c(new AbstractC0122Es(new AbstractC0122Es(coreImpl, j)));
        c.b(AbstractC1296jb.a, new C0844cb());
        C1658pF c1658pF = AbstractC1977uF.a;
        ?? obj = new Object();
        obj.a = nfcDelegate;
        c.b(c1658pF, obj);
    }
}
