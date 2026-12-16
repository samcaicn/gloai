package WV;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Kl, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0271Kl extends AbstractC0297Ll implements InterfaceC1240ij {
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(AbstractC0271Kl.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(AbstractC0271Kl.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(AbstractC0271Kl.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // WV.AbstractC2197xh
    public final void c(InterfaceC2005uh interfaceC2005uh, Runnable runnable) {
        w(runnable);
    }

    @Override // WV.AbstractC0297Ll
    public void shutdown() {
        DU.a.set(null);
        g.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            Object obj = atomicReferenceFieldUpdater.get(this);
            VS vs = AbstractC0322Ml.a;
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, vs)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                break loop0;
            } else {
                if (obj instanceof C1333kA) {
                    ((C1333kA) obj).b();
                    break;
                }
                if (obj != vs) {
                    C1333kA c1333kA = new C1333kA(8, true);
                    c1333kA.a((Runnable) obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c1333kA)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                break;
            }
        }
        do {
        } while (y() <= 0);
        System.nanoTime();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0066, code lost:
    
        r5 = n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        if (java.lang.Thread.currentThread() == r5) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0070, code lost:
    
        java.util.concurrent.locks.LockSupport.unpark(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void w(java.lang.Runnable r6) {
        /*
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = WV.AbstractC0271Kl.e
            java.lang.Object r1 = r0.get(r5)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = WV.AbstractC0271Kl.g
            int r2 = r2.get(r5)
            if (r2 == 0) goto Lf
            goto L4a
        Lf:
            if (r1 != 0) goto L20
        L11:
            r1 = 0
            boolean r1 = r0.compareAndSet(r5, r1, r6)
            if (r1 == 0) goto L19
            goto L66
        L19:
            java.lang.Object r1 = r0.get(r5)
            if (r1 == 0) goto L11
            goto L0
        L20:
            boolean r2 = r1 instanceof WV.C1333kA
            r3 = 1
            if (r2 == 0) goto L46
            r2 = r1
            WV.kA r2 = (WV.C1333kA) r2
            int r4 = r2.a(r6)
            if (r4 == 0) goto L66
            if (r4 == r3) goto L34
            r0 = 2
            if (r4 == r0) goto L4a
            goto L0
        L34:
            WV.kA r2 = r2.c()
        L38:
            boolean r3 = r0.compareAndSet(r5, r1, r2)
            if (r3 == 0) goto L3f
            goto L0
        L3f:
            java.lang.Object r3 = r0.get(r5)
            if (r3 == r1) goto L38
            goto L0
        L46:
            WV.VS r2 = WV.AbstractC0322Ml.a
            if (r1 != r2) goto L50
        L4a:
            WV.Ni r5 = WV.RunnableC0345Ni.h
            r5.w(r6)
            return
        L50:
            WV.kA r2 = new WV.kA
            r4 = 8
            r2.<init>(r4, r3)
            r3 = r1
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.a(r3)
            r2.a(r6)
        L60:
            boolean r3 = r0.compareAndSet(r5, r1, r2)
            if (r3 == 0) goto L74
        L66:
            java.lang.Thread r5 = r5.n()
            java.lang.Thread r6 = java.lang.Thread.currentThread()
            if (r6 == r5) goto L73
            java.util.concurrent.locks.LockSupport.unpark(r5)
        L73:
            return
        L74:
            java.lang.Object r3 = r0.get(r5)
            if (r3 == r1) goto L60
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.AbstractC0271Kl.w(java.lang.Runnable):void");
    }

    public final boolean x() {
        boolean z;
        R3 r3 = this.d;
        if (r3 != null) {
            z = r3.isEmpty();
        } else {
            z = true;
        }
        if (z) {
            Object obj = e.get(this);
            if (obj != null) {
                if (obj instanceof C1333kA) {
                    long j = C1333kA.f.get((C1333kA) obj);
                    if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                        return true;
                    }
                    return false;
                }
                if (obj == AbstractC0322Ml.a) {
                }
            }
            return true;
        }
        return false;
    }

    public final long y() {
        Runnable runnable;
        long j;
        if (!t()) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
                Object obj = atomicReferenceFieldUpdater.get(this);
                runnable = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof C1333kA) {
                    C1333kA c1333kA = (C1333kA) obj;
                    Object d = c1333kA.d();
                    if (d != C1333kA.g) {
                        runnable = (Runnable) d;
                        break;
                    }
                    C1333kA c = c1333kA.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                } else {
                    if (obj == AbstractC0322Ml.a) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    runnable = (Runnable) obj;
                    break loop0;
                }
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            R3 r3 = this.d;
            if (r3 == null || r3.isEmpty()) {
                j = Long.MAX_VALUE;
            } else {
                j = 0;
            }
            if (j != 0) {
                Object obj2 = e.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof C1333kA) {
                        long j2 = C1333kA.f.get((C1333kA) obj2);
                        if (((int) (1073741823 & j2)) != ((int) ((j2 & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (obj2 == AbstractC0322Ml.a) {
                        return Long.MAX_VALUE;
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }
}
