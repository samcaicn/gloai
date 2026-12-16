package o;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import o.f0;

/* compiled from: Dispatcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class s {

    @Nullable
    public Runnable c;

    @Nullable
    public ExecutorService d;
    public int a = 64;
    public int b = 5;
    public final Deque<f0.a> e = new ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    public final Deque<f0.a> f446f = new ArrayDeque();

    /* renamed from: g, reason: collision with root package name */
    public final Deque<f0> f447g = new ArrayDeque();

    public s(ExecutorService executorService) {
        this.d = executorService;
    }

    public void a(f0.a aVar) {
        f0.a d;
        synchronized (this) {
            this.e.add(aVar);
            if (!aVar.n().d && (d = d(aVar.o())) != null) {
                aVar.p(d);
            }
        }
        h();
    }

    public synchronized void b(f0 f0Var) {
        this.f447g.add(f0Var);
    }

    public synchronized ExecutorService c() {
        if (this.d == null) {
            this.d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), o.l0.e.H("OkHttp Dispatcher", false));
        }
        return this.d;
    }

    @Nullable
    public final f0.a d(String str) {
        for (f0.a aVar : this.f446f) {
            if (aVar.o().equals(str)) {
                return aVar;
            }
        }
        for (f0.a aVar2 : this.e) {
            if (aVar2.o().equals(str)) {
                return aVar2;
            }
        }
        return null;
    }

    public final <T> void e(Deque<T> deque, T t2) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t2)) {
                runnable = this.c;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (h() || runnable == null) {
            return;
        }
        runnable.run();
    }

    public void f(f0.a aVar) {
        aVar.l().decrementAndGet();
        e(this.f446f, aVar);
    }

    public void g(f0 f0Var) {
        e(this.f447g, f0Var);
    }

    public final boolean h() {
        int i2;
        boolean z;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<f0.a> it = this.e.iterator();
            while (it.hasNext()) {
                f0.a next = it.next();
                if (this.f446f.size() >= this.a) {
                    break;
                }
                if (next.l().get() < this.b) {
                    it.remove();
                    next.l().incrementAndGet();
                    arrayList.add(next);
                    this.f446f.add(next);
                }
            }
            z = i() > 0;
        }
        int size = arrayList.size();
        for (i2 = 0; i2 < size; i2++) {
            ((f0.a) arrayList.get(i2)).m(c());
        }
        return z;
    }

    public synchronized int i() {
        return this.f446f.size() + this.f447g.size();
    }

    public s() {
    }
}
