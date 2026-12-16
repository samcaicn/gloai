package o.l0.h;

import java.io.IOException;
import java.net.ProtocolException;
import javax.annotation.Nullable;
import o.g0;
import o.i0;
import o.j0;
import o.v;
import p.k;
import p.q;
import p.r;

/* compiled from: Exchange.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class d {
    public final j a;
    public final o.j b;
    public final v c;
    public final e d;
    public final o.l0.i.c e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f321f;

    /* compiled from: Exchange.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class a extends p.f {
        public boolean b;
        public long c;
        public long d;
        public boolean e;

        public a(q qVar, long j2) {
            super(qVar);
            this.c = j2;
        }

        @Nullable
        public final IOException a(@Nullable IOException iOException) {
            if (this.b) {
                return iOException;
            }
            this.b = true;
            return d.this.a(this.d, false, true, iOException);
        }

        @Override // p.f, p.q, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.e) {
                return;
            }
            this.e = true;
            long j2 = this.c;
            if (j2 != -1 && this.d != j2) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // p.f, p.q, java.io.Flushable
        public void flush() {
            try {
                super.flush();
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // p.f, p.q
        public void t(p.c cVar, long j2) {
            if (!this.e) {
                long j3 = this.c;
                if (j3 != -1 && this.d + j2 > j3) {
                    throw new ProtocolException("expected " + this.c + " bytes but received " + (this.d + j2));
                }
                try {
                    super.t(cVar, j2);
                    this.d += j2;
                    return;
                } catch (IOException e) {
                    throw a(e);
                }
            }
            throw new IllegalStateException("closed");
        }
    }

    /* compiled from: Exchange.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class b extends p.g {
        public final long b;
        public long c;
        public boolean d;
        public boolean e;

        public b(r rVar, long j2) {
            super(rVar);
            this.b = j2;
            if (j2 == 0) {
                c(null);
            }
        }

        @Override // p.g, p.r
        public long b(p.c cVar, long j2) {
            if (!this.e) {
                try {
                    long b = a().b(cVar, j2);
                    if (b == -1) {
                        c(null);
                        return -1L;
                    }
                    long j3 = this.c + b;
                    long j4 = this.b;
                    if (j4 != -1 && j3 > j4) {
                        throw new ProtocolException("expected " + this.b + " bytes but received " + j3);
                    }
                    this.c = j3;
                    if (j3 == j4) {
                        c(null);
                    }
                    return b;
                } catch (IOException e) {
                    throw c(e);
                }
            }
            throw new IllegalStateException("closed");
        }

        @Nullable
        public IOException c(@Nullable IOException iOException) {
            if (this.d) {
                return iOException;
            }
            this.d = true;
            return d.this.a(this.c, true, false, iOException);
        }

        @Override // p.g, p.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.e) {
                return;
            }
            this.e = true;
            try {
                super.close();
                c(null);
            } catch (IOException e) {
                throw c(e);
            }
        }
    }

    public d(j jVar, o.j jVar2, v vVar, e eVar, o.l0.i.c cVar) {
        this.a = jVar;
        this.b = jVar2;
        this.c = vVar;
        this.d = eVar;
        this.e = cVar;
    }

    @Nullable
    public IOException a(long j2, boolean z, boolean z2, @Nullable IOException iOException) {
        if (iOException != null) {
            o(iOException);
        }
        if (z2) {
            if (iOException != null) {
                this.c.o(this.b, iOException);
            } else {
                this.c.m(this.b, j2);
            }
        }
        if (z) {
            if (iOException != null) {
                this.c.t(this.b, iOException);
            } else {
                this.c.r(this.b, j2);
            }
        }
        return this.a.g(this, z2, z, iOException);
    }

    public void b() {
        this.e.cancel();
    }

    public f c() {
        return this.e.connection();
    }

    public q d(g0 g0Var, boolean z) {
        this.f321f = z;
        long a2 = g0Var.a().a();
        this.c.n(this.b);
        return new a(this.e.g(g0Var, a2), a2);
    }

    public void e() {
        this.e.cancel();
        this.a.g(this, true, true, null);
    }

    public void f() {
        try {
            this.e.a();
        } catch (IOException e) {
            this.c.o(this.b, e);
            o(e);
            throw e;
        }
    }

    public void g() {
        try {
            this.e.e();
        } catch (IOException e) {
            this.c.o(this.b, e);
            o(e);
            throw e;
        }
    }

    public boolean h() {
        return this.f321f;
    }

    public void i() {
        this.e.connection().p();
    }

    public void j() {
        this.a.g(this, true, false, null);
    }

    public j0 k(i0 i0Var) {
        try {
            this.c.s(this.b);
            String L = i0Var.L("Content-Type");
            long f2 = this.e.f(i0Var);
            return new o.l0.i.h(L, f2, k.d(new b(this.e.c(i0Var), f2)));
        } catch (IOException e) {
            this.c.t(this.b, e);
            o(e);
            throw e;
        }
    }

    @Nullable
    public i0.a l(boolean z) {
        try {
            i0.a d = this.e.d(z);
            if (d != null) {
                o.l0.c.a.g(d, this);
            }
            return d;
        } catch (IOException e) {
            this.c.t(this.b, e);
            o(e);
            throw e;
        }
    }

    public void m(i0 i0Var) {
        this.c.u(this.b, i0Var);
    }

    public void n() {
        this.c.v(this.b);
    }

    public void o(IOException iOException) {
        this.d.h();
        this.e.connection().v(iOException);
    }

    public void p(g0 g0Var) {
        try {
            this.c.q(this.b);
            this.e.b(g0Var);
            this.c.p(this.b, g0Var);
        } catch (IOException e) {
            this.c.o(this.b, e);
            o(e);
            throw e;
        }
    }
}
