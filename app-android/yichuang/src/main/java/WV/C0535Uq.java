package WV;

import java.util.concurrent.ExecutionException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Uq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0535Uq implements InterfaceC0509Tq {
    public final /* synthetic */ C2183xT a;
    public final /* synthetic */ InterfaceFutureC1704pz b;
    public final /* synthetic */ C0054Cc c;

    public C0535Uq(C2183xT c2183xT, InterfaceFutureC1704pz interfaceFutureC1704pz, C0054Cc c0054Cc) {
        this.a = c2183xT;
        this.b = interfaceFutureC1704pz;
        this.c = c0054Cc;
    }

    @Override // WV.InterfaceC0509Tq
    public final void b(Object obj) {
        this.a.b(obj);
    }

    @Override // WV.InterfaceC0509Tq
    public final void c(Throwable th) {
        if (this.b.isCancelled()) {
            this.c.a.a.n(null);
            return;
        }
        boolean z = th instanceof Exception;
        C2183xT c2183xT = this.a;
        if (z) {
            c2183xT.a((Exception) th);
        } else {
            c2183xT.a(new ExecutionException(th));
        }
    }
}
