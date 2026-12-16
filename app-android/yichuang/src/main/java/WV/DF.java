package WV;

import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DF {
    public final /* synthetic */ int a;
    public final CoreImpl b;
    public final InterfaceC0820cD c;
    public final long d;

    public /* synthetic */ DF(CoreImpl coreImpl, InterfaceC0820cD interfaceC0820cD, long j, int i) {
        this.a = i;
        this.b = coreImpl;
        this.c = interfaceC0820cD;
        this.d = j;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [WV.CF, WV.tR] */
    /* JADX WARN: Type inference failed for: r0v2, types: [WV.tR, WV.FF] */
    /* JADX WARN: Type inference failed for: r0v3, types: [WV.tR, WV.IF] */
    public final void a(C1593oE c1593oE) {
        switch (this.a) {
            case 0:
                ?? abstractC1925tR = new AbstractC1925tR(16);
                abstractC1925tR.b = c1593oE;
                this.c.R(abstractC1925tR.c(this.b, new PC(3, 2, this.d)));
                return;
            case 1:
                ?? abstractC1925tR2 = new AbstractC1925tR(16);
                abstractC1925tR2.b = c1593oE;
                this.c.R(abstractC1925tR2.c(this.b, new PC(1, 2, this.d)));
                return;
            default:
                ?? abstractC1925tR3 = new AbstractC1925tR(16);
                abstractC1925tR3.b = c1593oE;
                this.c.R(abstractC1925tR3.c(this.b, new PC(5, 2, this.d)));
                return;
        }
    }
}
