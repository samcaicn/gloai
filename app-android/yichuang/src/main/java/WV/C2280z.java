package WV;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.z, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2280z extends AbstractC2024v {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public C2280z(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // WV.AbstractC2024v
    public final boolean a(C c, C2216y c2216y, C2216y c2216y2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (atomicReferenceFieldUpdater.compareAndSet(c, c2216y, c2216y2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(c) == c2216y);
        return false;
    }

    @Override // WV.AbstractC2024v
    public final boolean b(C c, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(c, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(c) == obj);
        return false;
    }

    @Override // WV.AbstractC2024v
    public final boolean c(C c, B b, B b2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(c, b, b2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(c) == b);
        return false;
    }

    @Override // WV.AbstractC2024v
    public final void d(B b, B b2) {
        this.b.lazySet(b, b2);
    }

    @Override // WV.AbstractC2024v
    public final void e(B b, Thread thread) {
        this.a.lazySet(b, thread);
    }
}
