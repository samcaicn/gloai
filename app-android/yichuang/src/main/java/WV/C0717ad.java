package WV;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ad, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0717ad extends AbstractC0464Rx {
    public final C2320zc e;

    public C0717ad(C2320zc c2320zc) {
        this.e = c2320zc;
    }

    @Override // WV.InterfaceC0230Iw
    public final void d(Throwable th) {
        C0672Zx k = k();
        C2320zc c2320zc = this.e;
        c2320zc.getClass();
        CancellationException s = k.s();
        if (c2320zc.o()) {
            C0658Zj c0658Zj = (C0658Zj) c2320zc.d;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0658Zj.h;
                Object obj = atomicReferenceFieldUpdater.get(c0658Zj);
                VS vs = AbstractC0724ak.b;
                if (AbstractC1190hx.a(obj, vs)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(c0658Zj, vs, s)) {
                        if (atomicReferenceFieldUpdater.get(c0658Zj) != vs) {
                            break;
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c0658Zj, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(c0658Zj) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
            }
        }
        c2320zc.j(s);
        if (!c2320zc.o()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C2320zc.h;
            InterfaceC1497mk interfaceC1497mk = (InterfaceC1497mk) atomicReferenceFieldUpdater2.get(c2320zc);
            if (interfaceC1497mk != null) {
                interfaceC1497mk.b();
                atomicReferenceFieldUpdater2.set(c2320zc, QF.a);
            }
        }
    }
}
