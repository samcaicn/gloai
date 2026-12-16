package WV;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Vx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0568Vx extends C1141hA implements InterfaceC0230Iw, InterfaceC1497mk, InterfaceC0332Mv {
    public C0672Zx d;

    @Override // WV.InterfaceC0332Mv
    public final boolean a() {
        return true;
    }

    @Override // WV.InterfaceC1497mk
    public final void b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        C0672Zx k = k();
        while (true) {
            Object v = k.v();
            if (v instanceof AbstractC0568Vx) {
                if (v == this) {
                    C2201xl c2201xl = AbstractC0738ay.g;
                    do {
                        atomicReferenceFieldUpdater2 = C0672Zx.a;
                        if (atomicReferenceFieldUpdater2.compareAndSet(k, v, c2201xl)) {
                            return;
                        }
                    } while (atomicReferenceFieldUpdater2.get(k) == v);
                } else {
                    return;
                }
            } else {
                if (!(v instanceof InterfaceC0332Mv) || ((InterfaceC0332Mv) v).e() == null) {
                    return;
                }
                while (true) {
                    Object h = h();
                    if (h instanceof VK) {
                        C1141hA c1141hA = ((VK) h).a;
                        return;
                    }
                    if (h == this) {
                        return;
                    }
                    C1141hA c1141hA2 = (C1141hA) h;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = C1141hA.c;
                    VK vk = (VK) atomicReferenceFieldUpdater3.get(c1141hA2);
                    if (vk == null) {
                        vk = new VK(c1141hA2);
                        atomicReferenceFieldUpdater3.set(c1141hA2, vk);
                    }
                    do {
                        atomicReferenceFieldUpdater = C1141hA.a;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, h, vk)) {
                            c1141hA2.f();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == h);
                }
            }
        }
    }

    @Override // WV.InterfaceC0332Mv
    public final PF e() {
        return null;
    }

    public final C0672Zx k() {
        C0672Zx c0672Zx = this.d;
        if (c0672Zx != null) {
            return c0672Zx;
        }
        RuntimeException runtimeException = new RuntimeException("lateinit property job has not been initialized");
        AbstractC1190hx.b(runtimeException, AbstractC1190hx.class.getName());
        throw runtimeException;
    }

    @Override // WV.C1141hA
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0242Ji.a(this) + "[job@" + AbstractC0242Ji.a(k()) + ']';
    }
}
