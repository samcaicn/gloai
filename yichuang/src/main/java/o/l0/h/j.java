package o.l0.h;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import o.a0;
import o.e0;
import o.g0;
import o.l;
import o.v;
import o.z;

/* compiled from: Transmitter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class j {
    public final e0 a;
    public final g b;
    public final o.j c;
    public final v d;
    public final p.a e;

    /* renamed from: f, reason: collision with root package name */
    @Nullable
    public Object f346f;

    /* renamed from: g, reason: collision with root package name */
    public g0 f347g;

    /* renamed from: h, reason: collision with root package name */
    public e f348h;

    /* renamed from: i, reason: collision with root package name */
    public f f349i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    public d f350j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f351k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f352l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f353m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f354n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f355o;

    /* compiled from: Transmitter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a extends p.a {
        public a() {
        }

        @Override // p.a
        public void t() {
            j.this.d();
        }
    }

    /* compiled from: Transmitter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class b extends WeakReference<j> {
        public final Object a;

        public b(j jVar, Object obj) {
            super(jVar);
            this.a = obj;
        }
    }

    public j(e0 e0Var, o.j jVar) {
        a aVar = new a();
        this.e = aVar;
        this.a = e0Var;
        this.b = o.l0.c.a.h(e0Var.g());
        this.c = jVar;
        this.d = e0Var.l().a(jVar);
        aVar.g(e0Var.d(), TimeUnit.MILLISECONDS);
    }

    public void a(f fVar) {
        if (this.f349i == null) {
            this.f349i = fVar;
            fVar.f339p.add(new b(this, this.f346f));
            return;
        }
        throw new IllegalStateException();
    }

    public void b() {
        this.f346f = o.l0.m.f.l().p("response.body().close()");
        this.d.c(this.c);
    }

    public boolean c() {
        return this.f348h.f() && this.f348h.e();
    }

    public void d() {
        d dVar;
        f fVar;
        synchronized (this.b) {
            this.f353m = true;
            dVar = this.f350j;
            e eVar = this.f348h;
            if (eVar != null && eVar.a() != null) {
                fVar = this.f348h.a();
            } else {
                fVar = this.f349i;
            }
        }
        if (dVar != null) {
            dVar.b();
        } else if (fVar != null) {
            fVar.c();
        }
    }

    public final o.e e(z zVar) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        l lVar;
        if (zVar.n()) {
            SSLSocketFactory B = this.a.B();
            hostnameVerifier = this.a.o();
            sSLSocketFactory = B;
            lVar = this.a.e();
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            lVar = null;
        }
        return new o.e(zVar.m(), zVar.y(), this.a.k(), this.a.A(), sSLSocketFactory, hostnameVerifier, lVar, this.a.w(), this.a.v(), this.a.u(), this.a.h(), this.a.x());
    }

    public void f() {
        synchronized (this.b) {
            if (!this.f355o) {
                this.f350j = null;
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @Nullable
    public IOException g(d dVar, boolean z, boolean z2, @Nullable IOException iOException) {
        boolean z3;
        synchronized (this.b) {
            d dVar2 = this.f350j;
            if (dVar != dVar2) {
                return iOException;
            }
            boolean z4 = true;
            if (z) {
                z3 = !this.f351k;
                this.f351k = true;
            } else {
                z3 = false;
            }
            if (z2) {
                if (!this.f352l) {
                    z3 = true;
                }
                this.f352l = true;
            }
            if (this.f351k && this.f352l && z3) {
                dVar2.c().f336m++;
                this.f350j = null;
            } else {
                z4 = false;
            }
            return z4 ? j(iOException, false) : iOException;
        }
    }

    public boolean h() {
        boolean z;
        synchronized (this.b) {
            z = this.f350j != null;
        }
        return z;
    }

    public boolean i() {
        boolean z;
        synchronized (this.b) {
            z = this.f353m;
        }
        return z;
    }

    @Nullable
    public final IOException j(@Nullable IOException iOException, boolean z) {
        f fVar;
        Socket n2;
        boolean z2;
        synchronized (this.b) {
            if (z) {
                if (this.f350j != null) {
                    throw new IllegalStateException("cannot release connection while it is in use");
                }
            }
            fVar = this.f349i;
            n2 = (fVar != null && this.f350j == null && (z || this.f355o)) ? n() : null;
            if (this.f349i != null) {
                fVar = null;
            }
            z2 = this.f355o && this.f350j == null;
        }
        o.l0.e.g(n2);
        if (fVar != null) {
            this.d.h(this.c, fVar);
        }
        if (z2) {
            boolean z3 = iOException != null;
            iOException = q(iOException);
            if (z3) {
                this.d.b(this.c, iOException);
            } else {
                this.d.a(this.c);
            }
        }
        return iOException;
    }

    public d k(a0.a aVar, boolean z) {
        synchronized (this.b) {
            if (!this.f355o) {
                if (this.f350j != null) {
                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                }
            } else {
                throw new IllegalStateException("released");
            }
        }
        d dVar = new d(this, this.c, this.d, this.f348h, this.f348h.b(this.a, aVar, z));
        synchronized (this.b) {
            this.f350j = dVar;
            this.f351k = false;
            this.f352l = false;
        }
        return dVar;
    }

    @Nullable
    public IOException l(@Nullable IOException iOException) {
        synchronized (this.b) {
            this.f355o = true;
        }
        return j(iOException, false);
    }

    public void m(g0 g0Var) {
        g0 g0Var2 = this.f347g;
        if (g0Var2 != null) {
            if (o.l0.e.D(g0Var2.j(), g0Var.j()) && this.f348h.e()) {
                return;
            }
            if (this.f350j == null) {
                if (this.f348h != null) {
                    j(null, true);
                    this.f348h = null;
                }
            } else {
                throw new IllegalStateException();
            }
        }
        this.f347g = g0Var;
        this.f348h = new e(this, this.b, e(g0Var.j()), this.c, this.d);
    }

    @Nullable
    public Socket n() {
        int i2 = 0;
        int size = this.f349i.f339p.size();
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            }
            if (this.f349i.f339p.get(i2).get() == this) {
                break;
            }
            i2++;
        }
        if (i2 != -1) {
            f fVar = this.f349i;
            fVar.f339p.remove(i2);
            this.f349i = null;
            if (!fVar.f339p.isEmpty()) {
                return null;
            }
            fVar.f340q = System.nanoTime();
            if (this.b.c(fVar)) {
                return fVar.s();
            }
            return null;
        }
        throw new IllegalStateException();
    }

    public void o() {
        if (!this.f354n) {
            this.f354n = true;
            this.e.n();
            return;
        }
        throw new IllegalStateException();
    }

    public void p() {
        this.e.k();
    }

    @Nullable
    public final IOException q(@Nullable IOException iOException) {
        if (this.f354n || !this.e.n()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException(RtspHeaders.Values.TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }
}
