package WV;

import java.util.concurrent.ExecutionException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Vq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0561Vq implements Runnable {
    public final /* synthetic */ int a = 1;
    public InterfaceFutureC1704pz b;
    public Object c;

    public /* synthetic */ RunnableC0561Vq() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable b;
        switch (this.a) {
            case 0:
                InterfaceFutureC1704pz interfaceFutureC1704pz = this.b;
                boolean z = interfaceFutureC1704pz instanceof AbstractC0385Ow;
                InterfaceC0509Tq interfaceC0509Tq = (InterfaceC0509Tq) this.c;
                if (z && (b = ((AbstractC0385Ow) interfaceFutureC1704pz).b()) != null) {
                    interfaceC0509Tq.c(b);
                    return;
                }
                try {
                    interfaceFutureC1704pz.isDone();
                    interfaceC0509Tq.b(KW.a(interfaceFutureC1704pz));
                    return;
                } catch (ExecutionException e) {
                    interfaceC0509Tq.c(e.getCause());
                    return;
                } catch (Throwable th) {
                    interfaceC0509Tq.c(th);
                    return;
                }
            default:
                InterfaceFutureC1704pz interfaceFutureC1704pz2 = this.b;
                com.google.common.util.concurrent.m mVar = (com.google.common.util.concurrent.m) this.c;
                if (interfaceFutureC1704pz2 instanceof com.google.common.util.concurrent.m) {
                    ((com.google.common.util.concurrent.m) interfaceFutureC1704pz2).r(mVar);
                } else if (interfaceFutureC1704pz2 != null && interfaceFutureC1704pz2.isCancelled() && mVar != null) {
                    mVar.cancel(false);
                }
                this.b = null;
                this.c = null;
                return;
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                ZD zd = new ZD(RunnableC0561Vq.class.getSimpleName());
                ZD zd2 = new ZD();
                ((ZD) zd.d).c = zd2;
                zd.d = zd2;
                zd2.d = (InterfaceC0509Tq) this.c;
                return zd.toString();
            default:
                return super.toString();
        }
    }

    public RunnableC0561Vq(InterfaceFutureC1704pz interfaceFutureC1704pz, InterfaceC0509Tq interfaceC0509Tq) {
        this.b = interfaceFutureC1704pz;
        this.c = interfaceC0509Tq;
    }
}
