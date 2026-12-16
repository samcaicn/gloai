package f.g.a.j.k;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.CallbackException;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.GlideException;
import f.g.a.j.k.n;
import f.g.a.p.k.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: EngineJob.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j<R> implements DecodeJob.b<R>, a.f {
    public static final c y = new c();
    public final e a;
    public final f.g.a.p.k.c b;

    /* renamed from: c, reason: collision with root package name */
    public final n.a f1129c;

    /* renamed from: d, reason: collision with root package name */
    public final Pools.Pool<j<?>> f1130d;

    /* renamed from: e, reason: collision with root package name */
    public final c f1131e;

    /* renamed from: f, reason: collision with root package name */
    public final k f1132f;
    public final f.g.a.j.k.z.a g;
    public final f.g.a.j.k.z.a h;
    public final f.g.a.j.k.z.a i;
    public final f.g.a.j.k.z.a j;
    public final AtomicInteger k;
    public f.g.a.j.c l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public s<?> q;
    public DataSource r;
    public boolean s;
    public GlideException t;
    public boolean u;
    public n<?> v;
    public DecodeJob<R> w;
    public volatile boolean x;

    /* compiled from: EngineJob.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Runnable {
        public final f.g.a.n.f a;

        public a(f.g.a.n.f fVar) {
            this.a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.g()) {
                synchronized (j.this) {
                    if (j.this.a.b(this.a)) {
                        j.this.f(this.a);
                    }
                    j.this.i();
                }
            }
        }
    }

    /* compiled from: EngineJob.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b implements Runnable {
        public final f.g.a.n.f a;

        public b(f.g.a.n.f fVar) {
            this.a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.g()) {
                synchronized (j.this) {
                    if (j.this.a.b(this.a)) {
                        j.this.v.b();
                        j.this.g(this.a);
                        j.this.r(this.a);
                    }
                    j.this.i();
                }
            }
        }
    }

    /* compiled from: EngineJob.java */
    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class c {
        public <R> n<R> a(s<R> sVar, boolean z, f.g.a.j.c cVar, n.a aVar) {
            return new n<>(sVar, z, true, cVar, aVar);
        }
    }

    /* compiled from: EngineJob.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class d {
        public final f.g.a.n.f a;
        public final Executor b;

        public d(f.g.a.n.f fVar, Executor executor) {
            this.a = fVar;
            this.b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.a.equals(((d) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    /* compiled from: EngineJob.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class e implements Iterable<d> {
        public final List<d> a;

        public e() {
            this(new ArrayList(2));
        }

        public static d d(f.g.a.n.f fVar) {
            return new d(fVar, f.g.a.p.d.a());
        }

        public void a(f.g.a.n.f fVar, Executor executor) {
            this.a.add(new d(fVar, executor));
        }

        public boolean b(f.g.a.n.f fVar) {
            return this.a.contains(d(fVar));
        }

        public e c() {
            return new e(new ArrayList(this.a));
        }

        public void clear() {
            this.a.clear();
        }

        public void e(f.g.a.n.f fVar) {
            this.a.remove(d(fVar));
        }

        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<d> iterator() {
            return this.a.iterator();
        }

        public int size() {
            return this.a.size();
        }

        public e(List<d> list) {
            this.a = list;
        }
    }

    public j(f.g.a.j.k.z.a aVar, f.g.a.j.k.z.a aVar2, f.g.a.j.k.z.a aVar3, f.g.a.j.k.z.a aVar4, k kVar, n.a aVar5, Pools.Pool<j<?>> pool) {
        this(aVar, aVar2, aVar3, aVar4, kVar, aVar5, pool, y);
    }

    public void a(GlideException glideException) {
        synchronized (this) {
            this.t = glideException;
        }
        n();
    }

    @Override // f.g.a.p.k.a.f
    @NonNull
    public f.g.a.p.k.c b() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(s<R> sVar, DataSource dataSource) {
        synchronized (this) {
            this.q = sVar;
            this.r = dataSource;
        }
        o();
    }

    public void d(DecodeJob<?> decodeJob) {
        j().execute(decodeJob);
    }

    public synchronized void e(f.g.a.n.f fVar, Executor executor) {
        this.b.c();
        this.a.a(fVar, executor);
        boolean z = true;
        if (this.s) {
            k(1);
            executor.execute(new b(fVar));
        } else if (this.u) {
            k(1);
            executor.execute(new a(fVar));
        } else {
            if (this.x) {
                z = false;
            }
            f.g.a.p.i.a(z, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    @GuardedBy("this")
    public void f(f.g.a.n.f fVar) {
        try {
            fVar.a(this.t);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    @GuardedBy("this")
    public void g(f.g.a.n.f fVar) {
        try {
            fVar.c(this.v, this.r);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    public void h() {
        if (m()) {
            return;
        }
        this.x = true;
        this.w.e();
        this.f1132f.c(this, this.l);
    }

    public void i() {
        n<?> nVar;
        synchronized (this) {
            this.b.c();
            f.g.a.p.i.a(m(), "Not yet complete!");
            int decrementAndGet = this.k.decrementAndGet();
            f.g.a.p.i.a(decrementAndGet >= 0, "Can't decrement below 0");
            if (decrementAndGet == 0) {
                nVar = this.v;
                q();
            } else {
                nVar = null;
            }
        }
        if (nVar != null) {
            nVar.f();
        }
    }

    public final f.g.a.j.k.z.a j() {
        if (this.n) {
            return this.i;
        }
        return this.o ? this.j : this.h;
    }

    public synchronized void k(int i) {
        n<?> nVar;
        f.g.a.p.i.a(m(), "Not yet complete!");
        if (this.k.getAndAdd(i) == 0 && (nVar = this.v) != null) {
            nVar.b();
        }
    }

    @VisibleForTesting
    public synchronized j<R> l(f.g.a.j.c cVar, boolean z, boolean z2, boolean z3, boolean z4) {
        this.l = cVar;
        this.m = z;
        this.n = z2;
        this.o = z3;
        this.p = z4;
        return this;
    }

    public final boolean m() {
        return this.u || this.s || this.x;
    }

    public void n() {
        synchronized (this) {
            this.b.c();
            if (this.x) {
                q();
                return;
            }
            if (!this.a.isEmpty()) {
                if (!this.u) {
                    this.u = true;
                    f.g.a.j.c cVar = this.l;
                    e c2 = this.a.c();
                    k(c2.size() + 1);
                    this.f1132f.b(this, cVar, null);
                    Iterator<d> it = c2.iterator();
                    while (it.hasNext()) {
                        d next = it.next();
                        next.b.execute(new a(next.a));
                    }
                    i();
                    return;
                }
                throw new IllegalStateException("Already failed once");
            }
            throw new IllegalStateException("Received an exception without any callbacks to notify");
        }
    }

    public void o() {
        synchronized (this) {
            this.b.c();
            if (this.x) {
                this.q.a();
                q();
                return;
            }
            if (!this.a.isEmpty()) {
                if (!this.s) {
                    this.v = this.f1131e.a(this.q, this.m, this.l, this.f1129c);
                    this.s = true;
                    e c2 = this.a.c();
                    k(c2.size() + 1);
                    this.f1132f.b(this, this.l, this.v);
                    Iterator<d> it = c2.iterator();
                    while (it.hasNext()) {
                        d next = it.next();
                        next.b.execute(new b(next.a));
                    }
                    i();
                    return;
                }
                throw new IllegalStateException("Already have resource");
            }
            throw new IllegalStateException("Received a resource without any callbacks to notify");
        }
    }

    public boolean p() {
        return this.p;
    }

    public final synchronized void q() {
        if (this.l != null) {
            this.a.clear();
            this.l = null;
            this.v = null;
            this.q = null;
            this.u = false;
            this.x = false;
            this.s = false;
            this.w.w(false);
            this.w = null;
            this.t = null;
            this.r = null;
            this.f1130d.release(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public synchronized void r(f.g.a.n.f fVar) {
        boolean z;
        this.b.c();
        this.a.e(fVar);
        if (this.a.isEmpty()) {
            h();
            if (!this.s && !this.u) {
                z = false;
                if (z && this.k.get() == 0) {
                    q();
                }
            }
            z = true;
            if (z) {
                q();
            }
        }
    }

    public synchronized void s(DecodeJob<R> decodeJob) {
        this.w = decodeJob;
        (decodeJob.C() ? this.g : j()).execute(decodeJob);
    }

    @VisibleForTesting
    public j(f.g.a.j.k.z.a aVar, f.g.a.j.k.z.a aVar2, f.g.a.j.k.z.a aVar3, f.g.a.j.k.z.a aVar4, k kVar, n.a aVar5, Pools.Pool<j<?>> pool, c cVar) {
        this.a = new e();
        this.b = f.g.a.p.k.c.a();
        this.k = new AtomicInteger();
        this.g = aVar;
        this.h = aVar2;
        this.i = aVar3;
        this.j = aVar4;
        this.f1132f = kVar;
        this.f1129c = aVar5;
        this.f1130d = pool;
        this.f1131e = cVar;
    }
}
