package WV;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Xl, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0608Xl {
    public final AtomicReference a = new AtomicReference(C2147wv.b);
    public C0582Wl b = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [WV.pz, java.lang.Object, WV.jW, java.lang.Runnable, com.google.common.util.concurrent.m] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.common.util.concurrent.t, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [WV.Vl, java.util.concurrent.Executor, java.util.concurrent.atomic.AtomicReference] */
    public final InterfaceFutureC1704pz a(InterfaceC0876d4 interfaceC0876d4, Executor executor) {
        final ?? atomicReference = new AtomicReference(EnumC0530Ul.a);
        atomicReference.b = executor;
        atomicReference.a = this;
        C0504Tl c0504Tl = new C0504Tl(atomicReference, interfaceC0876d4);
        final ?? obj = new Object();
        final InterfaceFutureC1704pz interfaceFutureC1704pz = (InterfaceFutureC1704pz) this.a.getAndSet(obj);
        final ?? obj2 = new Object();
        obj2.e = new C1228iW(obj2, c0504Tl);
        interfaceFutureC1704pz.a(obj2, atomicReference);
        final InterfaceFutureC1704pz c = AbstractC0587Wq.c(obj2);
        Runnable runnable = new Runnable() { // from class: WV.Sl
            @Override // java.lang.Runnable
            public final void run() {
                RunnableFutureC1291jW runnableFutureC1291jW = RunnableFutureC1291jW.this;
                if (runnableFutureC1291jW.isDone()) {
                    obj.w(interfaceFutureC1704pz);
                    return;
                }
                if (c.isCancelled()) {
                    int i = ExecutorC0556Vl.e;
                    if (atomicReference.compareAndSet(EnumC0530Ul.a, EnumC0530Ul.b)) {
                        runnableFutureC1291jW.cancel(false);
                    }
                }
            }
        };
        EnumC0295Lj enumC0295Lj = EnumC0295Lj.a;
        c.a(runnable, enumC0295Lj);
        obj2.a(runnable, enumC0295Lj);
        return c;
    }
}
