package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Tl, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0504Tl implements InterfaceC0876d4 {
    public final /* synthetic */ ExecutorC0556Vl a;
    public final /* synthetic */ InterfaceC0876d4 b;

    public C0504Tl(ExecutorC0556Vl executorC0556Vl, InterfaceC0876d4 interfaceC0876d4) {
        this.a = executorC0556Vl;
        this.b = interfaceC0876d4;
    }

    @Override // WV.InterfaceC0876d4
    public final InterfaceFutureC1704pz call() {
        int i = ExecutorC0556Vl.e;
        if (!this.a.compareAndSet(EnumC0530Ul.a, EnumC0530Ul.c)) {
            com.google.common.util.concurrent.r rVar = com.google.common.util.concurrent.r.e;
            if (rVar != null) {
                return rVar;
            }
            return new com.google.common.util.concurrent.r();
        }
        return this.b.call();
    }

    public final String toString() {
        return this.b.toString();
    }
}
