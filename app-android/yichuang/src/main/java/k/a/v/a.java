package k.a.v;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;
import k.a.g;
import k.a.l;
import k.a.m;
import k.a.n;
import k.a.s.b;
import k.a.s.d;
import k.a.s.e;

/* compiled from: RxJavaPlugins.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a {
    public static volatile d<? super Throwable> a;
    public static volatile e<? super Runnable, ? extends Runnable> b;
    public static volatile e<? super Callable<m>, ? extends m> c;
    public static volatile e<? super Callable<m>, ? extends m> d;
    public static volatile e<? super Callable<m>, ? extends m> e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile e<? super Callable<m>, ? extends m> f95f;

    /* renamed from: g, reason: collision with root package name */
    public static volatile e<? super m, ? extends m> f96g;

    /* renamed from: h, reason: collision with root package name */
    public static volatile e<? super m, ? extends m> f97h;

    /* renamed from: i, reason: collision with root package name */
    public static volatile e<? super k.a.d, ? extends k.a.d> f98i;

    /* renamed from: j, reason: collision with root package name */
    public static volatile e<? super g, ? extends g> f99j;

    /* renamed from: k, reason: collision with root package name */
    public static volatile e<? super k.a.u.a, ? extends k.a.u.a> f100k;

    /* renamed from: l, reason: collision with root package name */
    public static volatile e<? super k.a.e, ? extends k.a.e> f101l;

    /* renamed from: m, reason: collision with root package name */
    public static volatile e<? super n, ? extends n> f102m;

    /* renamed from: n, reason: collision with root package name */
    public static volatile e<? super k.a.a, ? extends k.a.a> f103n;

    /* renamed from: o, reason: collision with root package name */
    public static volatile b<? super g, ? super l, ? extends l> f104o;

    public static <T, U, R> R a(b<T, U, R> bVar, T t2, U u) {
        try {
            return bVar.apply(t2, u);
        } catch (Throwable th) {
            throw ExceptionHelper.c(th);
        }
    }

    public static <T, R> R b(e<T, R> eVar, T t2) {
        try {
            return eVar.apply(t2);
        } catch (Throwable th) {
            throw ExceptionHelper.c(th);
        }
    }

    public static m c(e<? super Callable<m>, ? extends m> eVar, Callable<m> callable) {
        Object b2 = b(eVar, callable);
        k.a.t.b.b.d(b2, "Scheduler Callable result can't be null");
        return (m) b2;
    }

    public static m d(Callable<m> callable) {
        try {
            m call = callable.call();
            k.a.t.b.b.d(call, "Scheduler Callable result can't be null");
            return call;
        } catch (Throwable th) {
            throw ExceptionHelper.c(th);
        }
    }

    public static m e(Callable<m> callable) {
        k.a.t.b.b.d(callable, "Scheduler Callable can't be null");
        e<? super Callable<m>, ? extends m> eVar = c;
        if (eVar == null) {
            return d(callable);
        }
        return c(eVar, callable);
    }

    public static m f(Callable<m> callable) {
        k.a.t.b.b.d(callable, "Scheduler Callable can't be null");
        e<? super Callable<m>, ? extends m> eVar = e;
        if (eVar == null) {
            return d(callable);
        }
        return c(eVar, callable);
    }

    public static m g(Callable<m> callable) {
        k.a.t.b.b.d(callable, "Scheduler Callable can't be null");
        e<? super Callable<m>, ? extends m> eVar = f95f;
        if (eVar == null) {
            return d(callable);
        }
        return c(eVar, callable);
    }

    public static m h(Callable<m> callable) {
        k.a.t.b.b.d(callable, "Scheduler Callable can't be null");
        e<? super Callable<m>, ? extends m> eVar = d;
        if (eVar == null) {
            return d(callable);
        }
        return c(eVar, callable);
    }

    public static boolean i(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    public static k.a.a j(k.a.a aVar) {
        e<? super k.a.a, ? extends k.a.a> eVar = f103n;
        return eVar != null ? (k.a.a) b(eVar, aVar) : aVar;
    }

    public static <T> k.a.d<T> k(k.a.d<T> dVar) {
        e<? super k.a.d, ? extends k.a.d> eVar = f98i;
        return eVar != null ? (k.a.d) b(eVar, dVar) : dVar;
    }

    public static <T> k.a.e<T> l(k.a.e<T> eVar) {
        e<? super k.a.e, ? extends k.a.e> eVar2 = f101l;
        return eVar2 != null ? (k.a.e) b(eVar2, eVar) : eVar;
    }

    public static <T> g<T> m(g<T> gVar) {
        e<? super g, ? extends g> eVar = f99j;
        return eVar != null ? (g) b(eVar, gVar) : gVar;
    }

    public static <T> n<T> n(n<T> nVar) {
        e<? super n, ? extends n> eVar = f102m;
        return eVar != null ? (n) b(eVar, nVar) : nVar;
    }

    public static <T> k.a.u.a<T> o(k.a.u.a<T> aVar) {
        e<? super k.a.u.a, ? extends k.a.u.a> eVar = f100k;
        return eVar != null ? (k.a.u.a) b(eVar, aVar) : aVar;
    }

    public static m p(m mVar) {
        e<? super m, ? extends m> eVar = f96g;
        return eVar == null ? mVar : (m) b(eVar, mVar);
    }

    public static void q(Throwable th) {
        d<? super Throwable> dVar = a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!i(th)) {
            th = new UndeliverableException(th);
        }
        if (dVar != null) {
            try {
                dVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                u(th2);
            }
        }
        th.printStackTrace();
        u(th);
    }

    public static m r(m mVar) {
        e<? super m, ? extends m> eVar = f97h;
        return eVar == null ? mVar : (m) b(eVar, mVar);
    }

    public static Runnable s(Runnable runnable) {
        k.a.t.b.b.d(runnable, "run is null");
        e<? super Runnable, ? extends Runnable> eVar = b;
        return eVar == null ? runnable : (Runnable) b(eVar, runnable);
    }

    public static <T> l<? super T> t(g<T> gVar, l<? super T> lVar) {
        b<? super g, ? super l, ? extends l> bVar = f104o;
        return bVar != null ? (l) a(bVar, gVar, lVar) : lVar;
    }

    public static void u(Throwable th) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }
}
