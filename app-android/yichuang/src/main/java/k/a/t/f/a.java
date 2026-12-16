package k.a.t.f;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import k.a.t.c.d;

/* compiled from: SpscLinkedArrayQueue.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a<T> implements d<T> {

    /* renamed from: i, reason: collision with root package name */
    public static final int f85i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: j, reason: collision with root package name */
    public static final Object f86j = new Object();
    public int b;
    public long c;
    public final int d;
    public AtomicReferenceArray<Object> e;

    /* renamed from: f, reason: collision with root package name */
    public final int f87f;

    /* renamed from: g, reason: collision with root package name */
    public AtomicReferenceArray<Object> f88g;
    public final AtomicLong a = new AtomicLong();

    /* renamed from: h, reason: collision with root package name */
    public final AtomicLong f89h = new AtomicLong();

    public a(int i2) {
        int a = k.a.t.h.d.a(Math.max(8, i2));
        int i3 = a - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(a + 1);
        this.e = atomicReferenceArray;
        this.d = i3;
        a(a);
        this.f88g = atomicReferenceArray;
        this.f87f = i3;
        this.c = i3 - 1;
        o(0L);
    }

    public static int b(int i2) {
        return i2;
    }

    public static int c(long j2, int i2) {
        int i3 = ((int) j2) & i2;
        b(i3);
        return i3;
    }

    public static <E> Object g(AtomicReferenceArray<Object> atomicReferenceArray, int i2) {
        return atomicReferenceArray.get(i2);
    }

    public static void m(AtomicReferenceArray<Object> atomicReferenceArray, int i2, Object obj) {
        atomicReferenceArray.lazySet(i2, obj);
    }

    public final void a(int i2) {
        this.b = Math.min(i2 / 4, f85i);
    }

    @Override // k.a.t.c.e
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public final long d() {
        return this.f89h.get();
    }

    public final long e() {
        return this.a.get();
    }

    public final long f() {
        return this.f89h.get();
    }

    public final AtomicReferenceArray<Object> h(AtomicReferenceArray<Object> atomicReferenceArray, int i2) {
        b(i2);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) g(atomicReferenceArray, i2);
        m(atomicReferenceArray, i2, null);
        return atomicReferenceArray2;
    }

    public final long i() {
        return this.a.get();
    }

    @Override // k.a.t.c.e
    public boolean isEmpty() {
        return i() == f();
    }

    public final T j(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i2) {
        this.f88g = atomicReferenceArray;
        int c = c(j2, i2);
        T t2 = (T) g(atomicReferenceArray, c);
        if (t2 != null) {
            m(atomicReferenceArray, c, null);
            l(j2 + 1);
        }
        return t2;
    }

    public final void k(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i2, T t2, long j3) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.e = atomicReferenceArray2;
        this.c = (j3 + j2) - 1;
        m(atomicReferenceArray2, i2, t2);
        n(atomicReferenceArray, atomicReferenceArray2);
        m(atomicReferenceArray, i2, f86j);
        o(j2 + 1);
    }

    public final void l(long j2) {
        this.f89h.lazySet(j2);
    }

    public final void n(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        int length = atomicReferenceArray.length() - 1;
        b(length);
        m(atomicReferenceArray, length, atomicReferenceArray2);
    }

    public final void o(long j2) {
        this.a.lazySet(j2);
    }

    @Override // k.a.t.c.e
    public boolean offer(T t2) {
        Objects.requireNonNull(t2, "Null is not a valid element");
        AtomicReferenceArray<Object> atomicReferenceArray = this.e;
        long e = e();
        int i2 = this.d;
        int c = c(e, i2);
        if (e < this.c) {
            return p(atomicReferenceArray, t2, e, c);
        }
        long j2 = this.b + e;
        if (g(atomicReferenceArray, c(j2, i2)) == null) {
            this.c = j2 - 1;
            return p(atomicReferenceArray, t2, e, c);
        }
        if (g(atomicReferenceArray, c(1 + e, i2)) == null) {
            return p(atomicReferenceArray, t2, e, c);
        }
        k(atomicReferenceArray, e, c, t2, i2);
        return true;
    }

    public final boolean p(AtomicReferenceArray<Object> atomicReferenceArray, T t2, long j2, int i2) {
        m(atomicReferenceArray, i2, t2);
        o(j2 + 1);
        return true;
    }

    @Override // k.a.t.c.d, k.a.t.c.e
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f88g;
        long d = d();
        int i2 = this.f87f;
        int c = c(d, i2);
        T t2 = (T) g(atomicReferenceArray, c);
        boolean z = t2 == f86j;
        if (t2 == null || z) {
            if (z) {
                return j(h(atomicReferenceArray, i2 + 1), d, i2);
            }
            return null;
        }
        m(atomicReferenceArray, c, null);
        l(d + 1);
        return t2;
    }
}
