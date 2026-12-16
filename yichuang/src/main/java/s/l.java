package s;

import java.io.IOException;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import o.c0;
import o.g0;
import o.i0;
import o.j;
import o.j0;

/* compiled from: OkHttpCall.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class l<T> implements d<T> {
    public final q a;
    public final Object[] b;
    public final j.a c;
    public final h<j0, T> d;
    public volatile boolean e;

    /* renamed from: f, reason: collision with root package name */
    @GuardedBy("this")
    @Nullable
    public o.j f659f;

    /* renamed from: g, reason: collision with root package name */
    @GuardedBy("this")
    @Nullable
    public Throwable f660g;

    /* renamed from: h, reason: collision with root package name */
    @GuardedBy("this")
    public boolean f661h;

    /* compiled from: OkHttpCall.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements o.k {
        public final /* synthetic */ f a;

        public a(f fVar) {
            this.a = fVar;
        }

        @Override // o.k
        public void a(o.j jVar, i0 i0Var) {
            try {
                try {
                    this.a.b(l.this, l.this.d(i0Var));
                } catch (Throwable th) {
                    w.s(th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                w.s(th2);
                c(th2);
            }
        }

        @Override // o.k
        public void b(o.j jVar, IOException iOException) {
            c(iOException);
        }

        public final void c(Throwable th) {
            try {
                this.a.a(l.this, th);
            } catch (Throwable th2) {
                w.s(th2);
                th2.printStackTrace();
            }
        }
    }

    /* compiled from: OkHttpCall.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class b extends j0 {
        public final j0 b;
        public final p.e c;

        @Nullable
        public IOException d;

        /* compiled from: OkHttpCall.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class a extends p.g {
            public a(p.r rVar) {
                super(rVar);
            }

            @Override // p.g, p.r
            public long b(p.c cVar, long j2) {
                try {
                    return super.b(cVar, j2);
                } catch (IOException e) {
                    b.this.d = e;
                    throw e;
                }
            }
        }

        public b(j0 j0Var) {
            this.b = j0Var;
            this.c = p.k.d(new a(j0Var.Q()));
        }

        @Override // o.j0
        public long L() {
            return this.b.L();
        }

        @Override // o.j0
        public c0 M() {
            return this.b.M();
        }

        @Override // o.j0
        public p.e Q() {
            return this.c;
        }

        public void S() {
            IOException iOException = this.d;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // o.j0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.b.close();
        }
    }

    /* compiled from: OkHttpCall.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class c extends j0 {

        @Nullable
        public final c0 b;
        public final long c;

        public c(@Nullable c0 c0Var, long j2) {
            this.b = c0Var;
            this.c = j2;
        }

        @Override // o.j0
        public long L() {
            return this.c;
        }

        @Override // o.j0
        public c0 M() {
            return this.b;
        }

        @Override // o.j0
        public p.e Q() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public l(q qVar, Object[] objArr, j.a aVar, h<j0, T> hVar) {
        this.a = qVar;
        this.b = objArr;
        this.c = aVar;
        this.d = hVar;
    }

    @Override // s.d
    public synchronized g0 S() {
        o.j jVar = this.f659f;
        if (jVar != null) {
            return jVar.S();
        }
        Throwable th = this.f660g;
        if (th != null) {
            if (!(th instanceof IOException)) {
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                throw ((Error) th);
            }
            throw new RuntimeException("Unable to create request.", this.f660g);
        }
        try {
            o.j c2 = c();
            this.f659f = c2;
            return c2.S();
        } catch (IOException e) {
            this.f660g = e;
            throw new RuntimeException("Unable to create request.", e);
        } catch (Error e2) {
            e = e2;
            w.s(e);
            this.f660g = e;
            throw e;
        } catch (RuntimeException e3) {
            e = e3;
            w.s(e);
            this.f660g = e;
            throw e;
        }
    }

    @Override // s.d
    public boolean T() {
        boolean z = true;
        if (this.e) {
            return true;
        }
        synchronized (this) {
            o.j jVar = this.f659f;
            if (jVar == null || !jVar.T()) {
                z = false;
            }
        }
        return z;
    }

    @Override // s.d
    public void a(f<T> fVar) {
        o.j jVar;
        Throwable th;
        Objects.requireNonNull(fVar, "callback == null");
        synchronized (this) {
            if (!this.f661h) {
                this.f661h = true;
                jVar = this.f659f;
                th = this.f660g;
                if (jVar == null && th == null) {
                    try {
                        o.j c2 = c();
                        this.f659f = c2;
                        jVar = c2;
                    } catch (Throwable th2) {
                        th = th2;
                        w.s(th);
                        this.f660g = th;
                    }
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (th != null) {
            fVar.a(this, th);
            return;
        }
        if (this.e) {
            jVar.cancel();
        }
        jVar.U(new a(fVar));
    }

    @Override // s.d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public l<T> clone() {
        return new l<>(this.a, this.b, this.c, this.d);
    }

    public final o.j c() {
        o.j b2 = this.c.b(this.a.a(this.b));
        Objects.requireNonNull(b2, "Call.Factory returned null.");
        return b2;
    }

    @Override // s.d
    public void cancel() {
        o.j jVar;
        this.e = true;
        synchronized (this) {
            jVar = this.f659f;
        }
        if (jVar != null) {
            jVar.cancel();
        }
    }

    public r<T> d(i0 i0Var) {
        j0 a2 = i0Var.a();
        i0.a R = i0Var.R();
        R.b(new c(a2.M(), a2.L()));
        i0 c2 = R.c();
        int d = c2.d();
        if (d < 200 || d >= 300) {
            try {
                return r.c(w.a(a2), c2);
            } finally {
                a2.close();
            }
        }
        if (d != 204 && d != 205) {
            b bVar = new b(a2);
            try {
                return r.f(this.d.a(bVar), c2);
            } catch (RuntimeException e) {
                bVar.S();
                throw e;
            }
        }
        a2.close();
        return r.f(null, c2);
    }

    @Override // s.d
    public r<T> execute() {
        o.j jVar;
        synchronized (this) {
            if (!this.f661h) {
                this.f661h = true;
                Throwable th = this.f660g;
                if (th != null) {
                    if (!(th instanceof IOException)) {
                        if (th instanceof RuntimeException) {
                            throw ((RuntimeException) th);
                        }
                        throw ((Error) th);
                    }
                    throw ((IOException) th);
                }
                jVar = this.f659f;
                if (jVar == null) {
                    try {
                        jVar = c();
                        this.f659f = jVar;
                    } catch (IOException | Error | RuntimeException e) {
                        w.s(e);
                        this.f660g = e;
                        throw e;
                    }
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (this.e) {
            jVar.cancel();
        }
        return d(jVar.execute());
    }
}
