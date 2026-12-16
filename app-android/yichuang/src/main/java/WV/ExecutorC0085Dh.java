package WV;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Dh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ExecutorC0085Dh implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater h = AtomicLongFieldUpdater.newUpdater(ExecutorC0085Dh.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater i = AtomicLongFieldUpdater.newUpdater(ExecutorC0085Dh.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater j = AtomicIntegerFieldUpdater.newUpdater(ExecutorC0085Dh.class, "_isTerminated$volatile");
    public static final VS k = new VS("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final C0069Cr e;
    public final C0069Cr f;
    public final C1344kL g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX WARN: Type inference failed for: r4v3, types: [WV.iA, WV.Cr] */
    /* JADX WARN: Type inference failed for: r4v4, types: [WV.iA, WV.Cr] */
    public ExecutorC0085Dh(int i2, int i3, long j2, String str) {
        this.a = i2;
        this.b = i3;
        this.c = j2;
        this.d = str;
        if (i2 >= 1) {
            if (i3 >= i2) {
                if (i3 <= 2097150) {
                    if (j2 > 0) {
                        this.e = new C1206iA();
                        this.f = new C1206iA();
                        this.g = new C1344kL((i2 + 1) * 2);
                        this.controlState$volatile = i2 << 42;
                        this._isTerminated$volatile = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
                }
                throw new IllegalArgumentException(S2.b("Max pool size ", i3, " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(S2.a(i3, "Max pool size ", i2, " should be greater than or equals to core pool size ").toString());
        }
        throw new IllegalArgumentException(S2.b("Core pool size ", i2, " should be at least 1").toString());
    }

    public final int a() {
        boolean z;
        synchronized (this.g) {
            try {
                if (j.get(this) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = i;
                long j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 & 2097151);
                int i3 = i2 - ((int) ((j2 & 4398044413952L) >> 21));
                if (i3 < 0) {
                    i3 = 0;
                }
                if (i3 >= this.a) {
                    return 0;
                }
                if (i2 >= this.b) {
                    return 0;
                }
                int i4 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i4 > 0 && this.g.b(i4) == null) {
                    C0059Ch c0059Ch = new C0059Ch(this, i4);
                    this.g.c(i4, c0059Ch);
                    if (i4 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                        int i5 = i3 + 1;
                        c0059Ch.start();
                        return i5;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalArgumentException("Failed requirement.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, C2247yT c2247yT) {
        AbstractRunnableC1863sT dt;
        boolean z;
        long j2;
        C0059Ch c0059Ch;
        boolean a;
        int i2;
        AtomicReferenceArray atomicReferenceArray;
        NT.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC1863sT) {
            dt = (AbstractRunnableC1863sT) runnable;
            dt.a = nanoTime;
            dt.b = c2247yT;
        } else {
            dt = new DT(runnable, nanoTime, c2247yT);
        }
        if (dt.b.a == 1) {
            z = true;
        } else {
            z = false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = i;
        if (z) {
            j2 = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j2 = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof C0059Ch) {
            c0059Ch = (C0059Ch) currentThread;
        } else {
            c0059Ch = null;
        }
        if (c0059Ch == null || !AbstractC1190hx.a(c0059Ch.h, this)) {
            c0059Ch = null;
        }
        if (c0059Ch != null && (i2 = c0059Ch.c) != 5 && (dt.b.a != 0 || i2 != 2)) {
            c0059Ch.g = true;
            t10 t10Var = c0059Ch.a;
            t10Var.getClass();
            dt = (AbstractRunnableC1863sT) t10.b.getAndSet(t10Var, dt);
            if (dt == null) {
                dt = null;
            } else {
                t10Var.getClass();
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = t10.c;
                if (atomicIntegerFieldUpdater.get(t10Var) - t10.d.get(t10Var) != 127) {
                    if (dt.b.a == 1) {
                        t10.e.incrementAndGet(t10Var);
                    }
                    int i3 = atomicIntegerFieldUpdater.get(t10Var) & 127;
                    while (true) {
                        atomicReferenceArray = t10Var.a;
                        if (atomicReferenceArray.get(i3) == null) {
                            break;
                        } else {
                            Thread.yield();
                        }
                    }
                    atomicReferenceArray.lazySet(i3, dt);
                    atomicIntegerFieldUpdater.incrementAndGet(t10Var);
                    dt = null;
                }
            }
        }
        if (dt != null) {
            if (dt.b.a == 1) {
                a = this.f.a(dt);
            } else {
                a = this.e.a(dt);
            }
            if (!a) {
                throw new RejectedExecutionException(this.d + " was terminated");
            }
        }
        if (z) {
            if (!h() && !e(j2)) {
                h();
                return;
            }
            return;
        }
        if (h() || e(atomicLongFieldUpdater.get(this))) {
            return;
        }
        h();
    }

    public final void c(C0059Ch c0059Ch, int i2, int i3) {
        while (true) {
            long j2 = h.get(this);
            int i4 = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (i4 == i2) {
                if (i3 == 0) {
                    Object c = c0059Ch.c();
                    while (true) {
                        if (c == k) {
                            i4 = -1;
                            break;
                        }
                        if (c == null) {
                            i4 = 0;
                            break;
                        }
                        C0059Ch c0059Ch2 = (C0059Ch) c;
                        int b = c0059Ch2.b();
                        if (b != 0) {
                            i4 = b;
                            break;
                        }
                        c = c0059Ch2.c();
                    }
                } else {
                    i4 = i3;
                }
            }
            if (i4 >= 0) {
                ExecutorC0085Dh executorC0085Dh = this;
                if (h.compareAndSet(executorC0085Dh, j2, i4 | j3)) {
                    return;
                } else {
                    this = executorC0085Dh;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0085, code lost:
    
        if (r1 == null) goto L39;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = WV.ExecutorC0085Dh.j
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof WV.C0059Ch
            r3 = 0
            if (r1 == 0) goto L17
            WV.Ch r0 = (WV.C0059Ch) r0
            goto L18
        L17:
            r0 = r3
        L18:
            if (r0 == 0) goto L23
            WV.Dh r1 = r0.h
            boolean r1 = WV.AbstractC1190hx.a(r1, r8)
            if (r1 == 0) goto L23
            goto L24
        L23:
            r0 = r3
        L24:
            WV.kL r1 = r8.g
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = WV.ExecutorC0085Dh.i     // Catch: java.lang.Throwable -> Lbf
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lbf
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L75
            r1 = r2
        L36:
            WV.kL r5 = r8.g
            java.lang.Object r5 = r5.b(r1)
            WV.Ch r5 = (WV.C0059Ch) r5
            if (r5 == r0) goto L70
        L40:
            java.lang.Thread$State r6 = r5.getState()
            java.lang.Thread$State r7 = java.lang.Thread.State.TERMINATED
            if (r6 == r7) goto L51
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L40
        L51:
            WV.t10 r5 = r5.a
            WV.Cr r6 = r8.f
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = WV.t10.b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            WV.sT r7 = (WV.AbstractRunnableC1863sT) r7
            if (r7 == 0) goto L65
            r6.a(r7)
        L65:
            WV.sT r7 = r5.a()
            if (r7 != 0) goto L6c
            goto L70
        L6c:
            r6.a(r7)
            goto L65
        L70:
            if (r1 == r4) goto L75
            int r1 = r1 + 1
            goto L36
        L75:
            WV.Cr r1 = r8.f
            r1.b()
            WV.Cr r1 = r8.e
            r1.b()
        L7f:
            if (r0 == 0) goto L87
            WV.sT r1 = r0.a(r2)
            if (r1 != 0) goto Lae
        L87:
            WV.Cr r1 = r8.e
            java.lang.Object r1 = r1.d()
            WV.sT r1 = (WV.AbstractRunnableC1863sT) r1
            if (r1 != 0) goto Lae
            WV.Cr r1 = r8.f
            java.lang.Object r1 = r1.d()
            WV.sT r1 = (WV.AbstractRunnableC1863sT) r1
            if (r1 != 0) goto Lae
            if (r0 == 0) goto La1
            r1 = 5
            r0.h(r1)
        La1:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = WV.ExecutorC0085Dh.h
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = WV.ExecutorC0085Dh.i
            r0.set(r8, r1)
            return
        Lae:
            r1.run()     // Catch: java.lang.Throwable -> Lb2
            goto L7f
        Lb2:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L7f
        Lbf:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.ExecutorC0085Dh.close():void");
    }

    public final boolean e(long j2) {
        int i2 = ((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21));
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.a;
        if (i2 < i3) {
            int a = a();
            if (a == 1 && i3 > 1) {
                a();
            }
            if (a > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, NT.g);
    }

    public final boolean h() {
        ExecutorC0085Dh executorC0085Dh;
        VS vs;
        int i2;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = h;
            long j2 = atomicLongFieldUpdater.get(this);
            C0059Ch c0059Ch = (C0059Ch) this.g.b((int) (2097151 & j2));
            if (c0059Ch == null) {
                c0059Ch = null;
                executorC0085Dh = this;
            } else {
                long j3 = (2097152 + j2) & (-2097152);
                Object c = c0059Ch.c();
                while (true) {
                    vs = k;
                    if (c == vs) {
                        i2 = -1;
                        break;
                    }
                    if (c == null) {
                        i2 = 0;
                        break;
                    }
                    C0059Ch c0059Ch2 = (C0059Ch) c;
                    i2 = c0059Ch2.b();
                    if (i2 != 0) {
                        break;
                    }
                    c = c0059Ch2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i2 >= 0) {
                    ExecutorC0085Dh executorC0085Dh2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(executorC0085Dh2, j2, j3 | i2);
                    executorC0085Dh = executorC0085Dh2;
                    if (compareAndSet) {
                        c0059Ch.g(vs);
                    }
                    this = executorC0085Dh;
                } else {
                    continue;
                }
            }
            if (c0059Ch == null) {
                return false;
            }
            if (C0059Ch.i.compareAndSet(c0059Ch, -1, 0)) {
                LockSupport.unpark(c0059Ch);
                return true;
            }
            this = executorC0085Dh;
        }
    }

    public final String toString() {
        int i2;
        ArrayList arrayList = new ArrayList();
        C1344kL c1344kL = this.g;
        int a = c1344kL.a();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 1; i8 < a; i8++) {
            C0059Ch c0059Ch = (C0059Ch) c1344kL.b(i8);
            if (c0059Ch != null) {
                t10 t10Var = c0059Ch.a;
                t10Var.getClass();
                if (t10.b.get(t10Var) != null) {
                    i2 = (t10.c.get(t10Var) - t10.d.get(t10Var)) + 1;
                } else {
                    i2 = t10.c.get(t10Var) - t10.d.get(t10Var);
                }
                int c = AbstractC2244yQ.c(c0059Ch.c);
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c != 3) {
                                if (c == 4) {
                                    i7++;
                                }
                            } else {
                                i6++;
                                if (i2 > 0) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(i2);
                                    sb.append('d');
                                    arrayList.add(sb.toString());
                                }
                            }
                        } else {
                            i5++;
                        }
                    } else {
                        i4++;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i2);
                        sb2.append('b');
                        arrayList.add(sb2.toString());
                    }
                } else {
                    i3++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i2);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                }
            }
        }
        long j2 = i.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(AbstractC0242Ji.a(this));
        sb4.append("[Pool Size {core = ");
        int i9 = this.a;
        sb4.append(i9);
        sb4.append(", max = ");
        sb4.append(this.b);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i3);
        sb4.append(", blocking = ");
        sb4.append(i4);
        sb4.append(", parked = ");
        sb4.append(i5);
        sb4.append(", dormant = ");
        sb4.append(i6);
        sb4.append(", terminated = ");
        sb4.append(i7);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.e.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j2));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j2) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i9 - ((int) ((j2 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
