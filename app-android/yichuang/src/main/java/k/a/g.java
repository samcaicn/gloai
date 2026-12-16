package k.a;

import io.reactivex.BackpressureStrategy;
import io.reactivex.internal.operators.observable.ObservableCombineLatest;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.ObservableFlatMap;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import io.reactivex.internal.operators.observable.ObservablePublish;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.internal.operators.observable.ObservableTakeUntil;
import io.reactivex.internal.operators.observable.ObservableUnsubscribeOn;
import java.util.concurrent.Callable;

/* compiled from: Observable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class g<T> implements j<T> {

    /* compiled from: Observable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BackpressureStrategy.values().length];
            a = iArr;
            try {
                iArr[BackpressureStrategy.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BackpressureStrategy.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[BackpressureStrategy.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[BackpressureStrategy.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static <T> g<T> J(j<T> jVar) {
        k.a.t.b.b.d(jVar, "source is null");
        if (jVar instanceof g) {
            return k.a.v.a.m((g) jVar);
        }
        return k.a.v.a.m(new k.a.t.e.b.f(jVar));
    }

    public static int b() {
        return d.a();
    }

    public static <T1, T2, R> g<R> c(j<? extends T1> jVar, j<? extends T2> jVar2, k.a.s.b<? super T1, ? super T2, ? extends R> bVar) {
        k.a.t.b.b.d(jVar, "source1 is null");
        k.a.t.b.b.d(jVar2, "source2 is null");
        return d(k.a.t.b.a.c(bVar), b(), jVar, jVar2);
    }

    public static <T, R> g<R> d(k.a.s.e<? super Object[], ? extends R> eVar, int i2, j<? extends T>... jVarArr) {
        return e(jVarArr, eVar, i2);
    }

    public static <T, R> g<R> e(j<? extends T>[] jVarArr, k.a.s.e<? super Object[], ? extends R> eVar, int i2) {
        k.a.t.b.b.d(jVarArr, "sources is null");
        if (jVarArr.length == 0) {
            return j();
        }
        k.a.t.b.b.d(eVar, "combiner is null");
        k.a.t.b.b.e(i2, "bufferSize");
        return k.a.v.a.m(new ObservableCombineLatest(jVarArr, (Iterable) null, eVar, i2 << 1, false));
    }

    public static <T> g<T> g(i<T> iVar) {
        k.a.t.b.b.d(iVar, "source is null");
        return k.a.v.a.m(new ObservableCreate(iVar));
    }

    public static <T> g<T> j() {
        return k.a.v.a.m(k.a.t.e.b.c.a);
    }

    public static <T> g<T> k(Throwable th) {
        k.a.t.b.b.d(th, "e is null");
        return l(k.a.t.b.a.b(th));
    }

    public static <T> g<T> l(Callable<? extends Throwable> callable) {
        k.a.t.b.b.d(callable, "errorSupplier is null");
        return k.a.v.a.m(new k.a.t.e.b.d(callable));
    }

    public static <T> g<T> s(T t2) {
        k.a.t.b.b.d(t2, "The item is null");
        return k.a.v.a.m(new k.a.t.e.b.h(t2));
    }

    public final e<T> A() {
        return k.a.v.a.l(new k.a.t.e.b.k(this));
    }

    public final n<T> B() {
        return k.a.v.a.n(new k.a.t.e.b.l(this, null));
    }

    public final g<T> C(long j2) {
        if (j2 <= 0) {
            return k.a.v.a.m(this);
        }
        return k.a.v.a.m(new k.a.t.e.b.m(this, j2));
    }

    public abstract void D(l<? super T> lVar);

    public final g<T> E(m mVar) {
        k.a.t.b.b.d(mVar, "scheduler is null");
        return k.a.v.a.m(new ObservableSubscribeOn(this, mVar));
    }

    public final g<T> F(long j2) {
        if (j2 >= 0) {
            return k.a.v.a.m(new k.a.t.e.b.n(this, j2));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j2);
    }

    public final <U> g<T> G(j<U> jVar) {
        k.a.t.b.b.d(jVar, "other is null");
        return k.a.v.a.m(new ObservableTakeUntil(this, jVar));
    }

    public final d<T> H(BackpressureStrategy backpressureStrategy) {
        k.a.t.e.a.b bVar = new k.a.t.e.a.b(this);
        int i2 = a.a[backpressureStrategy.ordinal()];
        if (i2 == 1) {
            return bVar.d();
        }
        if (i2 == 2) {
            return bVar.e();
        }
        if (i2 == 3) {
            return bVar;
        }
        if (i2 != 4) {
            return bVar.b();
        }
        return k.a.v.a.k(new k.a.t.e.a.e(bVar));
    }

    public final g<T> I(m mVar) {
        k.a.t.b.b.d(mVar, "scheduler is null");
        return k.a.v.a.m(new ObservableUnsubscribeOn(this, mVar));
    }

    @Override // k.a.j
    public final void a(l<? super T> lVar) {
        k.a.t.b.b.d(lVar, "observer is null");
        try {
            l<? super T> t2 = k.a.v.a.t(this, lVar);
            k.a.t.b.b.d(t2, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            D(t2);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            k.a.r.a.b(th);
            k.a.v.a.q(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final <R> g<R> f(k<? super T, ? extends R> kVar) {
        k.a.t.b.b.d(kVar, "composer is null");
        return J(kVar.a(this));
    }

    public final g<T> h(k.a.s.d<? super T> dVar, k.a.s.d<? super Throwable> dVar2, k.a.s.a aVar, k.a.s.a aVar2) {
        k.a.t.b.b.d(dVar, "onNext is null");
        k.a.t.b.b.d(dVar2, "onError is null");
        k.a.t.b.b.d(aVar, "onComplete is null");
        k.a.t.b.b.d(aVar2, "onAfterTerminate is null");
        return k.a.v.a.m(new k.a.t.e.b.b(this, dVar, dVar2, aVar, aVar2));
    }

    public final g<T> i(k.a.s.d<? super T> dVar) {
        k.a.s.d<? super Throwable> a2 = k.a.t.b.a.a();
        k.a.s.a aVar = k.a.t.b.a.b;
        return h(dVar, a2, aVar, aVar);
    }

    public final g<T> m(k.a.s.f<? super T> fVar) {
        k.a.t.b.b.d(fVar, "predicate is null");
        return k.a.v.a.m(new k.a.t.e.b.e(this, fVar));
    }

    public final <R> g<R> n(k.a.s.e<? super T, ? extends j<? extends R>> eVar) {
        return o(eVar, false);
    }

    public final <R> g<R> o(k.a.s.e<? super T, ? extends j<? extends R>> eVar, boolean z) {
        return p(eVar, z, Integer.MAX_VALUE);
    }

    public final <R> g<R> p(k.a.s.e<? super T, ? extends j<? extends R>> eVar, boolean z, int i2) {
        return q(eVar, z, i2, b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> g<R> q(k.a.s.e<? super T, ? extends j<? extends R>> eVar, boolean z, int i2, int i3) {
        k.a.t.b.b.d(eVar, "mapper is null");
        k.a.t.b.b.e(i2, "maxConcurrency");
        k.a.t.b.b.e(i3, "bufferSize");
        if (this instanceof k.a.t.c.c) {
            Object call = ((k.a.t.c.c) this).call();
            if (call == null) {
                return j();
            }
            return ObservableScalarXMap.a(call, eVar);
        }
        return k.a.v.a.m(new ObservableFlatMap(this, eVar, z, i2, i3));
    }

    public final k.a.a r() {
        return k.a.v.a.j(new k.a.t.e.b.g(this));
    }

    public final <R> g<R> t(k.a.s.e<? super T, ? extends R> eVar) {
        k.a.t.b.b.d(eVar, "mapper is null");
        return k.a.v.a.m(new k.a.t.e.b.i(this, eVar));
    }

    public final g<T> u(m mVar) {
        return v(mVar, false, b());
    }

    public final g<T> v(m mVar, boolean z, int i2) {
        k.a.t.b.b.d(mVar, "scheduler is null");
        k.a.t.b.b.e(i2, "bufferSize");
        return k.a.v.a.m(new ObservableObserveOn(this, mVar, z, i2));
    }

    public final g<T> w(k.a.s.e<? super Throwable, ? extends T> eVar) {
        k.a.t.b.b.d(eVar, "valueSupplier is null");
        return k.a.v.a.m(new k.a.t.e.b.j(this, eVar));
    }

    public final k.a.u.a<T> x() {
        return ObservablePublish.M(this);
    }

    public final g<T> y(k.a.s.e<? super g<Throwable>, ? extends j<?>> eVar) {
        k.a.t.b.b.d(eVar, "handler is null");
        return k.a.v.a.m(new ObservableRetryWhen(this, eVar));
    }

    public final g<T> z() {
        return x().L();
    }
}
