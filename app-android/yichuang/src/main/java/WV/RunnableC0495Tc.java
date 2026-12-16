package WV;

import java.util.ArrayDeque;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Tc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0495Tc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C1809rd b;
    public final /* synthetic */ C0521Uc c;

    public /* synthetic */ RunnableC0495Tc(C0521Uc c0521Uc, C1809rd c1809rd, int i) {
        this.a = i;
        this.b = c1809rd;
        this.c = c0521Uc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RunnableC0081Dd runnableC0081Dd;
        switch (this.a) {
            case 0:
                this.c.a.a(this.b);
                return;
            case 1:
                this.c.a.b(this.b);
                return;
            default:
                AbstractC0651Zc abstractC0651Zc = this.c.b;
                abstractC0651Zc.c(this.b);
                ArrayDeque arrayDeque = abstractC0651Zc.b;
                if (!arrayDeque.isEmpty()) {
                    ((Runnable) arrayDeque.remove()).run();
                    if (!arrayDeque.isEmpty() && (runnableC0081Dd = abstractC0651Zc.a) != null) {
                        runnableC0081Dd.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
