package k.a.t.b;

import java.util.concurrent.Callable;

/* compiled from: Functions.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a {
    public static final Runnable a = new d();
    public static final k.a.s.a b = new b();
    public static final k.a.s.d<Object> c = new c();

    /* compiled from: Functions.java */
    /* renamed from: k.a.t.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class C0023a<T1, T2, R> implements k.a.s.e<Object[], R> {
        public final k.a.s.b<? super T1, ? super T2, ? extends R> a;

        public C0023a(k.a.s.b<? super T1, ? super T2, ? extends R> bVar) {
            this.a = bVar;
        }

        @Override // k.a.s.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) {
            if (objArr.length == 2) {
                return this.a.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class b implements k.a.s.a {
        @Override // k.a.s.a
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class c implements k.a.s.d<Object> {
        @Override // k.a.s.d
        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class e<T, U> implements Callable<U>, k.a.s.e<T, U> {
        public final U a;

        public e(U u) {
            this.a = u;
        }

        @Override // k.a.s.e
        public U apply(T t2) {
            return this.a;
        }

        @Override // java.util.concurrent.Callable
        public U call() {
            return this.a;
        }
    }

    public static <T> k.a.s.d<T> a() {
        return (k.a.s.d<T>) c;
    }

    public static <T> Callable<T> b(T t2) {
        return new e(t2);
    }

    public static <T1, T2, R> k.a.s.e<Object[], R> c(k.a.s.b<? super T1, ? super T2, ? extends R> bVar) {
        k.a.t.b.b.d(bVar, "f is null");
        return new C0023a(bVar);
    }
}
