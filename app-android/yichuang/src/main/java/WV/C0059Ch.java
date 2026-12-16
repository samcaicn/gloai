package WV;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ch, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0059Ch extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(C0059Ch.class, "workerCtl$volatile");
    public final t10 a;
    public final AK b;
    public int c;
    public long d;
    public long e;
    public int f;
    public boolean g;
    public final /* synthetic */ ExecutorC0085Dh h;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    /* JADX WARN: Type inference failed for: r3v4, types: [WV.AK, java.lang.Object] */
    public C0059Ch(ExecutorC0085Dh executorC0085Dh, int i2) {
        this.h = executorC0085Dh;
        setDaemon(true);
        setContextClassLoader(executorC0085Dh.getClass().getClassLoader());
        this.a = new t10();
        this.b = new Object();
        this.c = 4;
        this.nextParkedWorker = ExecutorC0085Dh.k;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i2);
    }

    public final AbstractRunnableC1863sT a(boolean z) {
        AbstractRunnableC1863sT e;
        AbstractRunnableC1863sT e2;
        ExecutorC0085Dh executorC0085Dh;
        long j;
        int i2 = this.c;
        boolean z2 = true;
        AbstractRunnableC1863sT abstractRunnableC1863sT = null;
        t10 t10Var = this.a;
        ExecutorC0085Dh executorC0085Dh2 = this.h;
        if (i2 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC0085Dh.i;
            do {
                executorC0085Dh = this.h;
                j = atomicLongFieldUpdater.get(executorC0085Dh);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    t10Var.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t10.b;
                        AbstractRunnableC1863sT abstractRunnableC1863sT2 = (AbstractRunnableC1863sT) atomicReferenceFieldUpdater.get(t10Var);
                        if (abstractRunnableC1863sT2 == null || abstractRunnableC1863sT2.b.a != 1) {
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(t10Var, abstractRunnableC1863sT2, null)) {
                            if (atomicReferenceFieldUpdater.get(t10Var) != abstractRunnableC1863sT2) {
                                break;
                            }
                        }
                        abstractRunnableC1863sT = abstractRunnableC1863sT2;
                    }
                    int i3 = t10.d.get(t10Var);
                    int i4 = t10.c.get(t10Var);
                    while (true) {
                        if (i3 == i4 || t10.e.get(t10Var) == 0) {
                            break;
                        }
                        i4--;
                        AbstractRunnableC1863sT b = t10Var.b(i4, true);
                        if (b != null) {
                            abstractRunnableC1863sT = b;
                            break;
                        }
                    }
                    if (abstractRunnableC1863sT == null) {
                        AbstractRunnableC1863sT abstractRunnableC1863sT3 = (AbstractRunnableC1863sT) executorC0085Dh2.f.d();
                        if (abstractRunnableC1863sT3 == null) {
                            return i(1);
                        }
                        return abstractRunnableC1863sT3;
                    }
                    return abstractRunnableC1863sT;
                }
            } while (!ExecutorC0085Dh.i.compareAndSet(executorC0085Dh, j, j - 4398046511104L));
            this.c = 1;
        }
        if (z) {
            if (d(executorC0085Dh2.a * 2) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            t10Var.getClass();
            AbstractRunnableC1863sT abstractRunnableC1863sT4 = (AbstractRunnableC1863sT) t10.b.getAndSet(t10Var, null);
            if (abstractRunnableC1863sT4 == null) {
                abstractRunnableC1863sT4 = t10Var.a();
            }
            if (abstractRunnableC1863sT4 != null) {
                return abstractRunnableC1863sT4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            AbstractRunnableC1863sT e3 = e();
            if (e3 != null) {
                return e3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i2) {
        int i3 = this.f;
        int i4 = i3 ^ (i3 << 13);
        int i5 = i4 ^ (i4 >> 17);
        int i6 = i5 ^ (i5 << 5);
        this.f = i6;
        int i7 = i2 - 1;
        if ((i7 & i2) == 0) {
            return i7 & i6;
        }
        return (Integer.MAX_VALUE & i6) % i2;
    }

    public final AbstractRunnableC1863sT e() {
        int d = d(2);
        ExecutorC0085Dh executorC0085Dh = this.h;
        if (d == 0) {
            AbstractRunnableC1863sT abstractRunnableC1863sT = (AbstractRunnableC1863sT) executorC0085Dh.e.d();
            if (abstractRunnableC1863sT != null) {
                return abstractRunnableC1863sT;
            }
            return (AbstractRunnableC1863sT) executorC0085Dh.f.d();
        }
        AbstractRunnableC1863sT abstractRunnableC1863sT2 = (AbstractRunnableC1863sT) executorC0085Dh.f.d();
        if (abstractRunnableC1863sT2 != null) {
            return abstractRunnableC1863sT2;
        }
        return (AbstractRunnableC1863sT) executorC0085Dh.e.d();
    }

    public final void f(int i2) {
        String valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(this.h.d);
        sb.append("-worker-");
        if (i2 == 0) {
            valueOf = "TERMINATED";
        } else {
            valueOf = String.valueOf(i2);
        }
        sb.append(valueOf);
        setName(sb.toString());
        this.indexInArray = i2;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i2) {
        int i3 = this.c;
        boolean z = true;
        if (i3 != 1) {
            z = false;
        }
        if (z) {
            ExecutorC0085Dh.i.addAndGet(this.h, 4398046511104L);
        }
        if (i3 != i2) {
            this.c = i2;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a2, code lost:
    
        r7 = -2;
        r23 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final WV.AbstractRunnableC1863sT i(int r26) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0059Ch.i(int):WV.sT");
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0059Ch.run():void");
    }
}
