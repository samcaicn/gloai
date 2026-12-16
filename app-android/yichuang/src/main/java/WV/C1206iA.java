package WV;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.iA, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C1206iA {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(C1206iA.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new C1333kA(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            C1333kA c1333kA = (C1333kA) atomicReferenceFieldUpdater.get(this);
            int a2 = c1333kA.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                if (a2 == 2) {
                    return false;
                }
            } else {
                C1333kA c = c1333kA.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, c1333kA, c) && atomicReferenceFieldUpdater.get(this) == c1333kA) {
                }
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            C1333kA c1333kA = (C1333kA) atomicReferenceFieldUpdater.get(this);
            if (c1333kA.b()) {
                return;
            }
            C1333kA c = c1333kA.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c1333kA, c) && atomicReferenceFieldUpdater.get(this) == c1333kA) {
            }
        }
    }

    public final int c() {
        C1333kA c1333kA = (C1333kA) a.get(this);
        c1333kA.getClass();
        long j = C1333kA.f.get(c1333kA);
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            C1333kA c1333kA = (C1333kA) atomicReferenceFieldUpdater.get(this);
            Object d = c1333kA.d();
            if (d != C1333kA.g) {
                return d;
            }
            C1333kA c = c1333kA.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c1333kA, c) && atomicReferenceFieldUpdater.get(this) == c1333kA) {
            }
        }
    }
}
