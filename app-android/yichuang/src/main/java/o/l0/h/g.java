package o.l0.h;

import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import o.k0;
import o.l0.h.j;

/* compiled from: RealConnectionPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class g {

    /* renamed from: g, reason: collision with root package name */
    public static final Executor f83657g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), o.l0.e.H("OkHttp ConnectionPool", true));

    /* renamed from: a, reason: collision with root package name */
    public final int f83658a;

    /* renamed from: b, reason: collision with root package name */
    public final long f83659b;

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f83660c = new Runnable() { // from class: o.l0.h.a
        @Override // java.lang.Runnable
        public final void run() {
            g.this.e();
        }
    };

    /* renamed from: d, reason: collision with root package name */
    public final Deque<f> f83661d = new ArrayDeque();

    /* renamed from: e, reason: collision with root package name */
    public final h f83662e = new h();

    /* renamed from: f, reason: collision with root package name */
    public boolean f83663f;

    public g(int i2, long j2, TimeUnit timeUnit) {
        this.f83658a = i2;
        this.f83659b = timeUnit.toNanos(j2);
        if (j2 > 0) {
            return;
        }
        throw new IllegalArgumentException("keepAliveDuration <= 0: " + j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void e() {
        while (true) {
            long a2 = a(System.nanoTime());
            if (a2 == -1) {
                return;
            }
            if (a2 > 0) {
                long j2 = a2 / 1000000;
                long j3 = a2 - (1000000 * j2);
                synchronized (this) {
                    try {
                        wait(j2, (int) j3);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }

    public long a(long j2) {
        synchronized (this) {
            f fVar = null;
            long j3 = Long.MIN_VALUE;
            int i2 = 0;
            int i3 = 0;
            for (f fVar2 : this.f83661d) {
                if (f(fVar2, j2) > 0) {
                    i3++;
                } else {
                    i2++;
                    long j4 = j2 - fVar2.f83656q;
                    if (j4 > j3) {
                        fVar = fVar2;
                        j3 = j4;
                    }
                }
            }
            long j5 = this.f83659b;
            if (j3 < j5 && i2 <= this.f83658a) {
                if (i2 > 0) {
                    return j5 - j3;
                }
                if (i3 > 0) {
                    return j5;
                }
                this.f83663f = false;
                return -1L;
            }
            this.f83661d.remove(fVar);
            o.l0.e.g(fVar.s());
            return 0L;
        }
    }

    public void b(k0 k0Var, IOException iOException) {
        if (k0Var.b().type() != Proxy.Type.DIRECT) {
            o.e a2 = k0Var.a();
            a2.i().connectFailed(a2.l().E(), k0Var.b().address(), iOException);
        }
        this.f83662e.b(k0Var);
    }

    public boolean c(f fVar) {
        if (fVar.f83650k || this.f83658a == 0) {
            this.f83661d.remove(fVar);
            return true;
        }
        notifyAll();
        return false;
    }

    public final int f(f fVar, long j2) {
        List<Reference<j>> list = fVar.f83655p;
        int i2 = 0;
        while (i2 < list.size()) {
            Reference<j> reference = list.get(i2);
            if (reference.get() != null) {
                i2++;
            } else {
                o.l0.m.f.l().u("A connection to " + ((Object) fVar.q().a().l()) + " was leaked. Did you forget to close a response body?", ((j.b) reference).f83691a);
                list.remove(i2);
                fVar.f83650k = true;
                if (list.isEmpty()) {
                    fVar.f83656q = j2 - this.f83659b;
                    return 0;
                }
            }
        }
        return list.size();
    }

    public void g(f fVar) {
        if (!this.f83663f) {
            this.f83663f = true;
            f83657g.execute(this.f83660c);
        }
        this.f83661d.add(fVar);
    }

    public boolean h(o.e eVar, j jVar, @Nullable List<k0> list, boolean z) {
        for (f fVar : this.f83661d) {
            if (!z || fVar.n()) {
                if (fVar.l(eVar, list)) {
                    jVar.a(fVar);
                    return true;
                }
            }
        }
        return false;
    }
}
