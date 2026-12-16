package WV;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kA, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1333kA {
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(C1333kA.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(C1333kA.class, "_state$volatile");
    public static final VS g = new VS("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;

    public C1333kA(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 <= 1073741823) {
            if ((i & i2) == 0) {
                return;
            } else {
                throw new IllegalStateException("Check failed.");
            }
        }
        throw new IllegalStateException("Check failed.");
    }

    public final int a(Runnable runnable) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                if ((2305843009213693952L & j) != 0) {
                    return 2;
                }
                return 1;
            }
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.c;
            if (((i2 + 2) & i3) != (i & i3)) {
                AtomicReferenceArray atomicReferenceArray = this.d;
                if (!this.b && atomicReferenceArray.get(i2 & i3) != null) {
                    int i4 = this.a;
                    if (i4 < 1024 || ((i2 - i) & 1073741823) > (i4 >> 1)) {
                        return 1;
                    }
                } else {
                    C1333kA c1333kA = this;
                    if (atomicLongFieldUpdater.compareAndSet(c1333kA, j, ((-1152921503533105153L) & j) | (((i2 + 1) & 1073741823) << 30))) {
                        atomicReferenceArray.set(i2 & i3, runnable);
                        C1333kA c1333kA2 = c1333kA;
                        while ((atomicLongFieldUpdater.get(c1333kA2) & 1152921504606846976L) != 0) {
                            c1333kA2 = c1333kA2.c();
                            AtomicReferenceArray atomicReferenceArray2 = c1333kA2.d;
                            int i5 = c1333kA2.c & i2;
                            Object obj = atomicReferenceArray2.get(i5);
                            if ((obj instanceof C1269jA) && ((C1269jA) obj).a == i2) {
                                atomicReferenceArray2.set(i5, runnable);
                            } else {
                                c1333kA2 = null;
                            }
                            if (c1333kA2 == null) {
                                return 0;
                            }
                        }
                        return 0;
                    }
                    this = c1333kA;
                }
            } else {
                return 1;
            }
        }
    }

    public final boolean b() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
            C1333kA c1333kA = this;
            if (atomicLongFieldUpdater.compareAndSet(c1333kA, j, 2305843009213693952L | j)) {
                return true;
            }
            this = c1333kA;
        }
    }

    public final C1333kA c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        C1333kA c1333kA;
        while (true) {
            atomicLongFieldUpdater = f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                c1333kA = this;
                break;
            }
            long j2 = 1152921504606846976L | j;
            c1333kA = this;
            if (atomicLongFieldUpdater.compareAndSet(c1333kA, j, j2)) {
                j = j2;
                break;
            }
            this = c1333kA;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            C1333kA c1333kA2 = (C1333kA) atomicReferenceFieldUpdater.get(c1333kA);
            if (c1333kA2 != null) {
                return c1333kA2;
            }
            C1333kA c1333kA3 = new C1333kA(c1333kA.a * 2, c1333kA.b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = c1333kA.c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object obj = c1333kA.d.get(i4);
                if (obj == null) {
                    obj = new C1269jA(i);
                }
                c1333kA3.d.set(c1333kA3.c & i, obj);
                i++;
            }
            atomicLongFieldUpdater.set(c1333kA3, (-1152921504606846977L) & j);
            while (!atomicReferenceFieldUpdater.compareAndSet(c1333kA, null, c1333kA3) && atomicReferenceFieldUpdater.get(c1333kA) == null) {
            }
        }
    }

    public final Object d() {
        C1333kA c1333kA = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(c1333kA);
            if ((j & 1152921504606846976L) != 0) {
                return g;
            }
            int i = (int) (j & 1073741823);
            int i2 = c1333kA.c;
            int i3 = ((int) ((1152921503533105152L & j) >> 30)) & i2;
            int i4 = i2 & i;
            if (i3 == i4) {
                break;
            }
            AtomicReferenceArray atomicReferenceArray = c1333kA.d;
            Object obj = atomicReferenceArray.get(i4);
            boolean z = c1333kA.b;
            if (obj == null) {
                if (z) {
                    break;
                }
            } else {
                if (obj instanceof C1269jA) {
                    break;
                }
                long j2 = (i + 1) & 1073741823;
                if (atomicLongFieldUpdater.compareAndSet(c1333kA, j, (j & (-1073741824)) | j2)) {
                    atomicReferenceArray.set(i4, null);
                    return obj;
                }
                c1333kA = this;
                if (z) {
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f;
                        long j3 = atomicLongFieldUpdater2.get(c1333kA);
                        int i5 = (int) (j3 & 1073741823);
                        if ((j3 & 1152921504606846976L) != 0) {
                            c1333kA = c1333kA.c();
                        } else {
                            C1333kA c1333kA2 = c1333kA;
                            c1333kA = c1333kA2;
                            if (atomicLongFieldUpdater2.compareAndSet(c1333kA2, j3, (j3 & (-1073741824)) | j2)) {
                                c1333kA.d.set(c1333kA.c & i5, null);
                                c1333kA = null;
                            } else {
                                continue;
                            }
                        }
                        if (c1333kA == null) {
                            return obj;
                        }
                    }
                }
            }
        }
        return null;
    }
}
